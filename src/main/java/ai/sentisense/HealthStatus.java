package ai.sentisense;

/**
 * What {@link SentiSense#health()} found: whether the API answered and accepted the key.
 */
public final class HealthStatus {
    private final boolean ok;
    private final boolean reachable;
    private final Boolean keyValid;
    private final Integer status;
    private final long latencyMs;
    private final SentiSenseException error;

    HealthStatus(
            boolean ok,
            boolean reachable,
            Boolean keyValid,
            Integer status,
            long latencyMs,
            SentiSenseException error) {
        this.ok = ok;
        this.reachable = reachable;
        this.keyValid = keyValid;
        this.status = status;
        this.latencyMs = latencyMs;
        this.error = error;
    }

    /**
     * Whether the API answered and accepted the key.
     *
     * @return {@code true} when the check passed
     */
    public boolean isOk() {
        return ok;
    }

    /**
     * Whether an HTTP response arrived, whatever its status. {@code false} means the request never
     * got one: see {@link #getError()} for the reason (DNS, refused connection, proxy, TLS or
     * timeout).
     *
     * @return {@code true} when a response arrived
     */
    public boolean isReachable() {
        return reachable;
    }

    /**
     * Whether the API accepted the key: {@code true} when it did, {@code false} when it refused it
     * (401 or 403), and {@code null} when the response says nothing about the key: no response, a
     * 429, or a server error.
     *
     * @return the verdict on the key, or {@code null}
     */
    public Boolean getKeyValid() {
        return keyValid;
    }

    /**
     * The HTTP status of the response.
     *
     * @return the status, or {@code null} when no response arrived
     */
    public Integer getStatus() {
        return status;
    }

    /**
     * Milliseconds from sending the request to the response or the failure.
     *
     * @return the latency in milliseconds
     */
    public long getLatencyMs() {
        return latencyMs;
    }

    /**
     * The exception the same request would have thrown from any other method, such as a
     * {@link NetworkException} or an {@link AuthenticationException}.
     *
     * @return the error, or {@code null} when {@link #isOk()}
     */
    public SentiSenseException getError() {
        return error;
    }

    @Override
    public String toString() {
        return "HealthStatus{ok=" + ok + ", reachable=" + reachable + ", keyValid=" + keyValid
                + ", status=" + status + ", latencyMs=" + latencyMs
                + (error == null ? "" : ", error=" + error.getMessage()) + "}";
    }
}
