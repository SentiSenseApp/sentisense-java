package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Per-source tone for a stock: where the conversation is, and how it leans.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SentimentSourceTone extends ApiObject {
    @JsonProperty("source")
    private String source;
    @JsonProperty("direction")
    private String direction;
    @JsonProperty("mentionShare")
    private Double mentionShare;
    @JsonProperty("value")
    private Double value;

    /**
     * "News", "Reddit", "X", "YouTube", "Substack".
     */
    public String getSource() {
        return source;
    }

    /**
     * "Bullish" | "Neutral" | "Bearish".
     */
    public String getDirection() {
        return direction;
    }

    /**
     * Whole-number percent of this stock's mentions, not a fraction. Each source's share is rounded
     * independently, so the array sums to about 100 rather than exactly 100: 101 is common and is not
     * a data error. Do not use the shares to reconstruct per-source counts.
     */
    public Double getMentionShare() {
        return mentionShare;
    }

    /**
     * Exact polarity in [-1, 1].
     */
    public Double getValue() {
        return value;
    }
}
