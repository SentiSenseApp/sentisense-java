package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One category of an event-counts response, in display order.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EventCategory extends ApiObject {
    @JsonProperty("key")
    private String key;
    @JsonProperty("name")
    private String name;
    @JsonProperty("eventTypes")
    private List<String> eventTypes;

    /**
     * Category key, as used in each day's <code>categories</code>, e.g. <code>"RESULTS"</code>.
     */
    public String getKey() {
        return key;
    }

    /**
     * Display name, e.g. <code>"Results and outlook"</code>.
     */
    public String getName() {
        return name;
    }

    /**
     * The story event types this category groups, the same values as a story's event types.
     */
    public List<String> getEventTypes() {
        return eventTypes;
    }
}
