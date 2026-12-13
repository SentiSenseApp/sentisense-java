package ai.sentisense.http;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** One HTTP response, as returned by a {@link Transport}. Immutable. */
public final class TransportResponse {
    private static final byte[] EMPTY = new byte[0];

    private final int status;
    private final Map<String, List<String>> headers;
    private final byte[] body;

    /**
     * Creates a response.
     *
     * @param status the HTTP status code
     * @param headers the response headers; names are matched ignoring case
     * @param body the response body, or {@code null} for an empty one
     */
    public TransportResponse(int status, Map<String, List<String>> headers, byte[] body) {
        this.status = status;
        Map<String, List<String>> copy = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        if (headers != null) {
            for (Map.Entry<String, List<String>> e : headers.entrySet()) {
                if (e.getKey() != null) {
                    copy.put(e.getKey(), List.copyOf(e.getValue()));
                }
            }
        }
        this.headers = Collections.unmodifiableMap(copy);
        this.body = body == null ? EMPTY : body.clone();
    }

    /**
     * The HTTP status code.
     *
     * @return the status
     */
    public int getStatus() {
        return status;
    }

    /**
     * The response headers, with case-insensitive names.
     *
     * @return an unmodifiable map
     */
    public Map<String, List<String>> getHeaders() {
        return headers;
    }

    /**
     * The first value of a header, ignoring case.
     *
     * @param name the header name
     * @return the value, or {@code null} when absent
     */
    public String getHeader(String name) {
        List<String> values = headers.get(name);
        return values == null || values.isEmpty() ? null : values.get(0);
    }

    /**
     * The response body.
     *
     * @return a copy of the body, empty when there was none
     */
    public byte[] getBody() {
        return body.clone();
    }
}
