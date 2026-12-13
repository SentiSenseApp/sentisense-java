package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>StockSocialDominance</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StockSocialDominance extends ApiObject {
    @JsonProperty("value")
    private Double value;
    @JsonProperty("rank")
    private Integer rank;
    @JsonProperty("percentile")
    private Double percentile;

    /**
     * The <code>value</code> field.
     */
    public Double getValue() {
        return value;
    }

    /**
     * The <code>rank</code> field.
     */
    public Integer getRank() {
        return rank;
    }

    /**
     * The <code>percentile</code> field.
     */
    public Double getPercentile() {
        return percentile;
    }
}
