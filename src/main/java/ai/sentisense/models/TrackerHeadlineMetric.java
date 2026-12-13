package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Top-of-page stat tile. A tracker may have 0–N headline metrics.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackerHeadlineMetric extends ApiObject {
    @JsonProperty("label")
    private String label;
    @JsonProperty("value")
    private JsonNode value;
    @JsonProperty("unit")
    private String unit;
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("methodologyNote")
    private String methodologyNote;
    @JsonProperty("trend")
    private String trend;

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
     * The <code>asOf</code> field.
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * The <code>methodologyNote</code> field.
     */
    public String getMethodologyNote() {
        return methodologyNote;
    }

    /**
     * The <code>trend</code> field.
     */
    public String getTrend() {
        return trend;
    }
}
