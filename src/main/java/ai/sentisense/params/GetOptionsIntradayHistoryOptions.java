package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetOptionsIntradayHistoryOptions {
    private String session;

    /** Creates empty options: every parameter is optional. */
    public GetOptionsIntradayHistoryOptions() {
    }

    /**
     * Trading session date, <code>"YYYY-MM-DD"</code> (Eastern). Omitted, the server serves the
     * session the intraday board ran most recently: today's once the first cycle lands at 09:45 ET,
     * the previous session before that. Read <code>OptionsIntradayHistory.session</code> for the date
     * served. A malformed or future date is rejected with HTTP 400, code <code>invalid_session</code>.
     *
     * @param session the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetOptionsIntradayHistoryOptions session(String session) {
        this.session = session;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "session", this.session);
        return result;
    }
}
