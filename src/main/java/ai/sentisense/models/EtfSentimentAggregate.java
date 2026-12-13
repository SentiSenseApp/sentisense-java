package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>EtfSentimentAggregate</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EtfSentimentAggregate extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("asOfDate")
    private String asOfDate;
    @JsonProperty("computedAt")
    private Long computedAt;
    @JsonProperty("coverage")
    private EtfAggregateCoverage coverage;
    @JsonProperty("constituentsWeighted")
    private EtfSentimentReading constituentsWeighted;
    @JsonProperty("direct")
    private EtfSentimentReading direct;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * ISO date "YYYY-MM-DD". Composition snapshot date.
     */
    public String getAsOfDate() {
        return asOfDate;
    }

    /**
     * Epoch seconds when this aggregate was assembled.
     */
    public Long getComputedAt() {
        return computedAt;
    }

    /**
     * The <code>coverage</code> field.
     */
    public EtfAggregateCoverage getCoverage() {
        return coverage;
    }

    /**
     * Holdings-weighted SentiSense across the fund's constituents.
     */
    public EtfSentimentReading getConstituentsWeighted() {
        return constituentsWeighted;
    }

    /**
     * Direct reading from mentions of the fund's own ticker. Null for low-mention funds.
     */
    public EtfSentimentReading getDirect() {
        return direct;
    }
}
