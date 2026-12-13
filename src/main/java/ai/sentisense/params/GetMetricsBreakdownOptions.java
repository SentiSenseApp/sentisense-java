package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetMetricsBreakdownOptions {
    private Long startTime;
    private Long endTime;

    /** Creates empty options: every parameter is optional. */
    public GetMetricsBreakdownOptions() {
    }

    /**
     * Sets the <code>startTime</code> query parameter.
     *
     * @param startTime the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetMetricsBreakdownOptions startTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }

    /**
     * Sets the <code>endTime</code> query parameter.
     *
     * @param endTime the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetMetricsBreakdownOptions endTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "startTime", this.startTime);
        QueryMaps.put(result, "endTime", this.endTime);
        return result;
    }
}
