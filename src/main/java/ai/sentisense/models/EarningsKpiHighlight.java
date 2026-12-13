package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One KPI card on a reported quarter.
 *
 * <p><code>value</code> and <code>yoy</code> are display strings, already formatted
 * (<code>"$109.4B"</code>, <code>"+16% YoY"</code>), not numbers to compute with. <code>yoy</code>
 * is absent when the quarter carries no year-over-year comparison for that line, which is common
 * on call highlights.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarningsKpiHighlight extends ApiObject {
    @JsonProperty("label")
    private String label;
    @JsonProperty("value")
    private String value;
    @JsonProperty("yoy")
    private String yoy;

    /**
     * The <code>label</code> field.
     */
    public String getLabel() {
        return label;
    }

    /**
     * The <code>value</code> field.
     */
    public String getValue() {
        return value;
    }

    /**
     * The <code>yoy</code> field.
     */
    public String getYoy() {
        return yoy;
    }
}
