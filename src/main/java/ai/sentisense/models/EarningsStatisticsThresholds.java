package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Publication and materiality thresholds used for the statistics.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarningsStatisticsThresholds extends ApiObject {
    @JsonProperty("minClassifiedEvents")
    private Integer minClassifiedEvents;
    @JsonProperty("minCoverageRatio")
    private Double minCoverageRatio;
    @JsonProperty("baselineWeeks")
    private Integer baselineWeeks;
    @JsonProperty("beatRateDeviation")
    private Double beatRateDeviation;
    @JsonProperty("reactionDivergence")
    private Double reactionDivergence;

    /**
     * The <code>minClassifiedEvents</code> field.
     */
    public Integer getMinClassifiedEvents() {
        return minClassifiedEvents;
    }

    /**
     * The <code>minCoverageRatio</code> field.
     */
    public Double getMinCoverageRatio() {
        return minCoverageRatio;
    }

    /**
     * The <code>baselineWeeks</code> field.
     */
    public Integer getBaselineWeeks() {
        return baselineWeeks;
    }

    /**
     * The <code>beatRateDeviation</code> field.
     */
    public Double getBeatRateDeviation() {
        return beatRateDeviation;
    }

    /**
     * The <code>reactionDivergence</code> field.
     */
    public Double getReactionDivergence() {
        return reactionDivergence;
    }
}
