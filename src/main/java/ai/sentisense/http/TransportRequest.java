package ai.sentisense.http;

import java.net.URI;
import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** One HTTP request, as built by the client. Immutable. */
public final class TransportRequest {
    private final String method;
    private final URI uri;
    private final Map<String, String> headers;
    private final byte[] body;
    private final Duration timeout;

    /**
     * Creates a request.
     *
     * @param method the HTTP method, {@code "GET"} or {@code "POST"}
     * @param uri the absolute request URI, query string included
     * @param headers the request headers
     * @param body the request body, or {@code null} for none
     * @param timeout how long to wait for the whole response
     */
    public TransportRequest(
            String method, URI uri, Map<String, String> headers, byte[] body, Duration timeout) {
        this.method = Objects.requireNonNull(method, "method");
        this.uri = Objects.requireNonNull(uri, "uri");
        this.headers = Collections.unmodifiableMap(new LinkedHashMap<>(headers));
        this.body = body == null ? null : body.clone();
        this.timeout = Objects.requireNonNull(timeout, "timeout");
    }

    /**
     * The HTTP method.
     *
     * @return {@code "GET"} or {@code "POST"}
     */
    public String getMethod() {
        return method;
    }

    /**
     * The absolute request URI, query string included.
     *
     * @return the URI
     */
    public URI getUri() {
        return uri;
    }

    /**
     * The request headers.
     *
     * @return an unmodifiable map
     */
    public Map<String, String> getHeaders() {
        return headers;
    }

    /**
     * One header by name, ignoring case.
     *
     * @param name the header name
     * @return the value, or {@code null} when absent
     */
    public String getHeader(String name) {
        for (Map.Entry<String, String> e : headers.entrySet()) {
            if (e.getKey().equalsIgnoreCase(name)) {
                return e.getValue();
            }
        }
        return null;
    }

    /**
     * The request body.
     *
     * @return a copy of the body, or {@code null} when there is none
     */
    public byte[] getBody() {
        return body == null ? null : body.clone();
    }

    /**
     * How long to wait for the whole response.
     *
     * @return the timeout
     */
    public Duration getTimeout() {
        return timeout;
    }
}
