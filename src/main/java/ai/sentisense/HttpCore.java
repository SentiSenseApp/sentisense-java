package ai.sentisense;

import ai.sentisense.http.Transport;
import ai.sentisense.http.TransportRequest;
import ai.sentisense.http.TransportResponse;
import ai.sentisense.models.ErrorBody;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.net.http.HttpConnectTimeoutException;
import java.net.http.HttpTimeoutException;
import java.nio.channels.UnresolvedAddressException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.DoubleSupplier;
import java.util.function.IntConsumer;
import javax.net.ssl.SSLException;

/** Builds requests, runs the retry loop and maps responses to models or exceptions. */
final class HttpCore {
    static final String DEFAULT_BASE_URL = "https://app.sentisense.ai";
    static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(30);
    static final Duration DEFAULT_CONNECT_TIMEOUT = Duration.ofSeconds(10);
    static final int DEFAULT_MAX_RETRIES = 3;

    static final long BASE_DELAY_MS = 1_000;
    static final long MAX_DELAY_MS = 60_000;
    /** Used when a 202 arrives without a usable Retry-After header. */
    static final double DEEP_HISTORY_FALLBACK_WAIT_S = 3;
    /**
     * Upper bounds on a server-supplied Retry-After. Rate limiting gets the longer ceiling because
     * a genuine limit window is legitimately minutes, while a deep-history warm-up is seconds.
     */
    static final double MAX_DEEP_HISTORY_WAIT_S = 30;
    static final double MAX_RATE_LIMIT_WAIT_S = 120;
    static final double RATE_LIMIT_FALLBACK_WAIT_S = 60;

    /**
     * Error codes of the 429s that no wait inside this process can clear: the monthly allowance
     * and the daily cap of a temporary key. Retrying either only stalls the caller.
     */
    static final Set<String> NON_RETRYABLE_429_CODES = Set.of("quota_exceeded", "key_limit_reached");

    /**
     * The code of the exception a refused path argument throws (empty, whitespace only, "." or
     * ".."). No request was sent.
     */
    static final String INVALID_ARGUMENT = "invalid_argument";

    /** Pauses the calling thread; replaced in tests so retries do not really wait. */
    @FunctionalInterface
    interface Sleeper {
        void sleep(long millis) throws InterruptedException;
    }

    static final ObjectMapper MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private final URI baseUri;
    private final String apiKey;
    private final Duration timeout;
    private final int maxRetries;
    private final String userAgent;
    private final Transport transport;
    private final Sleeper sleeper;
    private final DoubleSupplier random;

    HttpCore(
            URI baseUri,
            String apiKey,
            Duration timeout,
            int maxRetries,
            String userAgent,
            Transport transport,
            Sleeper sleeper,
            DoubleSupplier random) {
        this.baseUri = baseUri;
        this.apiKey = apiKey;
        this.timeout = timeout;
        this.maxRetries = maxRetries;
        this.userAgent = userAgent;
        this.transport = transport;
        this.sleeper = sleeper;
        this.random = random;
    }

    String userAgent() {
        return userAgent;
    }

    static TypeFactory types() {
        return MAPPER.getTypeFactory();
    }

    // ── Requests ─────────────────────────────────────────────────

    <T> T get(String path, Map<String, ?> params, JavaType type) {
        return decode(path, getRaw(path, params), type);
    }

    <T> T get(String path, Map<String, ?> params, Class<T> type) {
        return get(path, params, types().constructType(type));
    }

    JsonNode getTree(String path, Map<String, ?> params) {
        return get(path, params, types().constructType(JsonNode.class));
    }

    <T> T post(String path, Object body, Class<T> type) {
        URI uri = buildUri(path, null);
        byte[] payload;
        try {
            payload = MAPPER.writeValueAsBytes(body);
        } catch (JsonProcessingException e) {
            throw new SentiSenseException("Could not encode the request body: " + e.getMessage(), e);
        }
        Map<String, String> headers = baseHeaders();
        headers.put("Content-Type", "application/json");
        TransportRequest request = new TransportRequest("POST", uri, headers, payload, timeout);
        return decode(path, execute(request, maxRetries, null), types().constructType(type));
    }

