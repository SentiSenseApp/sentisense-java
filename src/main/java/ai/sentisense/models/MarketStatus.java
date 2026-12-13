package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>MarketStatus</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class MarketStatus extends ApiObject {
    @JsonProperty("status")
    private String status;

    /**
     * The <code>status</code> field.
     */
    public String getStatus() {
        return status;
    }
}
