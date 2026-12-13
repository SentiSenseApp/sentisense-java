package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One anomaly flag evaluated alongside the rating.
 *
 * <p>Flags are informational and never move the composite. A flag the run could not evaluate is
 * absent from the list rather than reported inactive, so present-and-false and absent stay
 * distinguishable.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class RatingFlag extends ApiObject {
    @JsonProperty("key")
    private String key;
    @JsonProperty("label")
    private String label;
    @JsonProperty("active")
    private Boolean active;

    /**
     * Stable snake_case identifier, e.g. <code>"unusual_options_flow"</code>.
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
     * The <code>active</code> field.
     */
    public Boolean getActive() {
        return active;
    }
}
