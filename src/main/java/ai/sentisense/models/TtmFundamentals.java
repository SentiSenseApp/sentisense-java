package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Trailing-twelve-month snapshot from <code>stocks().getCurrentFundamentals()</code>: TTM ratios,
 * a different shape from the per-period statement data in <code>Fundamentals</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TtmFundamentals extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("currentPrice")
    private Double currentPrice;
    @JsonProperty("peTTM")
    private Double peTTM;
    @JsonProperty("psTTM")
    private Double psTTM;
    @JsonProperty("epsTTM")
    private Double epsTTM;
    @JsonProperty("revenueTTM")
    private Double revenueTTM;
    @JsonProperty("quartersIncluded")
    private Integer quartersIncluded;
    @JsonProperty("available")
    private Boolean available;
    @JsonProperty("reason")
    private String reason;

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
     * The <code>peTTM</code> field.
     */
    public Double getPeTTM() {
        return peTTM;
    }

    /**
     * The <code>psTTM</code> field.
     */
    public Double getPsTTM() {
        return psTTM;
    }

    /**
     * The <code>epsTTM</code> field.
     */
    public Double getEpsTTM() {
        return epsTTM;
    }

    /**
     * The <code>revenueTTM</code> field.
     */
    public Double getRevenueTTM() {
        return revenueTTM;
    }

    /**
     * The <code>quartersIncluded</code> field.
     */
    public Integer getQuartersIncluded() {
        return quartersIncluded;
    }

    /**
     * False when there is not enough filed history to compute the TTM figures.
     */
    public Boolean getAvailable() {
        return available;
    }

    /**
     * Populated when <code>available</code> is false, explaining why.
     */
    public String getReason() {
        return reason;
    }
}
