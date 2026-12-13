package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>EtfSentimentReading</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EtfSentimentReading extends ApiObject {
    @JsonProperty("sentiSenseScore")
    private Double sentiSenseScore;
    @JsonProperty("scoreLabel")
    private String scoreLabel;
    @JsonProperty("asOfTimestamp")
    private Long asOfTimestamp;

    /**
     * The <code>sentiSenseScore</code> field.
     */
    public Double getSentiSenseScore() {
        return sentiSenseScore;
    }

    /**
     * BULLISH / NEUTRAL / BEARISH.
     */
    public String getScoreLabel() {
        return scoreLabel;
    }

    /**
     * Epoch seconds when the underlying metric was produced.
     */
    public Long getAsOfTimestamp() {
        return asOfTimestamp;
    }
}
