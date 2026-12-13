package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>WeightedNetFlow</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class WeightedNetFlow extends ApiObject {
    @JsonProperty("netDollars")
    private Double netDollars;
    @JsonProperty("buyDollars")
    private Double buyDollars;
    @JsonProperty("sellDollars")
    private Double sellDollars;
    @JsonProperty("buyTradeCount")
    private Integer buyTradeCount;
    @JsonProperty("sellTradeCount")
    private Integer sellTradeCount;
    @JsonProperty("distinctInsiderCount")
    private Integer distinctInsiderCount;

    /**
     * Weighted net dollar flow (buys - sells). Negative = net selling.
     */
    public Double getNetDollars() {
        return netDollars;
    }

    /**
     * The <code>buyDollars</code> field.
     */
    public Double getBuyDollars() {
        return buyDollars;
    }

    /**
     * The <code>sellDollars</code> field.
     */
    public Double getSellDollars() {
        return sellDollars;
    }

    /**
     * Unweighted; for context.
     */
    public Integer getBuyTradeCount() {
        return buyTradeCount;
    }

    /**
     * Unweighted; for context.
     */
    public Integer getSellTradeCount() {
        return sellTradeCount;
    }

    /**
     * The <code>distinctInsiderCount</code> field.
     */
    public Integer getDistinctInsiderCount() {
        return distinctInsiderCount;
    }
}
