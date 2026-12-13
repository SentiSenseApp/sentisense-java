package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetEarningsStatisticsOptions {
    private String window;

    /** Creates empty options: every parameter is optional. */
    public GetEarningsStatisticsOptions() {
    }

    /**
     * Statistics window. Omitted, the API uses <code>last_completed_week</code>.
     *
     * @param window the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetEarningsStatisticsOptions window(String window) {
        this.window = window;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "window", this.window);
        return result;
    }
}
