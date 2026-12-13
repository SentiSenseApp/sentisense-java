package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * A labeled quantitative reading attached to a row, geo region, or time-series point.
 * <code>value</code> is <code>unknown</code> because it can be a number or a status string
 * ("Severe", "Resolved") without forcing a separate type.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackerMetricValue extends ApiObject {
    @JsonProperty("label")
    private String label;
    @JsonProperty("value")
    private JsonNode value;
    @JsonProperty("unit")
    private String unit;
    @JsonProperty("trend")
    private String trend;
    @JsonProperty("sourceUrl")
    private String sourceUrl;
    @JsonProperty("sourceQuote")
    private String sourceQuote;
    @JsonProperty("periodLabel")
    private String periodLabel;

    /**
     * The <code>label</code> field.
     */
    public String getLabel() {
        return label;
    }

    /**
     * The <code>value</code> field.
     */
    public JsonNode getValue() {
        return value;
    }

    /**
     * The <code>unit</code> field.
     */
    public String getUnit() {
        return unit;
    }

    /**
     * The <code>trend</code> field.
     */
    public String getTrend() {
        return trend;
    }

    /**
     * Primary-source URL for this cell's value, when the tracker is citation-backed.
     */
    public String getSourceUrl() {
        return sourceUrl;
    }

    /**
     * Short quote from the primary source supporting this cell's value.
     */
    public String getSourceQuote() {
        return sourceQuote;
    }

    /**
     * The period this cell refers to (e.g. "2025", "2026-YTD"), when it varies per row.
     */
    public String getPeriodLabel() {
        return periodLabel;
    }
}
