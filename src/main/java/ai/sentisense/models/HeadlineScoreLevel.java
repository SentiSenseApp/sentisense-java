package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One level of a headline score, lowest first: headlines scored from <code>from</code> up to,
 * but not including, <code>to</code> on the 0 to 100 scale.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class HeadlineScoreLevel extends ApiObject {
    @JsonProperty("name")
    private String name;
    @JsonProperty("from")
    private Double from;
    @JsonProperty("to")
    private Double to;
    @JsonProperty("strong")
    private Boolean strong;

    /**
     * Display name, e.g. <code>"Hedged forecast"</code>.
     */
    public String getName() {
        return name;
    }

    /**
     * Lowest score in the level, inclusive.
     */
    public Double getFrom() {
        return from;
    }

    /**
     * Score where the next level starts, exclusive; <code>null</code> for the top level.
     */
    public Double getTo() {
        return to;
    }

    /**
     * Whether the level counts toward the day's <code>strong</code>.
     */
    public Boolean getStrong() {
        return strong;
    }
}
