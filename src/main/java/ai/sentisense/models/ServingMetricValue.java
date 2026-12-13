package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * The value envelope on a <code>ServingMetric</code>. For a count metric (e.g.
 * <code>mentions</code>) the scalar is <code>value</code> directly (a number); for a value metric
 * (e.g. <code>sentiment</code>, a polarity in [-1, 1]) it is nested one level deeper at
 * <code>value.value</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ServingMetricValue extends ApiObject {
    @JsonProperty("value")
    private JsonNode value;
    @JsonProperty("type")
    private String type;
    @JsonProperty("valueType")
    private String valueType;

    /**
     * The <code>value</code> field.
     */
    public JsonNode getValue() {
        return value;
    }

    /**
     * The <code>type</code> field.
     */
    public String getType() {
        return type;
    }

    /**
     * The <code>valueType</code> field.
     */
    public String getValueType() {
        return valueType;
    }
}
