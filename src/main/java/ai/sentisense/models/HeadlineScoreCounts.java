package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One score on one day of a headline-scores response.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class HeadlineScoreCounts extends ApiObject {
    @JsonProperty("rated")
    private Integer rated;
    @JsonProperty("strong")
    private Integer strong;
    @JsonProperty("levels")
    private List<Integer> levels;

    /**
     * Headlines that received this score, at most the day's <code>rated</code>.
     */
    public Integer getRated() {
        return rated;
    }

    /**
     * Headlines that scored <code>strongFrom</code> or more, the sum of the strong levels.
     */
    public Integer getStrong() {
        return strong;
    }

    /**
     * Headlines per level, in the order of the score's <code>levels</code>.
     */
    public List<Integer> getLevels() {
        return levels;
    }
}
