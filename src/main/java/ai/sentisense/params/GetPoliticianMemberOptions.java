package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Paging over one member's trade history on <code>getMember</code>.
 */
public final class GetPoliticianMemberOptions {
    private Integer limit;
    private Integer offset;

    /** Creates empty options: every parameter is optional. */
    public GetPoliticianMemberOptions() {
    }

    /**
     * Trades to return. Must be &gt;= 1; the server rejects 0 or negative with HTTP 400
     * (<code>invalid_limit</code>) and caps anything above 500 at 500. Omit for the default 200, which
     * covers a member's entire history for all but a dozen of them.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetPoliticianMemberOptions limit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * Trade offset to start from. Defaults to 0. An offset past the end returns an empty
     * <code>recentTrades</code> array, not an error.
     *
     * @param offset the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetPoliticianMemberOptions offset(Integer offset) {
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
        QueryMaps.put(result, "limit", this.limit);
        QueryMaps.put(result, "offset", this.offset);
        return result;
    }
}
