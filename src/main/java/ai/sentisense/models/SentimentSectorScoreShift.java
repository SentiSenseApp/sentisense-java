package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One stock's SentiSense Score shift inside its own sector, from a
 * <code>SentimentSectorRow</code>'s <code>scoreShifts</code>. <code>scoreChange7d</code> compares
 * two averages that end on the same day, the 7-day average Score minus the 30-day average Score;
 * it is not the change since a week ago.
 *
 * <p>The API omits a field rather than sending <code>null</code>, so every field is optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SentimentSectorScoreShift extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("category")
    private String category;
    @JsonProperty("score30d")
    private Double score30d;
    @JsonProperty("score30dLabel")
    private String score30dLabel;
    @JsonProperty("score7d")
    private Double score7d;
    @JsonProperty("score7dLabel")
    private String score7dLabel;
    @JsonProperty("scoreChange7d")
    private Double scoreChange7d;
    @JsonProperty("mentions7d")
    private Integer mentions7d;

    /**
     * Stock ticker.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Company name.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * <code>"improving"</code> for a rising Score, <code>"deteriorating"</code> for a falling one.
     */
    public String getCategory() {
        return category;
    }

    /**
     * The stock's 30-day average SentiSense Score.
     */
    public Double getScore30d() {
        return score30d;
    }

    /**
     * Band label for <code>score30d</code>.
     */
    public String getScore30dLabel() {
        return score30dLabel;
    }

    /**
     * The stock's 7-day average SentiSense Score.
     */
    public Double getScore7d() {
        return score7d;
    }

    /**
     * Band label for <code>score7d</code>.
     */
    public String getScore7dLabel() {
        return score7dLabel;
    }

    /**
     * <code>score7d</code> minus <code>score30d</code>, in Score points, computed before rounding.
     * The two averages and the difference are rounded independently, so the printed fields can
     * differ by 0.0001.
     */
    public Double getScoreChange7d() {
        return scoreChange7d;
    }

    /**
     * Mentions of the stock over the last 7 days.
     */
    public Integer getMentions7d() {
        return mentions7d;
    }
}
