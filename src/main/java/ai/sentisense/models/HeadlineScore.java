package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One score definition of a headline-scores response. A headline is strong on the score when it
 * scores <code>strongFrom</code> or more; one scored below the lowest level counts in
 * <code>rated</code> only.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class HeadlineScore extends ApiObject {
    @JsonProperty("key")
    private String key;
    @JsonProperty("name")
    private String name;
    @JsonProperty("strongFrom")
    private Double strongFrom;
    @JsonProperty("strongLabel")
    private String strongLabel;
    @JsonProperty("levels")
    private List<HeadlineScoreLevel> levels;

    /**
     * Score key, as used in each day's <code>scores</code>: <code>"UNCERTAINTY"</code>,
     * <code>"PROMOTION"</code> or <code>"RESOLUTION"</code>.
     */
    public String getKey() {
        return key;
    }

    /**
     * Display name, e.g. <code>"Expressed uncertainty"</code>.
     */
    public String getName() {
        return name;
    }

    /**
     * The score, on the 0 to 100 scale, from which a headline counts as strong.
     */
    public Double getStrongFrom() {
        return strongFrom;
    }

    /**
     * What strong means for this score, in words.
     */
    public String getStrongLabel() {
        return strongLabel;
    }

    /**
     * The score's levels, lowest first.
     */
    public List<HeadlineScoreLevel> getLevels() {
        return levels;
    }
}
