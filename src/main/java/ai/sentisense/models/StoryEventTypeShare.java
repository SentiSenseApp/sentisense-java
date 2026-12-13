package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One event class a story's classified headlines report, in
 * <code>StoryDetail.getEventTypes()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StoryEventTypeShare extends ApiObject {
    @JsonProperty("type")
    private String type;
    @JsonProperty("share")
    private Double share;

    /**
     * <code>EARNINGS</code>, <code>GUIDANCE</code>, <code>MA</code>, <code>DEAL</code>,
     * <code>PRODUCT</code>, <code>LEGAL_REG</code>, <code>MGMT</code>, ...
     */
    public String getType() {
        return type;
    }

    /**
     * Fraction of the story's classified headlines in this class.
     */
    public Double getShare() {
        return share;
    }
}
