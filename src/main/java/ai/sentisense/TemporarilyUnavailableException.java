package ai.sentisense;

import ai.sentisense.models.ErrorBody;

/**
 * The server is busy for longer than the client will wait (HTTP 503).
 *
 * <p>The client honours short {@code Retry-After} waits on its own, so you normally never see
 * this. It is thrown when a 503 asks for a wait longer than the client's 120-second budget, and
 * when a 503 outlasts the retries. A 429 asking for a long wait is a {@link RateLimitException}. A batch job can keep the results it already has and
 * resume after {@link #getRetryAfter()} seconds instead of retrying into a server that said it
 * is not ready.
 */
public class TemporarilyUnavailableException extends SentiSenseException {
    private static final long serialVersionUID = 1L;

    private final Double retryAfter;

    /**
     * Creates the exception.
     *
     * @param message what went wrong
     * @param retryAfter seconds the server asked to wait, or {@code null}
     * @param code the body's {@code error} code, or {@code null}
     * @param body the parsed body, or {@code null}
     */
    public TemporarilyUnavailableException(
            String message, Double retryAfter, String code, ErrorBody body) {
        super(message, 503, code, body);
        this.retryAfter = retryAfter;
    }

    /**
     * Seconds the server asked us to wait, from its {@code Retry-After} header. Not capped,
     * because the point of this exception is to hand you the server's real figure.
     *
     * @return the wait in seconds, or {@code null} when the server gave none
     */
    public Double getRetryAfter() {
        return retryAfter;
    }
}
