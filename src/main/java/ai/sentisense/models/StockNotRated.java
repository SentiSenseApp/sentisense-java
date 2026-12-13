package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;

/**
 * A stock with no grade for <code>asOf</code>. A normal 200, not an error: ETFs and tickers
 * outside the swept universe answer this way, and the composition still arrives so a card can
 * render.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonDeserialize(using = JsonDeserializer.None.class)
public class StockNotRated extends StockRatingResponse {
    @JsonProperty("reason")
    private String reason;
    @JsonProperty("dimensionsPresent")
    private Integer dimensionsPresent;
    @JsonProperty("presentDimensions")
    private List<String> presentDimensions;

    /**
     * Why there is no grade.
     */
    public String getReason() {
        return reason;
    }

    /**
     * How many of the seven dimensions had data.
     */
    public Integer getDimensionsPresent() {
        return dimensionsPresent;
    }

    /**
     * Which dimensions had data, by <code>key</code>.
     */
    public List<String> getPresentDimensions() {
        return presentDimensions;
    }
}
