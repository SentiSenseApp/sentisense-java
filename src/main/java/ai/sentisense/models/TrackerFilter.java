package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One filter a tracker accepts, as listed by <code>client.trackers().list()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackerFilter extends ApiObject {
    @JsonProperty("key")
    private String key;
    @JsonProperty("values")
    private List<String> values;

    /**
     * Filter name, e.g. <code>"state"</code>.
     */
    public String getKey() {
        return key;
    }

    /**
     * The complete list of accepted values, e.g. <code>["AZ", "FEDERAL", "TX"]</code>.
     */
    public List<String> getValues() {
        return values;
    }
}
