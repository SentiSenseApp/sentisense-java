package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>EtfInsiderContributor</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EtfInsiderContributor extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("weightPct")
    private Double weightPct;
    @JsonProperty("netDollars")
    private Double netDollars;
    @JsonProperty("weightedNetDollars")
    private Double weightedNetDollars;
    @JsonProperty("tradeCount")
    private Integer tradeCount;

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
     * Per-stock net flow over the window (signed).
     */
    public Double getNetDollars() {
        return netDollars;
    }

    /**
     * Signed contribution to the weighted headline.
     */
    public Double getWeightedNetDollars() {
        return weightedNetDollars;
    }

    /**
     * The <code>tradeCount</code> field.
     */
    public Integer getTradeCount() {
        return tradeCount;
    }
}
