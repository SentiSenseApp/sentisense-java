package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One period value in a KPI time series.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KpiDataPoint extends ApiObject {
    @JsonProperty("period")
    private String period;
    @JsonProperty("date")
    private String date;
    @JsonProperty("value")
    private Double value;
    @JsonProperty("isEstimate")
    private Boolean isEstimate;

    /**
     * e.g. "Q2 FY2026"
     */
    public String getPeriod() {
        return period;
    }

    /**
     * ISO date, e.g. "2025-12-27"
     */
    public String getDate() {
        return date;
    }

    /**
     * The <code>value</code> field.
     */
    public Double getValue() {
        return value;
    }

    /**
     * Preliminary flag; often null.
     */
    public Boolean getIsEstimate() {
        return isEstimate;
    }
}
