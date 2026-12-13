package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response model <code>StockSentiment</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StockSentiment extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("sentisenseScore")
    private Double sentisenseScore;
    @JsonProperty("sentisenseScoreAvg30d")
    private Double sentisenseScoreAvg30d;
    @JsonProperty("sentisenseScoreThinSample")
    private Boolean sentisenseScoreThinSample;
    @JsonProperty("sentisenseScoreAvg30dThinSample")
    private Boolean sentisenseScoreAvg30dThinSample;
    @JsonProperty("sentisenseScoreDelta30d")
    private Double sentisenseScoreDelta30d;
    @JsonProperty("scoreLabel")
    private String scoreLabel;
    @JsonProperty("direction")
    private String direction;
    @JsonProperty("latestDirection")
    private String latestDirection;
    @JsonProperty("trend")
    private String trend;
    @JsonProperty("scoreSparkline")
    private List<Double> scoreSparkline;
    @JsonProperty("mentions")
    private Double mentions;
    @JsonProperty("mentionsAvg30d")
    private Double mentionsAvg30d;
    @JsonProperty("socialDominance")
    private Double socialDominance;
    @JsonProperty("bySource")
    private List<SentimentSourceTone> bySource;
    @JsonProperty("relatedTickers")
    private List<RelatedTicker> relatedTickers;
    @JsonProperty("drivers")
    private List<SentimentDriver> drivers;
    @JsonProperty("narrative")
    private String narrative;
    @JsonProperty("faq")
    private List<FaqEntry> faq;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>companyName</code> field.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * ISO date (YYYY-MM-DD) the data is current as of.
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * Today's SentiSense Score: a 0-centered composite of sentiment and mentions, unbounded.
     *
     * <p><code>null</code> until the day's first reading lands (mid-morning US Eastern, later at
     * weekends): a timing state meaning "no reading yet", never a Score of zero, since a measured 0 is
     * served as <code>0</code>. Do not coerce it to 0. For a figure that is always present, read the
     * 30-day fields (<code>sentisenseScoreAvg30d</code>, <code>scoreLabel</code>,
     * <code>direction</code>).
     */
    public Double getSentisenseScore() {
        return sentisenseScore;
    }

    /**
     * 30-day average Score, the stable regime figure.
     */
    public Double getSentisenseScoreAvg30d() {
        return sentisenseScoreAvg30d;
    }

    /**
     * True when today's scored bucket has fewer than 10 directional mentions (bullish plus bearish),
     * false at 10 or more. The Score is still served. Absent when the reading or its sample metadata
     * is unavailable.
     */
    public Boolean getSentisenseScoreThinSample() {
        return sentisenseScoreThinSample;
    }

    /**
     * True when the rows behind the 30-day average hold fewer than 20 directional mentions, false at
     * 20 or more. Absent when sample metadata is unavailable.
     */
    public Boolean getSentisenseScoreAvg30dThinSample() {
        return sentisenseScoreAvg30dThinSample;
    }

    /**
     * The <code>sentisenseScoreDelta30d</code> field.
     */
    public Double getSentisenseScoreDelta30d() {
        return sentisenseScoreDelta30d;
    }

    /**
     * Seven-band label of the 30-day average.
     */
    public String getScoreLabel() {
        return scoreLabel;
    }

    /**
     * "Bullish" | "Neutral" | "Bearish", from the 30-day average.
     */
    public String getDirection() {
        return direction;
    }

    /**
     * Same three bands, from today's read. <code>null</code> whenever <code>sentisenseScore</code> is,
     * until the day's first reading lands; <code>direction</code>, from the 30-day average, is the
     * fallback.
     */
    public String getLatestDirection() {
        return latestDirection;
    }

    /**
     * "UP" | "DOWN" | "FLAT".
     */
    public String getTrend() {
        return trend;
    }

    /**
     * Daily Score series.
     */
    public List<Double> getScoreSparkline() {
        return scoreSparkline;
    }

    /**
     * Mention volume of the latest New York daily bucket with data: today's once it lands, otherwise
     * an earlier day, which <code>narrative</code> and <code>faq</code> name. <code>null</code> when
     * there is none.
     */
    public Double getMentions() {
        return mentions;
    }

    /**
     * 30-day average mentions per day.
     */
    public Double getMentionsAvg30d() {
        return mentionsAvg30d;
    }

    /**
     * Latest share of voice, as a fraction (0.021 = 2.1%). Note this is NOT the same unit as
     * <code>mentionShare</code>.
     */
    public Double getSocialDominance() {
        return socialDominance;
    }

    /**
     * Per-source tone, loudest source first.
     */
    public List<SentimentSourceTone> getBySource() {
        return bySource;
    }

    /**
     * The <code>relatedTickers</code> field.
     */
    public List<RelatedTicker> getRelatedTickers() {
        return relatedTickers;
    }

    /**
     * The <code>drivers</code> field.
     */
    public List<SentimentDriver> getDrivers() {
        return drivers;
    }

    /**
     * Plain-language summary of why the Score sits where it does.
     */
    public String getNarrative() {
        return narrative;
    }

    /**
     * The <code>faq</code> field.
     */
    public List<FaqEntry> getFaq() {
        return faq;
    }

    /** An entry of the inline object type on <code>StockSentiment</code>. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class RelatedTicker extends ApiObject {
        @JsonProperty("ticker")
        private String ticker;
        @JsonProperty("name")
        private String name;

        /**
         * The <code>ticker</code> field.
         */
        public String getTicker() {
            return ticker;
        }

        /**
         * The <code>name</code> field.
         */
        public String getName() {
            return name;
        }
    }

    /** An entry of the inline object type on <code>StockSentiment</code>. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class FaqEntry extends ApiObject {
        @JsonProperty("question")
        private String question;
        @JsonProperty("answer")
        private String answer;

        /**
         * The <code>question</code> field.
         */
        public String getQuestion() {
            return question;
        }

        /**
         * The <code>answer</code> field.
         */
        public String getAnswer() {
            return answer;
        }
    }
}
