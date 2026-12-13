package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>InsiderActivitySummary</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InsiderActivitySummary extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("tradeCount")
    private Integer tradeCount;
    @JsonProperty("insiderCount")
    private Integer insiderCount;
    @JsonProperty("totalShares")
    private Double totalShares;
    @JsonProperty("totalValue")
    private Double totalValue;
    @JsonProperty("latestDate")
    private String latestDate;
    @JsonProperty("latestInsider")
    private String latestInsider;
    @JsonProperty("latestTitle")
    private String latestTitle;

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
     * The <code>tradeCount</code> field.
     */
    public Integer getTradeCount() {
        return tradeCount;
    }

    /**
     * The <code>insiderCount</code> field.
     */
    public Integer getInsiderCount() {
        return insiderCount;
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
     * The <code>latestDate</code> field.
     */
    public String getLatestDate() {
        return latestDate;
    }

    /**
     * The <code>latestInsider</code> field.
     */
    public String getLatestInsider() {
        return latestInsider;
    }

    /**
     * The <code>latestTitle</code> field.
     */
    public String getLatestTitle() {
        return latestTitle;
    }
}
