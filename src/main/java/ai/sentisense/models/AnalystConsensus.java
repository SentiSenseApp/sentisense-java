package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>AnalystConsensus</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystConsensus extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("currentPrice")
    private Double currentPrice;
    @JsonProperty("targetLow")
    private Double targetLow;
    @JsonProperty("targetMean")
    private Double targetMean;
    @JsonProperty("targetHigh")
    private Double targetHigh;
    @JsonProperty("targetMedian")
    private Double targetMedian;
    @JsonProperty("numberOfAnalysts")
    private Integer numberOfAnalysts;
    @JsonProperty("upsidePercent")
    private Double upsidePercent;
    @JsonProperty("consensusLabel")
    private String consensusLabel;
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
    @JsonProperty("updatedAt")
    private String updatedAt;
    @JsonProperty("updatedAtEpoch")
    private Long updatedAtEpoch;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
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
     * The <code>targetHigh</code> field.
     */
    public Double getTargetHigh() {
        return targetHigh;
    }

    /**
     * The <code>targetMedian</code> field.
     */
    public Double getTargetMedian() {
        return targetMedian;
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
     * The <code>consensusLabel</code> field.
     */
    public String getConsensusLabel() {
        return consensusLabel;
    }

    /**
     * The <code>recommendationMean</code> field.
     */
    public Double getRecommendationMean() {
        return recommendationMean;
    }

    /**
     * PRO-only; zero in the free preview.
     */
    public Integer getStrongBuy() {
        return strongBuy;
    }

    /**
     * PRO-only; zero in the free preview.
     */
    public Integer getBuy() {
        return buy;
    }

    /**
     * PRO-only; zero in the free preview.
     */
    public Integer getHold() {
        return hold;
    }

    /**
     * PRO-only; zero in the free preview.
     */
    public Integer getSell() {
        return sell;
    }

    /**
     * PRO-only; zero in the free preview.
     */
    public Integer getStrongSell() {
        return strongSell;
    }

    /**
     * The <code>updatedAt</code> field.
     */
    public String getUpdatedAt() {
        return updatedAt;
    }

    /**
     * As-of instant of the row in epoch seconds. Returned on every tier, free preview included.
     */
    public Long getUpdatedAtEpoch() {
        return updatedAtEpoch;
    }
}
