package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Options for <code>entityMetrics().getMeanBy()</code>.
 */
public final class MetricMeanByOptions {
    private Long startTime;
    private Long endTime;
    private String weighting;

    /** Creates empty options: every parameter is optional. */
    public MetricMeanByOptions() {
    }

    /**
     * Start of the window (epoch milliseconds). Omit both for the API's default, the last 7 days.
     *
     * @param startTime the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public MetricMeanByOptions startTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }

    /**
     * End of the window (epoch milliseconds). Defaults to now.
     *
     * @param endTime the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public MetricMeanByOptions endTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }

    /**
     * <code>"mentions"</code> weights each day's reading by that day's mention count, so each
     * mention counts once instead of each day. Sentiment only; values with fewer than 10 mentions
     * in the window are left out. Omit it for the plain mean, where each day counts once.
     *
     * @param weighting the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public MetricMeanByOptions weighting(String weighting) {
        this.weighting = weighting;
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
        QueryMaps.put(result, "weighting", this.weighting);
        return result;
    }
}
