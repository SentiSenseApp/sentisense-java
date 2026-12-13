package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * The calendars the API serves, returned by <code>calendar().list()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CalendarListResponse extends ApiObject {
    @JsonProperty("calendars")
    private List<CalendarListing> calendars;

    /**
     * The <code>calendars</code> field.
     */
    public List<CalendarListing> getCalendars() {
        return calendars;
    }
}
