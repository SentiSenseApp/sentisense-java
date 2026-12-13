package ai.sentisense;

import ai.sentisense.models.ErrorBody;

/**
 * The API key is missing, unknown or not allowed to make this call (HTTP 401 or 403). Also
 * thrown by the client builder, with no status, when no key was given and
 * {@code SENTISENSE_API_KEY} is unset.
 */
public class AuthenticationException extends SentiSenseException {
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception.
     *
     * @param message what went wrong
     * @param status 401, 403, or {@code null} when raised before any request
     * @param code the body's {@code error} code, or {@code null}
     * @param body the parsed body, or {@code null}
     */
    public AuthenticationException(String message, Integer status, String code, ErrorBody body) {
        super(message, status, code, body);
    }
}
