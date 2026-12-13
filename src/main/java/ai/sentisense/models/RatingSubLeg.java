package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One constituent leg behind a dimension's percentile.
 *
 * <p>Only the smart-money dimension carries legs today; every other dimension omits the field
 * entirely, so an absent <code>subLegs</code> means "this dimension has no legs", never "the legs
 * were all zero".
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class RatingSubLeg extends ApiObject {
    @JsonProperty("key")
    private String key;
    @JsonProperty("label")
    private String label;
    @JsonProperty("raw")
    private Double raw;
    @JsonProperty("unit")
    private String unit;

    /**
     * Stable snake_case identifier, e.g. <code>"inst_13f"</code>.
     */
    public String getKey() {
        return key;
    }

    /**
     * The <code>label</code> field.
     */
    public String getLabel() {
        return label;
    }

    /**
     * The leg's natural-scale reading. <code>null</code> when the leg had no data.
     */
    public Double getRaw() {
        return raw;
    }

    /**
     * <code>"%"</code> for a percentage, <code>"ratio"</code> for a scale-free balance.
     */
    public String getUnit() {
        return unit;
    }
}
