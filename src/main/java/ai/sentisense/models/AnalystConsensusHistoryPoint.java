package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One daily observation of the analyst consensus, as observed on <code>snapshotDate</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystConsensusHistoryPoint extends ApiObject {
    @JsonProperty("snapshotDate")
    private String snapshotDate;
    @JsonProperty("observedAt")
    private String observedAt;
    @JsonProperty("observedAtEpoch")
    private Long observedAtEpoch;
    @JsonProperty("source")
    private String source;
    @JsonProperty("countsObserved")
    private Boolean countsObserved;
    @JsonProperty("currentPrice")
    private Double currentPrice;
    @JsonProperty("targetLow")
    private Double targetLow;
    @JsonProperty("targetMean")
    private Double targetMean;
    @JsonProperty("targetMedian")
    private Double targetMedian;
    @JsonProperty("targetHigh")
    private Double targetHigh;
    @JsonProperty("numberOfAnalysts")
    private Integer numberOfAnalysts;
    @JsonProperty("upsidePercent")
    private Double upsidePercent;
    @JsonProperty("recommendationMean")
    private Double recommendationMean;
    @JsonProperty("strongBuy")
    private Integer strongBuy;
    @JsonProperty("buy")
    private Integer buy;
    @JsonProperty("hold")
    private Integer hold;
    @JsonProperty("sell")
    private Integer sell;
    @JsonProperty("strongSell")
    private Integer strongSell;
    @JsonProperty("consensusLabel")
    private String consensusLabel;

    /**
     * Market-calendar date of the observation, <code>"YYYY-MM-DD"</code>.
     */
    public String getSnapshotDate() {
        return snapshotDate;
    }

    /**
     * UTC observation instant, formatted as ISO-8601 with whole seconds.
     */
    public String getObservedAt() {
        return observedAt;
    }

    /**
     * UTC observation instant in epoch seconds.
     */
    public Long getObservedAtEpoch() {
        return observedAtEpoch;
    }

    /**
     * Always an empty string.
     * @deprecated Always an empty string; do not read it. Kept so existing code keeps working, and
     * will be removed in a future release.
     */
    @Deprecated
    public String getSource() {
        return source;
    }

    /**
     * <code>false</code> when the vendor panel did not come back that day and the distribution counts
     * are carried forward.
     */
    public Boolean getCountsObserved() {
        return countsObserved;
    }

    /**
     * The <code>currentPrice</code> field.
     */
    public Double getCurrentPrice() {
        return currentPrice;
    }

    /**
     * The <code>targetLow</code> field.
     */
    public Double getTargetLow() {
        return targetLow;
    }

    /**
     * The <code>targetMean</code> field.
     */
    public Double getTargetMean() {
        return targetMean;
    }

    /**
     * <code>null</code> in a free preview.
     */
    public Double getTargetMedian() {
        return targetMedian;
    }

    /**
     * The <code>targetHigh</code> field.
     */
    public Double getTargetHigh() {
        return targetHigh;
    }

    /**
     * The <code>numberOfAnalysts</code> field.
     */
    public Integer getNumberOfAnalysts() {
        return numberOfAnalysts;
    }

    /**
     * The <code>upsidePercent</code> field.
     */
    public Double getUpsidePercent() {
        return upsidePercent;
    }

    /**
     * <code>null</code> in a free preview.
     */
    public Double getRecommendationMean() {
        return recommendationMean;
    }

    /**
     * <code>null</code> in a free preview.
     */
    public Integer getStrongBuy() {
        return strongBuy;
    }

    /**
     * <code>null</code> in a free preview.
     */
    public Integer getBuy() {
        return buy;
    }

    /**
     * <code>null</code> in a free preview.
     */
    public Integer getHold() {
        return hold;
    }

    /**
     * <code>null</code> in a free preview.
     */
    public Integer getSell() {
        return sell;
    }

    /**
     * <code>null</code> in a free preview.
     */
    public Integer getStrongSell() {
        return strongSell;
    }

    /**
     * The <code>consensusLabel</code> field.
     */
    public String getConsensusLabel() {
        return consensusLabel;
    }
}
