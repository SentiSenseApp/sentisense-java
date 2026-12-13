package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Envelope returned by <code>client.screener().screens()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ScreenerScreensResponse extends ApiObject {
    @JsonProperty("screens")
    private List<FeaturedScreen> screens;

    /**
     * The <code>screens</code> field.
     */
    public List<FeaturedScreen> getScreens() {
        return screens;
    }
}