    /**
     * One GET with its own retry budget, reporting the status of every response that arrives.
     * Used by the health check, which must not retry.
     */
    JsonNode getTree(String path, Map<String, ?> params, int retries, IntConsumer onStatus) {
        URI uri = buildUri(path, params);
        TransportRequest request = new TransportRequest("GET", uri, baseHeaders(), null, timeout);
        return decode(path, execute(request, retries, onStatus), types().constructType(JsonNode.class));
    }

    private TransportResponse getRaw(String path, Map<String, ?> params) {
        URI uri = buildUri(path, params);
        return execute(new TransportRequest("GET", uri, baseHeaders(), null, timeout), maxRetries, null);
    }

    /**
     * Sends a request, retrying the per-minute 429, server errors and network failures up to
     * {@code retries} times, and returns the first 2xx response or throws the mapped exception.
     */
    private TransportResponse execute(TransportRequest request, int retries, IntConsumer onStatus) {
        boolean isGet = "GET".equals(request.getMethod());
        long delayMs = 0;
        for (int attempt = 0; attempt <= retries; attempt++) {
            if (delayMs > 0) {
                sleep(delayMs);
                delayMs = 0;
            }
            TransportResponse response;
            try {
                response = transport.send(request);
            } catch (IOException e) {
                // No usable response arrived (DNS, refused or dropped connection, proxy, TLS,
                // timeout). Retry with the same backoff as a server error, then throw it with the
                // host and the underlying reason.
                if (attempt < retries) {
                    delayMs = backoffMs(attempt);
                    continue;
                }
                throw networkError(e, request, attempt + 1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new SentiSenseException("Interrupted while waiting for the response", e);
            }
            int status = response.getStatus();
            if (onStatus != null) {
                onStatus.accept(status);
            }

            // 202 means a deep chart range is still being built server-side. It is a 2xx, so
            // without this it would decode as "no data" rather than "not ready yet". Retry
            // honouring Retry-After, then surface it.
            if (isGet && status == 202) {
                double waitS = retryAfterSeconds(
                        response.getHeader("Retry-After"),
                        DEEP_HISTORY_FALLBACK_WAIT_S,
                        MAX_DEEP_HISTORY_WAIT_S);
                if (attempt < retries) {
                    delayMs = Math.round(waitS * 1000);
                    continue;
                }
                throw new DeepHistoryUnavailableException(
                        "Deep history is still being assembled. Retry in a few seconds.", waitS);
            }

            if (!isOk(status)) {
                // The monthly allowance is spent: no wait inside this process will clear it.
                // Surface it at once with the server's message, which says when it resets.
                if (status == 429 && isAllowanceExhausted(response)) {
                    throw errorFor(response);
                }
                boolean retryable = status == 429 || status >= 500;
                if (retryable && attempt < retries) {
                    if (status == 429 || status == 503) {
                        // The server knows when it will have capacity and we do not, so its
                        // Retry-After beats our own backoff guess.
                        double requestedS = retryAfterSeconds(
                                response.getHeader("Retry-After"),
                                RATE_LIMIT_FALLBACK_WAIT_S,
                                Double.POSITIVE_INFINITY);
                        if (requestedS > MAX_RATE_LIMIT_WAIT_S) {
                            // Retrying early would spend another request against a server that
                            // just said it is not ready. Hand the caller the figure instead. A
                            // 429 stays a RateLimitException with its own status and code, so a
                            // caller's rate-limit handling sees it.
                            if (status == 429) {
                                throw errorFor(response);
                            }
                            ErrorBody body = readErrorBody(response);
                            throw new TemporarilyUnavailableException(
                                    "Server asked for a " + Math.round(requestedS)
                                            + "s wait, longer than this client's "
                                            + Math.round(MAX_RATE_LIMIT_WAIT_S) + "s budget",
                                    requestedS,
                                    codeOf(body),
                                    body);
                        }
                        delayMs = Math.round(requestedS * 1000);
                    } else {
                        delayMs = backoffMs(attempt);
                    }
                    continue;
                }
                throw errorFor(response);
            }
            return response;
        }
        throw new SentiSenseException("All retries exhausted");
    }

    /** Exponential backoff with up to a second of jitter, for server errors and network failures. */
    private long backoffMs(int attempt) {
        return Math.min(BASE_DELAY_MS * (1L << Math.min(attempt, 20)), MAX_DELAY_MS)
                + Math.round(random.getAsDouble() * 1000);
    }

    private Map<String, String> baseHeaders() {
        Map<String, String> headers = new LinkedHashMap<>();
        headers.put("Accept", "application/json");
        headers.put("X-SentiSense-API-Key", apiKey);
        headers.put("User-Agent", userAgent);
        return headers;
    }

    // ── Network failures ─────────────────────────────────────────

    private static NetworkException networkError(IOException error, TransportRequest request, int attempts) {
        URI uri = request.getUri();
        String host = uri.getPort() == -1 ? uri.getHost() : uri.getHost() + ":" + uri.getPort();
        String tries = attempts > 1 ? " (gave up after " + attempts + " attempts)" : "";
        String code = networkCode(error);
        if (code.equals("timeout")) {
            String message = hasInChain(error, HttpConnectTimeoutException.class)
                    ? "Connecting to " + host + " timed out" + tries
                    : "Request to " + host + " timed out after " + request.getTimeout().toMillis() + "ms" + tries;
            return new NetworkException(message, code, error);
        }
        return new NetworkException("Could not reach " + host + ": " + networkReason(error) + tries, code, error);
    }

    /** The exceptions behind a failure, outermost first, without cycles. */
    private static List<Throwable> causeChain(Throwable error) {
        List<Throwable> chain = new ArrayList<>();
        for (Throwable t = error; t != null && chain.size() < 8 && !chain.contains(t); t = t.getCause()) {
            chain.add(t);
        }
        return chain;
    }

    private static boolean hasInChain(Throwable error, Class<? extends Throwable> type) {
        for (Throwable t : causeChain(error)) {
            if (type.isInstance(t)) {
                return true;
            }
        }
        return false;
    }

    /**
     * The code a NetworkException carries, in the vocabulary every SentiSense SDK shares:
     * {@code "timeout"}, {@code "proxy_error"}, {@code "ssl_error"}, a system error name
     * ({@code "ENOTFOUND"}, {@code "ECONNREFUSED"}, {@code "ECONNRESET"}), else
     * {@code "network_error"}.
     */
    static String networkCode(Throwable error) {
        List<Throwable> chain = causeChain(error);
        for (Throwable t : chain) {
            if (t instanceof HttpTimeoutException || t instanceof SocketTimeoutException) {
                return "timeout";
            }
        }
        for (Throwable t : chain) {
            if (t instanceof UnknownHostException || t instanceof UnresolvedAddressException) {
                return "ENOTFOUND";
            }
            if (t instanceof SSLException) {
                return "ssl_error";
            }
        }
        for (Throwable t : chain) {
            String m = lower(t.getMessage());
            if (m.contains("proxy") || m.contains("tunnel")) {
                return "proxy_error";
            }
        }
        for (Throwable t : chain) {
            String m = lower(t.getMessage());
            if (m.contains("connection refused")) {
                return "ECONNREFUSED";
            }
            if (m.contains("no route to host")) {
                return "EHOSTUNREACH";
            }
            if (m.contains("network is unreachable")) {
                return "ENETUNREACH";
            }
            if (m.contains("connection reset")) {
                return "ECONNRESET";
            }
            if (m.contains("timed out")) {
                return "timeout";
            }
        }
        // The JDK client reports a refused connection as a ConnectException with no message.
        if (hasInChain(error, ConnectException.class)) {
            return "ECONNREFUSED";
        }
        return "network_error";
    }

    /**
     * The deepest message behind a failure, or the outermost exception's name when none has one. A
     * DNS failure says so in words, since the JDK's message is only the host name.
     */
    private static String networkReason(Throwable error) {
        for (Throwable t : causeChain(error)) {
            if (t instanceof UnknownHostException || t instanceof UnresolvedAddressException) {
                return "could not resolve the host name";
            }
            if (t instanceof SSLException && t.getMessage() != null && !t.getMessage().trim().isEmpty()) {
                return t.getMessage().trim();
            }
        }
        String reason = null;
        for (Throwable t : causeChain(error)) {
            String m = t.getMessage();
            if (m != null && !m.trim().isEmpty()) {
                reason = m.trim();
            }
        }
        if (reason != null) {
            return reason;
        }
        return hasInChain(error, ConnectException.class) ? "connection refused" : error.getClass().getSimpleName();
    }

    private static String lower(String s) {
        return s == null ? "" : s.toLowerCase(Locale.ROOT);
    }

    private void sleep(long millis) {
        try {
            sleeper.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new SentiSenseException("Interrupted while waiting to retry", e);
        }
    }

    private static boolean isOk(int status) {
        return status >= 200 && status < 300;
    }

    // ── URLs ─────────────────────────────────────────────────────

    /**
     * Every endpoint lives under /api/. Anything else (a page path, another host, or ".."
     * segments that resolve out of /api/) is refused here, before a request or the API key
     * leaves the process.
     */
    URI buildUri(String path, Map<String, ?> params) {
        if (path == null || !path.startsWith("/api/")) {
            throw refuse(path);
        }
        URI resolved;
        try {
            resolved = baseUri.resolve(path).normalize();
        } catch (IllegalArgumentException e) {
            throw refuse(path);
        }
        String rawPath = resolved.getRawPath();
        if (rawPath == null || !rawPath.startsWith("/api/")) {
            throw refuse(path);
        }
        StringBuilder url = new StringBuilder()
                .append(baseUri.getScheme()).append("://").append(baseUri.getRawAuthority())
                .append(rawPath);
        if (params != null) {
            char sep = '?';
            for (Map.Entry<String, ?> e : params.entrySet()) {
                if (e.getKey() == null || e.getValue() == null) {
                    continue;
                }
                url.append(sep).append(encodeQuery(e.getKey()))
                        .append('=').append(encodeQuery(stringify(e.getValue())));
                sep = '&';
            }
        }
        return URI.create(url.toString());
    }

    private static SentiSenseException refuse(String path) {
        String shown = String.valueOf(path);
        if (shown.length() > 78) {
            shown = shown.substring(0, 78);
        }
        return new SentiSenseException(
                "Refusing to request \"" + shown + "\": API paths start with /api/");
    }

    /** A query value as text: numbers without a trailing ".0", lists comma-joined. */
    static String stringify(Object value) {
        if (value instanceof Double || value instanceof Float) {
            double d = ((Number) value).doubleValue();
            if (Double.isFinite(d)) {
                return new BigDecimal(Double.toString(d)).stripTrailingZeros().toPlainString();
            }
            return String.valueOf(d);
        }
        if (value instanceof Collection) {
            StringBuilder out = new StringBuilder();
            for (Object item : (Collection<?>) value) {
                if (out.length() > 0) {
                    out.append(',');
                }
                out.append(stringify(item));
            }
            return out.toString();
        }
        return String.valueOf(value);
    }

    private static String encodeQuery(String s) {
        return URLEncoder.encode(s, StandardCharsets.UTF_8);
    }

    /**
     * Percent-encodes one path segment the way JavaScript's encodeURIComponent does: everything
     * except letters, digits and {@code - _ . ! ~ * ' ( )}.
     */
    static String encodeSegment(String value) {
        if (value == null) {
            throw new SentiSenseException("A path parameter must not be null", null, INVALID_ARGUMENT, null);
        }
        // An empty value leaves the segment blank, and "." or ".." would resolve the path to
        // another endpoint, so each is refused before a request is built.
        if (value.trim().isEmpty() || value.equals(".") || value.equals("..")) {
            throw new SentiSenseException(
                    "A path parameter must not be empty, \".\" or \"..\" (got \"" + value + "\")",
                    null, INVALID_ARGUMENT, null);
        }
        byte[] bytes = value.getBytes(StandardCharsets.UTF_8);
        StringBuilder out = new StringBuilder(bytes.length);
        for (byte b : bytes) {
            int c = b & 0xff;
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')
                    || "-_.!~*'()".indexOf(c) >= 0) {
                out.append((char) c);
            } else {
                out.append('%').append(Character.toUpperCase(Character.forDigit(c >> 4, 16)))
                        .append(Character.toUpperCase(Character.forDigit(c & 0xf, 16)));
            }
        }
        return out.toString();
    }

