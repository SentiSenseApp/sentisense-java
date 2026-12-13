package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Product capabilities that ride the options responses.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsCapabilities extends ApiObject {
    @JsonProperty("intradayBoard")
    private OptionsIntradayBoardCapability intradayBoard;

    /**
     * The <code>intradayBoard</code> field.
     */
    public OptionsIntradayBoardCapability getIntradayBoard() {
        return intradayBoard;
    }
}
