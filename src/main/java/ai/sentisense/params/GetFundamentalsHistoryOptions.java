package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Options for <code>stocks().getFundamentalsHistory()</code>.
 */
public final class GetFundamentalsHistoryOptions {
    private String timeframe;
    private Integer limit;

    /** Creates empty options: every parameter is optional. */
    public GetFundamentalsHistoryOptions() {
    }

    /**
     * <code>"quarterly"</code> (the API's default) or <code>"annual"</code>.
     *
     * @param timeframe the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetFundamentalsHistoryOptions timeframe(String timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    /**
     * Periods to return. The API defaults to 12 quarters or 10 years and clamps anything above 40
     * quarters or 20 years to that cap.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetFundamentalsHistoryOptions limit(Integer limit) {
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
        QueryMaps.put(result, "timeframe", this.timeframe);
        QueryMaps.put(result, "limit", this.limit);
        return result;
    }
}
