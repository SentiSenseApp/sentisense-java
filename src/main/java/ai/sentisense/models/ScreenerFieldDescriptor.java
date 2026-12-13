package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One filterable field from <code>client.screener().fields()</code>.
 *
 * <p>Build a filter UI from this rather than hardcoding the field list, and new fields appear without
 * an SDK release.
 *
 * <p><code>type</code> is <code>"NUMBER"</code>, <code>"ENUM"</code> or <code>"STRING"</code>:
 *
 * <ul>
 * <li><code>NUMBER</code> takes a scalar <code>value</code> and the comparison ops in
 * <code>ops</code>.</li>
 * <li><code>ENUM</code> is an ordinal with a fixed set of readings; <code>options</code> carries
 * them and <code>ops</code> is <code>["EQ"]</code>.</li>
 * <li><code>STRING</code> (ETF universe only) takes <code>IN</code> / <code>NOT_IN</code> against
 * <code>values</code>, which is populated from the live universe rather than a static list, so
 * pickers stay current.</li>
 * </ul>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ScreenerFieldDescriptor extends ApiObject {
    @JsonProperty("name")
    private String name;
    @JsonProperty("label")
    private String label;
    @JsonProperty("group")
    private String group;
    @JsonProperty("type")
    private String type;
    @JsonProperty("unit")
    private String unit;
    @JsonProperty("ops")
    private List<String> ops;
    @JsonProperty("sortable")
    private Boolean sortable;
    @JsonProperty("step")
    private Double step;
    @JsonProperty("placeholder")
    private String placeholder;
    @JsonProperty("description")
    private String description;
    @JsonProperty("options")
    private List<ScreenerFieldOption> options;
    @JsonProperty("quickValues")
    private List<String> quickValues;
    @JsonProperty("values")
    private List<String> values;

    /**
     * The name a filter's <code>fieldName</code> carries, e.g. <code>"SENTI_SCORE_7D"</code>.
     */
    public String getName() {
        return name;
    }

    /**
     * The <code>label</code> field.
     */
    public String getLabel() {
        return label;
    }

    /**
     * UI grouping, e.g. <code>"Sentiment"</code>, <code>"Analyst"</code>, <code>"Technical"</code>.
     */
    public String getGroup() {
        return group;
    }

    /**
     * The <code>type</code> field.
     */
    public String getType() {
        return type;
    }

    /**
     * e.g. <code>"SCORE"</code>, <code>"PERCENT"</code>, <code>"USD"</code>. <code>null</code> on
     * unitless fields.
     */
    public String getUnit() {
        return unit;
    }

    /**
     * The <code>ops</code> field.
     */
    public List<String> getOps() {
        return ops;
    }

    /**
     * The <code>sortable</code> field.
     */
    public Boolean getSortable() {
        return sortable;
    }

    /**
     * Suggested input step for a numeric control.
     */
    public Double getStep() {
        return step;
    }

    /**
     * The <code>placeholder</code> field.
     */
    public String getPlaceholder() {
        return placeholder;
    }

    /**
     * The <code>description</code> field.
     */
    public String getDescription() {
        return description;
    }

    /**
     * <code>ENUM</code> fields only; <code>null</code> otherwise.
     */
    public List<ScreenerFieldOption> getOptions() {
        return options;
    }

    /**
     * Thresholds worth offering as one-tap presets. On the SentiSense Score fields these are the band
     * edges (5, 13, 23).
     */
    public List<String> getQuickValues() {
        return quickValues;
    }

    /**
     * <code>STRING</code> fields only, populated from the live universe; <code>null</code> otherwise.
     */
    public List<String> getValues() {
        return values;
    }
}
