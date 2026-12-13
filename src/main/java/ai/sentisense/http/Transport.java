package ai.sentisense.http;

import java.io.IOException;

/**
 * Sends one HTTP request and returns the response, whatever its status.
 *
 * <p>The client builds every request, applies retries and maps errors itself; a transport only
 * moves bytes. The default is {@link JdkHttpTransport}. Supply your own through
 * {@code SentiSense.builder().transport(...)} to route calls through a proxy, add tracing, or
 * answer requests in tests without a network.
 *
 * <p>Implementations must be safe to call from several threads at once.
 */
@FunctionalInterface
public interface Transport {
    /**
     * Sends the request.
     *
     * @param request the request to send
     * @return the response, for any status code
     * @throws IOException on a network failure; throw {@link java.net.http.HttpTimeoutException}
     *     when the request timed out
     * @throws InterruptedException when the calling thread was interrupted
     */
    TransportResponse send(TransportRequest request) throws IOException, InterruptedException;
}
