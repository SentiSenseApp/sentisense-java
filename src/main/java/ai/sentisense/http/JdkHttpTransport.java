package ai.sentisense.http;

import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * The default {@link Transport}, built on the JDK's {@link HttpClient}.
 *
 * <p>The request's timeout bounds the whole exchange, from sending the request to reading the
 * last byte of the body. Redirects are never followed, so the API key header only goes to the
 * host it was addressed to.
 */
public final class JdkHttpTransport implements Transport {
    private final HttpClient client;

    /**
     * Creates a transport with its own {@link HttpClient}.
     *
     * @param connectTimeout how long to wait for a connection
     */
    public JdkHttpTransport(Duration connectTimeout) {
        this(HttpClient.newBuilder()
                .connectTimeout(Objects.requireNonNull(connectTimeout, "connectTimeout"))
                .followRedirects(HttpClient.Redirect.NEVER)
                .build());
    }

    /**
     * Creates a transport over an {@link HttpClient} you configured (proxy, SSL context,
     * executor). The client must not follow redirects: a followed redirect would carry the API
     * key header to whatever host the {@code Location} names.
     *
     * @param client the client to send requests with
     * @throws IllegalArgumentException when the client's redirect policy is not
     *     {@link HttpClient.Redirect#NEVER}
     */
    public JdkHttpTransport(HttpClient client) {
        Objects.requireNonNull(client, "client");
        if (client.followRedirects() != HttpClient.Redirect.NEVER) {
            throw new IllegalArgumentException(
                    "The HttpClient follows redirects (" + client.followRedirects() + "). Build it with "
                            + "followRedirects(HttpClient.Redirect.NEVER) so the API key header is "
                            + "never sent to another host.");
        }
        this.client = client;
    }

    @Override
    public TransportResponse send(TransportRequest request)
            throws IOException, InterruptedException {
        HttpRequest.Builder builder = HttpRequest.newBuilder(request.getUri())
                .timeout(request.getTimeout());
        for (Map.Entry<String, String> header : request.getHeaders().entrySet()) {
            try {
                builder.header(header.getKey(), header.getValue());
            } catch (IllegalArgumentException e) {
                // The JDK's message quotes the value, and the value may be the API key, so
                // neither that message nor the exception carrying it goes any further.
                throw new IllegalArgumentException(
                        "The " + header.getKey() + " header has a value that cannot be sent");
            }
        }
        byte[] body = request.getBody();
        builder.method(
                request.getMethod(),
                body == null
                        ? HttpRequest.BodyPublishers.noBody()
                        : HttpRequest.BodyPublishers.ofByteArray(body));

        // HttpClient's own request timeout stops once the response headers arrive, so a body
        // that stalls would hold the caller indefinitely. This deadline covers the body too.
        CompletableFuture<HttpResponse<byte[]>> pending =
                client.sendAsync(builder.build(), HttpResponse.BodyHandlers.ofByteArray());
        HttpResponse<byte[]> response;
        try {
            response = pending.get(timeoutMillis(request.getTimeout()), TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            pending.cancel(true);
            throw new HttpTimeoutException("request timed out");
        } catch (InterruptedException e) {
            pending.cancel(true);
            throw e;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof IOException) {
                throw (IOException) cause;
            }
            if (cause instanceof RuntimeException) {
                throw (RuntimeException) cause;
            }
            if (cause instanceof Error) {
                throw (Error) cause;
            }
            throw new IOException(String.valueOf(cause), cause);
        }
        return new TransportResponse(
                response.statusCode(), response.headers().map(), response.body());
    }

    private static long timeoutMillis(Duration timeout) {
        try {
            return Math.max(1, timeout.toMillis());
        } catch (ArithmeticException e) {
            return Long.MAX_VALUE;
        }
    }
}
