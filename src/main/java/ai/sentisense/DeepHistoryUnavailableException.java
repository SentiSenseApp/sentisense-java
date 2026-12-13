package ai.sentisense;

/**
 * A deep chart range is still being assembled (HTTP 202).
 *
 * <p>The API answers 202 for {@code "10Y"} and {@code "MAX"} the first time a rarely requested
 * stock is asked for. It deliberately does not substitute a shorter range, so a successful
 * response always carries the timeframe you asked for. The client waits and retries on its own;
 * this is thrown only once retries are used up. Retry after a few seconds.
 */
public class DeepHistoryUnavailableException extends SentiSenseException {
    private static final long serialVersionUID = 1L;

    private final Double retryAfter;

    /**
     * Creates the exception.
     *
     * @param message what went wrong
     * @param retryAfter seconds the server suggested waiting, or {@code null}
     */
    public DeepHistoryUnavailableException(String message, Double retryAfter) {
        super(message, 202, null, null);
        this.retryAfter = retryAfter;
    }

    /**
     * Seconds to wait before asking again, from {@code Retry-After} (clamped to [0.5, 30]), or 3
     * when the server gave none.
     *
     * @return the wait in seconds, or {@code null}
     */
    public Double getRetryAfter() {
        return retryAfter;
    }
}
