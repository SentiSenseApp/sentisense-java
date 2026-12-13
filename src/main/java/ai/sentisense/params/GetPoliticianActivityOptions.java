package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Options for <code>politicians.getActivity</code>, which pages on top of the shared lookback
 * window.
 *
 * <p>The market-wide feed is far longer than one response: a 90-day window is routinely well over a
 * thousand disclosures and the server returns 200 of them by default. Read <code>totalCount</code>
 * on the envelope to size the walk, then step through with <code>limit</code> and
 * <code>offset</code>. Omitting both keeps the original single 200-row request.
 */
public final class GetPoliticianActivityOptions {
    private Integer lookbackDays;
    private Integer limit;
    private Integer offset;

    /** Creates empty options: every parameter is optional. */
    public GetPoliticianActivityOptions() {
    }

    /**
     * Number of days to look back (1-365). Defaults to 90.
     *
     * @param lookbackDays the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetPoliticianActivityOptions lookbackDays(Integer lookbackDays) {
        this.lookbackDays = lookbackDays;
        return this;
    }

    /**
     * Rows to return. Must be &gt;= 1; the server rejects 0 or negative with HTTP 400
     * (<code>invalid_limit</code>) and caps anything above 500 at 500. Omit for the default 200.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetPoliticianActivityOptions limit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * Row offset to start from. Defaults to 0, and unlike the holders endpoint it works without
     * <code>limit</code>. An offset past the end returns an empty <code>data</code> array, not an
     * error.
     *
     * @param offset the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetPoliticianActivityOptions offset(Integer offset) {
        this.offset = offset;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "lookbackDays", this.lookbackDays);
        QueryMaps.put(result, "limit", this.limit);
        QueryMaps.put(result, "offset", this.offset);
        return result;
    }
}
