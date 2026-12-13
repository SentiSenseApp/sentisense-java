package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One calendar on <code>calendar().list()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CalendarListing extends ApiObject {
    @JsonProperty("type")
    private String type;
    @JsonProperty("path")
    private String path;
    @JsonProperty("description")
    private String description;

    /**
     * The calendar's type, e.g. <code>"earnings"</code>.
     */
    public String getType() {
        return type;
    }

    /**
     * Its API path, e.g. <code>"/api/v1/calendar/earnings"</code>.
     */
    public String getPath() {
        return path;
    }

    /**
     * What the calendar holds, in one line.
     */
    public String getDescription() {
        return description;
    }
}
