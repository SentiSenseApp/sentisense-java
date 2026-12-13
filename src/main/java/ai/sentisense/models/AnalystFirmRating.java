package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A firm's most recent rating action. Published at firm level, with no individual attached.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystFirmRating extends ApiObject {
    @JsonProperty("rating")
    private String rating;
    @JsonProperty("priorRating")
    private String priorRating;
    @JsonProperty("actionType")
    private String actionType;
    @JsonProperty("date")
    private String date;

    /**
     * The <code>rating</code> field.
     */
    public String getRating() {
        return rating;
    }

    /**
     * The <code>priorRating</code> field.
     */
    public String getPriorRating() {
        return priorRating;
    }

    /**
     * UPGRADE, DOWNGRADE, INITIATE, REITERATE, OTHER
     */
    public String getActionType() {
        return actionType;
    }

    /**
     * ISO date of the action, <code>"YYYY-MM-DD"</code>.
     */
    public String getDate() {
        return date;
    }
}
