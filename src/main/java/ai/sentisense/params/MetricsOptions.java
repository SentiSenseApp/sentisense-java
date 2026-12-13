package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Options for {@code entityMetrics().getMetrics(...)}.
 */
public final class MetricsOptions {
    private String metricType;
    private Long startTime;
    private Long endTime;
    private Integer maxDataPoints;

    /** Creates empty options: every parameter is optional. */
    public MetricsOptions() {
    }

    /**
     * Metric to retrieve. Defaults to {@code "sentiment"}. It is sent in the path, not the query.
     *
     * @param metricType the metric, or {@code null} for the default
     * @return these options, for chaining
     */
    public MetricsOptions metricType(String metricType) {
        this.metricType = metricType;
        return this;
    }

    /**
     * Start of the time range (epoch milliseconds).
     *
     * @param startTime the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public MetricsOptions startTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }

    /**
     * End of the time range (epoch milliseconds).
     *
     * @param endTime the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public MetricsOptions endTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }

    /**
     * Maximum number of data points to return.
     *
     * @param maxDataPoints the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public MetricsOptions maxDataPoints(Integer maxDataPoints) {
        this.maxDataPoints = maxDataPoints;
        return this;
    }

    /**
     * The metric this request asks for.
     *
     * @return the metric type, {@code "sentiment"} when none was set
     */
    public String getMetricType() {
        return metricType == null ? "sentiment" : metricType;
    }

    /**
     * The query parameters these options send. The metric type rides in the path instead.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> query = new LinkedHashMap<>();
        QueryMaps.put(query, "startTime", startTime);
        QueryMaps.put(query, "endTime", endTime);
        QueryMaps.put(query, "maxDataPoints", maxDataPoints);
        return query;
    }
}
