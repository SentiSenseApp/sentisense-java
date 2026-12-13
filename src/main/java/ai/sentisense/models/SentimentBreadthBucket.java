package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One day of sentiment breadth: how the covered stocks split between bullish, neutral and bearish,
 * each stock casting one vote by its mean sentiment.
 *
 * <p>The <code>*Pct</code> fields count stocks; the <code>*MentionPct</code> fields weight the same
 * votes by each stock's mention volume. When the two disagree, a few heavily covered names are
 * carrying the tone. Shares are percentages from 0 to 100 (<code>51.5</code> means 51.5%). The API
 * omits a field rather than sending <code>null</code>, so every field is optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SentimentBreadthBucket extends ApiObject {
    @JsonProperty("date")
    private String date;
    @JsonProperty("coveredStocks")
    private Integer coveredStocks;
    @JsonProperty("totalMentions")
    private Integer totalMentions;
    @JsonProperty("bullish")
    private Double bullish;
    @JsonProperty("neutral")
    private Double neutral;
    @JsonProperty("bearish")
    private Double bearish;
    @JsonProperty("bullishPct")
    private Double bullishPct;
    @JsonProperty("neutralPct")
    private Double neutralPct;
    @JsonProperty("bearishPct")
    private Double bearishPct;
    @JsonProperty("netBreadth")
    private Double netBreadth;
    @JsonProperty("bullishMentionPct")
    private Double bullishMentionPct;
    @JsonProperty("neutralMentionPct")
    private Double neutralMentionPct;
    @JsonProperty("bearishMentionPct")
    private Double bearishMentionPct;
    @JsonProperty("sentimentDispersion")
    private Double sentimentDispersion;

    /**
     * New York calendar day of this bucket, ISO <code>YYYY-MM-DD</code>.
     */
    public String getDate() {
        return date;
    }

    /**
     * Stocks with a reading that cleared the snapshot's <code>minMentions</code>: the breadth
     * denominator.
     */
    public Integer getCoveredStocks() {
        return coveredStocks;
    }

    /**
     * Summed mention volume across those stocks.
     */
    public Integer getTotalMentions() {
        return totalMentions;
    }

    /**
     * Covered stocks classified bullish.
     */
    public Double getBullish() {
        return bullish;
    }

    /**
     * Covered stocks classified neutral.
     */
    public Double getNeutral() {
        return neutral;
    }

    /**
     * Covered stocks classified bearish.
     */
    public Double getBearish() {
        return bearish;
    }

    /**
     * Bullish share of covered stocks, in percent.
     */
    public Double getBullishPct() {
        return bullishPct;
    }

    /**
     * Neutral share of covered stocks, in percent.
     */
    public Double getNeutralPct() {
        return neutralPct;
    }

    /**
     * Bearish share of covered stocks, in percent.
     */
    public Double getBearishPct() {
        return bearishPct;
    }

    /**
     * <code>bullishPct</code> minus <code>bearishPct</code>, in percentage points, from -100 to 100.
     */
    public Double getNetBreadth() {
        return netBreadth;
    }

    /**
     * Bullish share of mentions rather than of stocks, in percent.
     */
    public Double getBullishMentionPct() {
        return bullishMentionPct;
    }

    /**
     * Neutral share of mentions, in percent.
     */
    public Double getNeutralMentionPct() {
        return neutralMentionPct;
    }

    /**
     * Bearish share of mentions, in percent.
     */
    public Double getBearishMentionPct() {
        return bearishMentionPct;
    }

    /**
     * Population standard deviation of the covered stocks' sentiment polarity (each from -1 to 1):
     * high when stocks disagree with each other, low when they share one mood. Absent when fewer than
     * two stocks are covered.
     */
    public Double getSentimentDispersion() {
        return sentimentDispersion;
    }
}
