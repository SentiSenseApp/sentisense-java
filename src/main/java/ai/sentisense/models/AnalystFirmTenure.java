package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One firm an analyst has published under.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystFirmTenure extends ApiObject {
    @JsonProperty("firm")
    private String firm;
    @JsonProperty("firstSeen")
    private String firstSeen;
    @JsonProperty("lastSeen")
    private String lastSeen;
    @JsonProperty("mostRecent")
    private Boolean mostRecent;

    /**
     * The <code>firm</code> field.
     */
    public String getFirm() {
        return firm;
    }

    /**
     * ISO date of the earliest note we hold from this analyst at this firm.
     */
    public String getFirstSeen() {
        return firstSeen;
    }

    /**
     * ISO date of the most recent one.
     */
    public String getLastSeen() {
        return lastSeen;
    }

    /**
     * The <code>mostRecent</code> field.
     */
    public Boolean getMostRecent() {
        return mostRecent;
    }
}