    // ── Retry-After ──────────────────────────────────────────────

    /**
     * A Retry-After header as a usable number of seconds, clamped to [0.5, maxWaitS], or
     * {@code null} when there is no usable value. Retry-After may legally carry an HTTP-date
     * rather than a number of seconds; anything that is not a finite number is treated as absent.
     */
    static Double clampRetryAfter(String raw, double maxWaitS) {
        if (raw == null || raw.trim().isEmpty()) {
            return null;
        }
        double parsed;
        try {
            parsed = Double.parseDouble(raw.trim());
        } catch (NumberFormatException e) {
            return null;
        }
        if (!Double.isFinite(parsed)) {
            return null;
        }
        return Math.min(Math.max(0.5, parsed), maxWaitS);
    }

    static double retryAfterSeconds(String raw, double defaultS, double maxWaitS) {
        Double clamped = clampRetryAfter(raw, maxWaitS);
        return clamped == null ? defaultS : clamped;
    }

    // ── Responses ────────────────────────────────────────────────

    private <T> T decode(String path, TransportResponse response, JavaType type) {
        byte[] body = response.getBody();
        try {
            if (body.length == 0) {
                throw new SentiSenseException(
                        "Empty response body from " + path, response.getStatus(), null, null);
            }
            return MAPPER.readValue(body, type);
        } catch (IOException e) {
            throw new SentiSenseException(
                    "Could not decode the response from " + path + ": " + e.getMessage(),
                    response.getStatus(), null, null, e);
        }
    }

