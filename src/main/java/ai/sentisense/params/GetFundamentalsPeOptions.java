package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Options for <code>stocks().getFundamentalsPe()</code>: <code>interval</code>, and either
 * <code>range</code> or a <code>from</code>/<code>to</code> window, never both. Omitted, the API
 * serves quarterly points over 5 years.
 */
public final class GetFundamentalsPeOptions {
    private String interval;
    private String range;
    private String from;
    private String to;

    /** Creates empty options: every parameter is optional. */
    public GetFundamentalsPeOptions() {
    }

    /**
     * Spacing of the history points: <code>"daily"</code>, <code>"weekly"</code>,
     * <code>"quarterly"</code> (the API's default, one point on the first session after each
     * filing) or <code>"annual"</code>.
     *
     * @param interval the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetFundamentalsPeOptions interval(String interval) {
        this.interval = interval;
        return this;
    }

    /**
     * How far back the history reaches, counted from the newest session: <code>"1Y"</code>,
     * <code>"3Y"</code>, <code>"5Y"</code> (the API's default), <code>"10Y"</code> or
     * <code>"MAX"</code>. Not combined with <code>from</code> or <code>to</code>.
     *
     * @param range the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetFundamentalsPeOptions range(String range) {
        this.range = range;
        return this;
    }

    /**
     * First history date, <code>"YYYY-MM-DD"</code>, inclusive. Not combined with
     * <code>range</code>.
     *
     * @param from the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetFundamentalsPeOptions from(String from) {
        this.from = from;
        return this;
    }

    /**
     * Last history date, <code>"YYYY-MM-DD"</code>, inclusive. Not combined with
     * <code>range</code>.
     *
     * @param to the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetFundamentalsPeOptions to(String to) {
        this.to = to;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     * @throws IllegalArgumentException when <code>range</code> is set together with
     *     <code>from</code> or <code>to</code>
     */
    public Map<String, Object> toQueryParams() {
        if (range != null && (from != null || to != null)) {
            throw new IllegalArgumentException(
                    "getFundamentalsPe: pass either range or from/to, not both");
        }
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "interval", this.interval);
        QueryMaps.put(result, "range", this.range);
        QueryMaps.put(result, "from", this.from);
        QueryMaps.put(result, "to", this.to);
        return result;
    }
}
