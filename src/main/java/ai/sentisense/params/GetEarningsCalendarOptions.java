package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetEarningsCalendarOptions {
    private String ticker;
    private String week;
    private String from;
    private String to;
    private Boolean confirmed;
    private String time;

    /** Creates empty options: every parameter is optional. */
    public GetEarningsCalendarOptions() {
    }

    /**
     * Filter to a single ticker.
     *
     * @param ticker the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetEarningsCalendarOptions ticker(String ticker) {
        this.ticker = ticker;
        return this;
    }

    /**
     * Shorthand window, by the US Eastern date: "this" (the current Monday-to-Sunday week), "next"
     * (the seven days after it) or "last" (the seven days before it).
     *
     * @param week the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetEarningsCalendarOptions week(String week) {
        this.week = week;
        return this;
    }

    /**
     * Inclusive lower date bound, ISO "YYYY-MM-DD". Overrides <code>week</code>.
     *
     * @param from the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetEarningsCalendarOptions from(String from) {
        this.from = from;
        return this;
    }

    /**
     * Inclusive upper date bound, ISO "YYYY-MM-DD".
     *
     * @param to the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetEarningsCalendarOptions to(String to) {
        this.to = to;
        return this;
    }

    /**
     * Two-sided. <code>true</code> returns only company-confirmed dates, <code>false</code> returns
     * only the still-estimated ones. Omit it to get both.
     *
     * @param confirmed the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetEarningsCalendarOptions confirmed(Boolean confirmed) {
        this.confirmed = confirmed;
        return this;
    }

    /**
     * Session filter.
     *
     * @param time the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetEarningsCalendarOptions time(String time) {
        this.time = time;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "ticker", this.ticker);
        QueryMaps.put(result, "week", this.week);
        QueryMaps.put(result, "from", this.from);
        QueryMaps.put(result, "to", this.to);
        QueryMaps.put(result, "confirmed", this.confirmed);
        QueryMaps.put(result, "time", this.time);
        return result;
    }
}
