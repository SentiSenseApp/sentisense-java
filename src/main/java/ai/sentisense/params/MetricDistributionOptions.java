package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Options for <code>EntityMetrics.getDistribution()</code>.
 */
public final class MetricDistributionOptions {
    private String dimension;
    private Long startTime;
    private Long endTime;

    /** Creates empty options: every parameter is optional. */
    public MetricDistributionOptions() {
    }

    /**
     * Dimension to break the metric down by. Defaults to <code>"source"</code>.
     *
     * @param dimension the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public MetricDistributionOptions dimension(String dimension) {
        this.dimension = dimension;
        return this;
    }

    /**
     * Start of the window (epoch milliseconds). Omit both for the API's default, the last 7 days.
     *
     * @param startTime the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public MetricDistributionOptions startTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }

    /**
     * End of the window (epoch milliseconds). Defaults to now.
     *
     * @param endTime the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public MetricDistributionOptions endTime(Long endTime) {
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
        QueryMaps.put(result, "dimension", this.dimension);
        QueryMaps.put(result, "startTime", this.startTime);
        QueryMaps.put(result, "endTime", this.endTime);
        return result;
    }
}
