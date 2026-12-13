package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response model <code>InsiderActivityResponse</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InsiderActivityResponse extends ApiObject {
    @JsonProperty("buys")
    private List<InsiderActivitySummary> buys;
    @JsonProperty("sells")
    private List<InsiderActivitySummary> sells;

    /**
     * The <code>buys</code> field.
     */
    public List<InsiderActivitySummary> getBuys() {
        return buys;
    }

    /**
     * The <code>sells</code> field.
     */
    public List<InsiderActivitySummary> getSells() {
        return sells;
    }
}