    <T> T convert(JsonNode node, JavaType type) {
        try {
            return MAPPER.convertValue(node, type);
        } catch (IllegalArgumentException e) {
            throw new SentiSenseException("Could not decode the response: " + e.getMessage(), e);
        }
    }

    private static boolean isAllowanceExhausted(TransportResponse response) {
        String code = codeOf(readErrorBody(response));
        return code != null && NON_RETRYABLE_429_CODES.contains(code);
    }

    /** The body as an object, or {@code null} when it is not a JSON object. */
    static ErrorBody readErrorBody(TransportResponse response) {
        byte[] body = response.getBody();
        if (body.length == 0) {
            return null;
        }
        try {
            JsonNode node = MAPPER.readTree(body);
            if (node == null || !node.isObject()) {
                return null;
            }
            return MAPPER.treeToValue(node, ErrorBody.class);
        } catch (IOException | IllegalArgumentException e) {
            return null;
        }
    }

    private static String codeOf(ErrorBody body) {
        return body == null ? null : body.getError();
    }

    SentiSenseException errorFor(TransportResponse response) {
        ErrorBody body = readErrorBody(response);
        int status = response.getStatus();
        String message = body != null && body.getMessage() != null
                ? body.getMessage()
                : "HTTP " + status;
        String code = codeOf(body);
        switch (status) {
            case 401:
            case 403:
                return new AuthenticationException(message, status, code, body);
            case 404:
                return new NotFoundException(message, code, body);
            case 429:
                // The server's own figure, floored at 0.5s but never capped: a caller running
                // its own backoff should wait as long as the server asked, not our budget.
                return new RateLimitException(
                        message,
                        code,
                        clampRetryAfter(response.getHeader("Retry-After"), Double.POSITIVE_INFINITY),
                        body);
            case 503:
                return new TemporarilyUnavailableException(
                        message,
                        clampRetryAfter(response.getHeader("Retry-After"), Double.POSITIVE_INFINITY),
                        code,
                        body);
            default:
                return new ApiException(message, status, code, body);
        }
    }
}
