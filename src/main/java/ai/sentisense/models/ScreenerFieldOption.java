package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One selectable value of an <code>ENUM</code> screener field.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ScreenerFieldOption extends ApiObject {
    @JsonProperty("value")
    private Double value;
    @JsonProperty("label")
    private String label;

    /**
     * The number a filter carries for this reading.
     */
    public Double getValue() {
        return value;
    }

    /**
     * Display copy.
     */
    public String getLabel() {
        return label;
    }
}
