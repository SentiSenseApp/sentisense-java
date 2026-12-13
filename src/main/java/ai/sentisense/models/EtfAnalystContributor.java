package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>EtfAnalystContributor</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EtfAnalystContributor extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("weightPct")
    private Double weightPct;
    @JsonProperty("upsidePercent")
    private Double upsidePercent;
    @JsonProperty("consensusLabel")
    private String consensusLabel;
    @JsonProperty("contributionPp")
    private Double contributionPp;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>weightPct</code> field.
     */
    public Double getWeightPct() {
        return weightPct;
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
     * Signed contribution to the fund's weighted upside in percentage points.
     */
    public Double getContributionPp() {
        return contributionPp;
    }
}
