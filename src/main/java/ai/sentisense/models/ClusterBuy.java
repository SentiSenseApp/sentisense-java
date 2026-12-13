package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>ClusterBuy</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClusterBuy extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("insiderCount")
    private Integer insiderCount;
    @JsonProperty("tradeCount")
    private Integer tradeCount;
    @JsonProperty("totalShares")
    private Double totalShares;
    @JsonProperty("totalValue")
    private Double totalValue;
    @JsonProperty("firstBuyDate")
    private String firstBuyDate;
    @JsonProperty("lastBuyDate")
    private String lastBuyDate;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>companyName</code> field.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * The <code>insiderCount</code> field.
     */
    public Integer getInsiderCount() {
        return insiderCount;
    }

    /**
     * The <code>tradeCount</code> field.
     */
    public Integer getTradeCount() {
        return tradeCount;
    }

    /**
     * The <code>totalShares</code> field.
     */
    public Double getTotalShares() {
        return totalShares;
    }

    /**
     * The <code>totalValue</code> field.
     */
    public Double getTotalValue() {
        return totalValue;
    }

    /**
     * The <code>firstBuyDate</code> field.
     */
    public String getFirstBuyDate() {
        return firstBuyDate;
    }

    /**
     * The <code>lastBuyDate</code> field.
     */
    public String getLastBuyDate() {
        return lastBuyDate;
    }
}
