package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Options for <code>MarketMoodResource.get()</code>.
 */
public final class MarketMoodOptions {
    private Integer days;

    /** Creates empty options: every parameter is optional. */
    public MarketMoodOptions() {
    }

    /**
     * Days of history to return. Omit to get the API's default of 180.
     *
     * @param days the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public MarketMoodOptions days(Integer days) {
        this.days = days;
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
        return result;
    }
}
