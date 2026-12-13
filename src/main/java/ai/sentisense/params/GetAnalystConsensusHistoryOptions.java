package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetAnalystConsensusHistoryOptions {
    private String from;
    private String to;
    private Integer limit;

    /** Creates empty options: every parameter is optional. */
    public GetAnalystConsensusHistoryOptions() {
    }

    /**
     * First snapshot date, inclusive, as <code>"YYYY-MM-DD"</code>.
     *
     * @param from the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetAnalystConsensusHistoryOptions from(String from) {
        this.from = from;
        return this;
    }

    /**
     * Last snapshot date, inclusive, as <code>"YYYY-MM-DD"</code>.
     *
     * @param to the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetAnalystConsensusHistoryOptions to(String to) {
        this.to = to;
        return this;
    }

    /**
     * Maximum rows to return, 1 to 366. Omitted, the API uses 90.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetAnalystConsensusHistoryOptions limit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "from", this.from);
        QueryMaps.put(result, "to", this.to);
        QueryMaps.put(result, "limit", this.limit);
        return result;
    }
}
