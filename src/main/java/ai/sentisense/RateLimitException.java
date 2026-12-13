package ai.sentisense;

import ai.sentisense.models.ErrorBody;

/**
 * HTTP 429. Check {@link #getCode()} to tell the kinds apart:
 *
 * <ul>
 *   <li>{@code "rate_limit_exceeded"}: the per-minute limit. The client retries it after
 *       {@code Retry-After} before throwing, so you see this only once retries are used up, or
 *       at once when the server asks for a wait longer than the client's 120-second budget.
 *   <li>{@code "quota_exceeded"}: the monthly request allowance is used up. Thrown on the first
 *       response without retrying; the message says when the allowance resets.
 *   <li>{@code "key_limit_reached"}: a temporary key used its daily or total allowance. Thrown
 *       on the first response without retrying.
 * </ul>
 *
 * <p>On a free key, {@code getBody().getUpgrade()} says what PRO adds.
 */
public class RateLimitException extends SentiSenseException {
    private static final long serialVersionUID = 1L;

    private final Double retryAfter;

    /**
     * Creates the exception.
     *
     * @param message what went wrong
     * @param code the body's {@code error} code, or {@code null}
     * @param retryAfter seconds to wait, or {@code null}
     * @param body the parsed body, or {@code null}
     */
    public RateLimitException(String message, String code, Double retryAfter, ErrorBody body) {
        super(message, 429, code, body);
        this.retryAfter = retryAfter;
    }

    /**
     * Seconds to wait before retrying, from the server's {@code Retry-After} header, never less
     * than 0.5 and not capped, so it is the server's real figure. {@code null} when the header was
     * absent or carried an HTTP-date instead of a number of seconds.
     *
     * @return the wait in seconds, or {@code null}
     */
    public Double getRetryAfter() {
        return retryAfter;
    }
}
