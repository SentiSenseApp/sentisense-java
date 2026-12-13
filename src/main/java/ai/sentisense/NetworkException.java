package ai.sentisense;

/**
 * No HTTP response arrived: a DNS failure, a refused or dropped connection, a proxy that refused
 * the tunnel, a TLS failure, or no answer within the client's timeout. The client retries these up
 * to {@code maxRetries} times with backoff, as it does a server error, before throwing.
 *
 * <p>{@link #getStatus()} is {@code null}, because no response arrived. {@link #getCode()} names
 * the failure, with the same values as the other SentiSense SDKs: {@code "timeout"} when no
 * response arrived in time, {@code "proxy_error"} when a proxy refused the tunnel,
 * {@code "ssl_error"} for a TLS failure, a system error name when there is one
 * ({@code "ENOTFOUND"} for a DNS failure, {@code "ECONNREFUSED"}, {@code "ECONNRESET"}), and
 * {@code "network_error"} otherwise. The message carries the host and the underlying reason, and
 * {@link #getCause()} is the exception the transport threw.
 */
public class NetworkException extends SentiSenseException {
    private static final long serialVersionUID = 1L;

    /**
     * Creates a network failure.
     *
     * @param message what went wrong, naming the host
     * @param code the failure code, such as {@code "timeout"} or {@code "ENOTFOUND"}
     * @param cause the exception the transport threw, or {@code null}
     */
    public NetworkException(String message, String code, Throwable cause) {
        super(message, null, code, null, cause);
    }
}
