package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Options for <code>insider.getTrades</code>, which can cap its rows on top of the shared lookback
 * window.
 *
 * <p>Rows come newest first. Omitting <code>limit</code> returns every row in the window, exactly as
 * before.
 */
public final class GetInsiderTradesOptions {
    private Integer lookbackDays;
    private Integer limit;

    /** Creates empty options: every parameter is optional. */
    public GetInsiderTradesOptions() {
    }

    /**
     * Number of days to look back (1–365). Defaults to 90.
     *
     * @param lookbackDays the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetInsiderTradesOptions lookbackDays(Integer lookbackDays) {
        this.lookbackDays = lookbackDays;
        return this;
    }

    /**
     * Rows to return, newest first, from the same <code>lookbackDays</code> window. With it,
     * <code>totalCount</code> on the envelope is the number of rows in the whole window, on every tier
     * including PRO. Must be &gt;= 1; the server rejects 0 or negative with HTTP 400
     * (<code>invalid_limit</code>) and caps anything above 1000 at 1000. A free preview still shows at
     * most 5 rows. Omit for every row in the window.
     *
     * <p>Servers released before the week of 2026-11-23 ignore this parameter and return every row in the
     * window.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetInsiderTradesOptions limit(Integer limit) {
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
        QueryMaps.put(result, "lookbackDays", this.lookbackDays);
        QueryMaps.put(result, "limit", this.limit);
        return result;
    }
}
