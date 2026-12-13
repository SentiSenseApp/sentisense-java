package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One of a sector's most mentioned stocks, from a <code>SentimentSectorRow</code>'s
 * <code>mostMentioned</code>. A mention count measures attention only and says nothing about
 * direction.
 *
 * <p>The API omits a field rather than sending <code>null</code>, so every field is optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SentimentSectorMostMentioned extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("mentions7d")
    private Integer mentions7d;
    @JsonProperty("mentionShare")
    private Double mentionShare;
    @JsonProperty("score7d")
    private Double score7d;
    @JsonProperty("score7dLabel")
    private String score7dLabel;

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
     * Mentions of the stock over the last 7 days.
     */
    public Integer getMentions7d() {
        return mentions7d;
    }

    /**
     * <code>mentions7d</code> as a share of the sector's <code>totalMentions</code>, from 0 to 1,
     * rounded down to 4 decimals so a sector's shares never add up past 1.
     */
    public Double getMentionShare() {
        return mentionShare;
    }

    /**
     * The stock's 7-day average SentiSense Score. Omitted when the stock has none.
     */
    public Double getScore7d() {
        return score7d;
    }

    /**
     * Band label for <code>score7d</code>. Omitted with it.
     */
    public String getScore7dLabel() {
        return score7dLabel;
    }
}
