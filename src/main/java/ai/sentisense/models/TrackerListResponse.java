package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Discovery envelope returned by <code>client.trackers().list()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackerListResponse extends ApiObject {
    @JsonProperty("trackers")
    private List<TrackerListing> trackers;

    /**
     * The <code>trackers</code> field.
     */
    public List<TrackerListing> getTrackers() {
        return trackers;
    }
}
