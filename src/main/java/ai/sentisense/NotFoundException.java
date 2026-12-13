package ai.sentisense;

import ai.sentisense.models.ErrorBody;

/**
 * HTTP 404: an unknown or uncovered ticker, entity or id. {@link #getCode()} says which
 * ({@code "not_found"}, {@code "entity_not_found"}, {@code "no_coverage"}, ...), and
 * {@link #getBody()} carries the {@code coverage} block and any {@code suggestions}.
 */
public class NotFoundException extends SentiSenseException {
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception.
     *
     * @param message what went wrong
     * @param code the body's {@code error} code, or {@code null}
     * @param body the parsed body, or {@code null}
     */
    public NotFoundException(String message, String code, ErrorBody body) {
        super(message, 404, code, body);
    }
}
