package ai.sentisense;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ai.sentisense.http.JdkHttpTransport;
import ai.sentisense.http.TransportRequest;
import ai.sentisense.http.TransportResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;

/**
 * The default transport itself, not a fake. Requests go to a socket this class opens on
 * 127.0.0.1; the clients set {@code NO_PROXY} for that reason only, which is how they pass the
 * network guard. Nothing here leaves the machine.
 */
class JdkHttpTransportTest {
    private static HttpClient loopbackClient() {
        return HttpClient.newBuilder()
                .proxy(HttpClient.Builder.NO_PROXY)
                .followRedirects(HttpClient.Redirect.NEVER)
                .version(HttpClient.Version.HTTP_1_1)
                .connectTimeout(Duration.ofSeconds(5))
                .build();
    }

    private static TransportRequest get(URI uri, Duration timeout) {
        return new TransportRequest("GET", uri, Map.of("Accept", "application/json"), null, timeout);
    }

    @Test
    void readsAWholeResponse() throws Exception {
        String reply = "HTTP/1.1 200 OK\r\nContent-Type: application/json\r\nContent-Length: 2\r\n"
                + "Connection: close\r\n\r\n{}";
        try (LoopbackServer server = new LoopbackServer(reply, false)) {
            TransportResponse response = new JdkHttpTransport(loopbackClient())
                    .send(get(server.uri("/api/v1/x"), Duration.ofSeconds(5)));
            assertEquals(200, response.getStatus());
            assertEquals("{}", new String(response.getBody(), StandardCharsets.UTF_8));
            assertEquals("application/json", response.getHeader("content-type"));
        }
    }

    @Test
    void theTimeoutCoversABodyThatStallsAfterTheHeaders() throws Exception {
        // Headers arrive at once, then the body stops a few bytes in and the socket stays open.
        String reply = "HTTP/1.1 200 OK\r\nContent-Type: application/json\r\nContent-Length: 1000\r\n"
                + "\r\n{\"partial\":";
        try (LoopbackServer server = new LoopbackServer(reply, true)) {
            JdkHttpTransport transport = new JdkHttpTransport(loopbackClient());
            TransportRequest request = get(server.uri("/api/v1/x"), Duration.ofMillis(300));
            long started = System.nanoTime();
            assertTimeoutPreemptively(Duration.ofSeconds(10),
                    () -> assertThrows(HttpTimeoutException.class, () -> transport.send(request)));
            long elapsedMs = (System.nanoTime() - started) / 1_000_000;
            assertTrue(elapsedMs < 5_000, "took " + elapsedMs + "ms for a 300ms timeout");
        }
    }

    @Test
    void anInterruptStopsTheWait() throws Exception {
        String reply = "HTTP/1.1 200 OK\r\nContent-Length: 1000\r\n\r\n{";
        try (LoopbackServer server = new LoopbackServer(reply, true)) {
            JdkHttpTransport transport = new JdkHttpTransport(loopbackClient());
            TransportRequest request = get(server.uri("/api/v1/x"), Duration.ofSeconds(30));
            AtomicReference<Throwable> outcome = new AtomicReference<>();
            Thread caller = new Thread(() -> {
                try {
                    transport.send(request);
                    outcome.set(new AssertionError("send returned"));
                } catch (Throwable t) {
                    outcome.set(t);
                }
            }, "transport-caller");
            caller.setDaemon(true);
            caller.start();
            Thread.sleep(300);
            caller.interrupt();
            caller.join(10_000);
            assertFalse(caller.isAlive(), "send ignored the interrupt");
            assertInstanceOf(InterruptedException.class, outcome.get());
        }
    }

    @Test
    void refusesAClientThatFollowsRedirects() {
        // A followed redirect would carry the API key header to whatever host the Location names.
        for (HttpClient.Redirect policy : List.of(HttpClient.Redirect.NORMAL, HttpClient.Redirect.ALWAYS)) {
            HttpClient client = HttpClient.newBuilder().followRedirects(policy).build();
            IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                    () -> new JdkHttpTransport(client));
            assertTrue(e.getMessage().contains("Redirect.NEVER"), e.getMessage());
        }
        assertNotNull(new JdkHttpTransport(HttpClient.newHttpClient()));
        assertNotNull(new JdkHttpTransport(loopbackClient()));
    }

    @Test
    void anInvalidHeaderValueIsRefusedWithoutEchoingIt() {
        JdkHttpTransport transport = new JdkHttpTransport(loopbackClient());
        TransportRequest request = new TransportRequest(
                "GET",
                URI.create("http://127.0.0.1:9/api/v1/x"),
                Map.of("X-SentiSense-API-Key", "ss_live_SECRETHALF\nOTHERHALF"),
                null,
                Duration.ofSeconds(1));
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> transport.send(request));
        assertTrue(e.getMessage().contains("X-SentiSense-API-Key"), e.getMessage());
        for (Throwable t = e; t != null; t = t.getCause()) {
            assertFalse(String.valueOf(t.getMessage()).contains("SECRETHALF"),
                    "the header value leaked into " + t.getClass().getName());
        }
    }

    /** Answers every connection with one fixed reply, then closes it or holds it open. */
    static final class LoopbackServer implements AutoCloseable {
        private final ServerSocket socket;
        private final List<Socket> accepted = new CopyOnWriteArrayList<>();

        LoopbackServer(String reply, boolean holdOpen) throws IOException {
            socket = new ServerSocket();
            socket.bind(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), 0));
            Thread thread = new Thread(() -> serve(reply, holdOpen), "loopback-server");
            thread.setDaemon(true);
            thread.start();
        }

        private void serve(String reply, boolean holdOpen) {
            try {
                while (!socket.isClosed()) {
                    Socket s = socket.accept();
                    accepted.add(s);
                    skipRequestHead(s.getInputStream());
                    OutputStream out = s.getOutputStream();
                    out.write(reply.getBytes(StandardCharsets.ISO_8859_1));
                    out.flush();
                    if (!holdOpen) {
                        s.close();
                    }
                }
            } catch (IOException e) {
                // close() shut the socket.
            }
        }

        private static void skipRequestHead(InputStream in) throws IOException {
            byte[] end = {'\r', '\n', '\r', '\n'};
            int matched = 0;
            int b;
            while ((b = in.read()) != -1) {
                matched = b == end[matched] ? matched + 1 : (b == '\r' ? 1 : 0);
                if (matched == end.length) {
                    return;
                }
            }
        }

        URI uri(String path) {
            return URI.create("http://127.0.0.1:" + socket.getLocalPort() + path);
        }

        @Override
        public void close() throws IOException {
            socket.close();
            for (Socket s : accepted) {
                s.close();
            }
        }
    }
}
