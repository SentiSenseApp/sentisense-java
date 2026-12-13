package ai.sentisense;

import ai.sentisense.models.ErrorBody;

/**
 * Any other error status from the API, such as a 400 for an invalid parameter or a 500 that
 * outlasted the retries.
 */
public class ApiException extends SentiSenseException {
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception.
     *
     * @param message what went wrong
     * @param status the HTTP status
     * @param code the body's {@code error} code, or {@code null}
     * @param body the parsed body, or {@code null}
     */
    public ApiException(String message, int status, String code, ErrorBody body) {
        super(message, status, code, body);
    }
}
