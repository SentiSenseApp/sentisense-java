package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A news story moving a stock's sentiment, with its own tone.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SentimentDriver extends ApiObject {
    @JsonProperty("title")
    private String title;
    @JsonProperty("tone")
    private Double tone;

    /**
     * The <code>title</code> field.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Tone of this driver in [-1, 1].
     */
    public Double getTone() {
        return tone;
    }
}
