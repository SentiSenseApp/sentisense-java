package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>EtfAggregateCoverage</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EtfAggregateCoverage extends ApiObject {
    @JsonProperty("holdingsCount")
    private Integer holdingsCount;
    @JsonProperty("holdingsCovered")
    private Integer holdingsCovered;
    @JsonProperty("weightCovered")
    private Double weightCovered;
    @JsonProperty("partial")
    private Boolean partial;
    @JsonProperty("totalKnownHoldings")
    private Integer totalKnownHoldings;

    /**
     * The <code>holdingsCount</code> field.
     */
    public Integer getHoldingsCount() {
        return holdingsCount;
    }

    /**
     * The <code>holdingsCovered</code> field.
     */
    public Integer getHoldingsCovered() {
        return holdingsCovered;
    }

    /**
     * Sum of weights (0-100) for the covered holdings.
     */
    public Double getWeightCovered() {
        return weightCovered;
    }

    /**
     * The <code>partial</code> field.
     */
    public Boolean getPartial() {
        return partial;
    }

    /**
     * The <code>totalKnownHoldings</code> field.
     */
    public Integer getTotalKnownHoldings() {
        return totalKnownHoldings;
    }
}
