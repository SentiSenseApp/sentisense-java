package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One filing's holding of one ticker, from an institution's history.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionPositionPoint extends ApiObject {
    @JsonProperty("reportDate")
    private String reportDate;
    @JsonProperty("shares")
    private Double shares;
    @JsonProperty("valueUsd")
    private Double valueUsd;

    /**
     * Quarter end, ISO date (<code>YYYY-MM-DD</code>).
     */
    public String getReportDate() {
        return reportDate;
    }

    /**
     * The <code>shares</code> field.
     */
    public Double getShares() {
        return shares;
    }

    /**
     * Position value in US dollars.
     */
    public Double getValueUsd() {
        return valueUsd;
    }
}
