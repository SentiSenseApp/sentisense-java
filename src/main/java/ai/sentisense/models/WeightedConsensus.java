package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/**
 * Response model <code>WeightedConsensus</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class WeightedConsensus extends ApiObject {
    @JsonProperty("upsidePercent")
    private Double upsidePercent;
    @JsonProperty("consensusLabel")
    private String consensusLabel;
    @JsonProperty("distribution")
    private Map<String, Double> distribution;
    @JsonProperty("totalAnalysts")
    private Integer totalAnalysts;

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
     * Fractions of covered AUM in each bucket. Sums to ~1.0.
     */
    public Map<String, Double> getDistribution() {
        return distribution;
    }

    /**
     * The <code>totalAnalysts</code> field.
     */
    public Integer getTotalAnalysts() {
        return totalAnalysts;
    }
}
