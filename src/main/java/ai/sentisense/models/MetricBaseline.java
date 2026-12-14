package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One baseline series: the entity against its own past, or against comparable entities.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class MetricBaseline extends ApiObject {
    @JsonProperty("metricType")
    private String metricType;
    @JsonProperty("baselineType")
    private String baselineType;
    @JsonProperty("peerGroup")
    private String peerGroup;
    @JsonProperty("weeklyData")
    private List<MetricBaselineWeek> weeklyData;
    @JsonProperty("lastUpdated")
    private Long lastUpdated;
    @JsonProperty("ttlDays")
    private Integer ttlDays;

    /**
     * The metric the baseline was computed for.
     */
    public String getMetricType() {
        return metricType;
    }

    /**
     * <code>"HISTORICAL_WEEKLY"</code> (the entity's own past) or <code>"PEER_WEEKLY"</code> (its
     * peers).
     */
    public String getBaselineType() {
        return baselineType;
    }

    /**
     * Peer group behind a <code>"PEER_WEEKLY"</code> baseline; <code>null</code> on
     * <code>"HISTORICAL_WEEKLY"</code>.
     */
    public String getPeerGroup() {
        return peerGroup;
    }

    /**
     * Weekly points, oldest first.
     */
    public List<MetricBaselineWeek> getWeeklyData() {
        return weeklyData;
    }

    /**
     * When the baseline was last recomputed (epoch milliseconds).
     */
    public Long getLastUpdated() {
        return lastUpdated;
    }

    /**
     * How many days the stored baseline is kept before it expires.
     */
    public Integer getTtlDays() {
        return ttlDays;
    }
}
