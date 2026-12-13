package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The window for the methods of <code>NewsSignalsResource</code>: either <code>days</code>, or
 * <code>from</code> and <code>to</code> together. Leave all three unset for the API's default, the
 * last 30 closed days.
 *
 * <pre>{@code
 * new NewsSignalsOptions().days(7)
 * new NewsSignalsOptions().from("2026-11-01").to("2026-11-22")
 * }</pre>
 *
 * <p>The API answers <code>400 invalid_parameter</code> for <code>days</code> together with
 * <code>from</code> or <code>to</code>, for <code>from</code> or <code>to</code> alone, and for a
 * window it cannot serve.
 */
public final class NewsSignalsOptions {
    private Integer days;
    private String from;
    private String to;

    /** Creates empty options: every parameter is optional. */
    public NewsSignalsOptions() {
    }

    /**
     * Closed days ending with yesterday (New York time), 1 to 90. Not combined with
     * <code>from</code> and <code>to</code>. Omit for the API's default of 30.
     *
     * @param days the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public NewsSignalsOptions days(Integer days) {
        this.days = days;
        return this;
    }

    /**
     * First day, <code>"YYYY-MM-DD"</code> (US Eastern): 2026-10-07 or later, and no later than
     * yesterday. Give it with <code>to</code>.
     *
     * @param from the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public NewsSignalsOptions from(String from) {
        this.from = from;
        return this;
    }

    /**
     * Last day, <code>"YYYY-MM-DD"</code>, on or after <code>from</code>. A day later than
     * yesterday is served as yesterday, and the window holds at most 366 days, both ends included.
     * Give it with <code>from</code>.
     *
     * @param to the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public NewsSignalsOptions to(String to) {
        this.to = to;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "days", this.days);
        QueryMaps.put(result, "from", this.from);
        QueryMaps.put(result, "to", this.to);
        return result;
    }
}
