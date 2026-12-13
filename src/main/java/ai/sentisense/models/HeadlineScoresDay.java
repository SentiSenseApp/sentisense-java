package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/**
 * One closed US Eastern day of a headline-scores response.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class HeadlineScoresDay extends ApiObject {
    @JsonProperty("date")
    private String date;
    @JsonProperty("headlines")
    private Integer headlines;
    @JsonProperty("rated")
    private Integer rated;
    @JsonProperty("strongHeadlines")
    private Integer strongHeadlines;
    @JsonProperty("scores")
    private Map<String, HeadlineScoreCounts> scores;

    /**
     * The day, <code>"YYYY-MM-DD"</code> (US Eastern).
     */
    public String getDate() {
        return date;
    }

    /**
     * News headlines tagged to the entity that day; on the market route, every news headline of
     * the day.
     */
    public Integer getHeadlines() {
        return headlines;
    }

    /**
     * Headlines our decision models scored, at most <code>headlines</code>.
     */
    public Integer getRated() {
        return rated;
    }

    /**
     * Headlines strong on at least one score, each counted once, so it can be less than the sum of
     * the scores' <code>strong</code>.
     */
    public Integer getStrongHeadlines() {
        return strongHeadlines;
    }

    /**
     * Per score key, that day's counts.
     */
    public Map<String, HeadlineScoreCounts> getScores() {
        return scores;
    }
}
