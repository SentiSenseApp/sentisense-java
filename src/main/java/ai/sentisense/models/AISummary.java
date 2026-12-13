package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>AISummary</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AISummary extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }
}
