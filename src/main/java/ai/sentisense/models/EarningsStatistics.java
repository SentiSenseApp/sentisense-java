package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Market-wide earnings outcomes and their realized price reactions.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarningsStatistics extends ApiObject {
    @JsonProperty("calculationVersion")
    private String calculationVersion;
    @JsonProperty("asOf")
    private Long asOf;
    @JsonProperty("window")
    private EarningsStatisticsWindow window;
    @JsonProperty("eventsInWindow")
    private Integer eventsInWindow;
    @JsonProperty("classifiedEvents")
    private Integer classifiedEvents;
    @JsonProperty("unclassifiedEvents")
    private Integer unclassifiedEvents;
    @JsonProperty("distinctTickers")
    private Integer distinctTickers;
    @JsonProperty("completedReactions")
    private Integer completedReactions;
    @JsonProperty("pendingReactions")
    private Integer pendingReactions;
    @JsonProperty("coverageRatio")
    private Double coverageRatio;
    @JsonProperty("sufficientData")
    private Boolean sufficientData;
    @JsonProperty("insufficientDataReason")
    private String insufficientDataReason;
    @JsonProperty("beat")
    private EarningsOutcomeStatistics beat;
    @JsonProperty("miss")
    private EarningsOutcomeStatistics miss;
    @JsonProperty("inline")
    private EarningsOutcomeStatistics inline;
    @JsonProperty("averageMovePct")
    private Double averageMovePct;
    @JsonProperty("baseline")
    private EarningsStatisticsBaseline baseline;
    @JsonProperty("deviation")
    private EarningsStatisticsDeviation deviation;
    @JsonProperty("thresholds")
    private EarningsStatisticsThresholds thresholds;

    /**
     * The <code>calculationVersion</code> field.
     */
    public String getCalculationVersion() {
        return calculationVersion;
    }

    /**
     * When the figures were computed, epoch seconds.
     */
    public Long getAsOf() {
        return asOf;
    }

    /**
     * The <code>window</code> field.
     */
    public EarningsStatisticsWindow getWindow() {
        return window;
    }

    /**
     * The <code>eventsInWindow</code> field.
     */
    public Integer getEventsInWindow() {
        return eventsInWindow;
    }

    /**
     * The <code>classifiedEvents</code> field.
     */
    public Integer getClassifiedEvents() {
        return classifiedEvents;
    }

    /**
     * The <code>unclassifiedEvents</code> field.
     */
    public Integer getUnclassifiedEvents() {
        return unclassifiedEvents;
    }

    /**
     * The <code>distinctTickers</code> field.
     */
    public Integer getDistinctTickers() {
        return distinctTickers;
    }

    /**
     * The <code>completedReactions</code> field.
     */
    public Integer getCompletedReactions() {
        return completedReactions;
    }

    /**
     * The <code>pendingReactions</code> field.
     */
    public Integer getPendingReactions() {
        return pendingReactions;
    }

    /**
     * Completed reactions divided by classified events.
     */
    public Double getCoverageRatio() {
        return coverageRatio;
    }

    /**
     * The <code>sufficientData</code> field.
     */
    public Boolean getSufficientData() {
        return sufficientData;
    }

    /**
     * Absent when <code>sufficientData</code> is true.
     */
    public String getInsufficientDataReason() {
        return insufficientDataReason;
    }

    /**
     * The <code>beat</code> field.
     */
    public EarningsOutcomeStatistics getBeat() {
        return beat;
    }

    /**
     * The <code>miss</code> field.
     */
    public EarningsOutcomeStatistics getMiss() {
        return miss;
    }

    /**
     * The <code>inline</code> field.
     */
    public EarningsOutcomeStatistics getInline() {
        return inline;
    }

    /**
     * Mean signed session move as a percent, or <code>null</code> when no move is available.
     */
    public Double getAverageMovePct() {
        return averageMovePct;
    }

    /**
     * Absent on <code>trailing_52w</code> and <code>all_time</code>.
     */
    public EarningsStatisticsBaseline getBaseline() {
        return baseline;
    }

    /**
     * Absent when there is no baseline.
     */
    public EarningsStatisticsDeviation getDeviation() {
        return deviation;
    }

    /**
     * The <code>thresholds</code> field.
     */
    public EarningsStatisticsThresholds getThresholds() {
        return thresholds;
    }
}
