package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One matching stock. Every row carries the full field set rather than only the fields you
 * filtered on, so you can sort or post-process client side without a second call. A field with no
 * data for that ticker is <code>null</code>, and a row missing the field you filtered on never
 * matches in either direction.
 *
 * <p><code>sentiSenseScore7D</code> / <code>sentiSenseScore1M</code> are the SentiSense Score, not
 * sentiment polarity: unbounded, banded at 5 / 13 / 23 either side of zero.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ScreenerRow extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("sentiSenseScore7D")
    private Double sentiSenseScore7D;
    @JsonProperty("sentiSenseScore1M")
    private Double sentiSenseScore1M;
    @JsonProperty("sentiSenseScore7DThinSample")
    private Boolean sentiSenseScore7DThinSample;
    @JsonProperty("sentiSenseScore1MThinSample")
    private Boolean sentiSenseScore1MThinSample;
    @JsonProperty("scoreChange7D")
    private Double scoreChange7D;
    @JsonProperty("sentimentDirection")
    private Double sentimentDirection;
    @JsonProperty("socialDominance")
    private Double socialDominance;
    @JsonProperty("mentionShare")
    private Double mentionShare;
    @JsonProperty("mentionVelocity")
    private Double mentionVelocity;
    @JsonProperty("mentionsLast3D")
    private Integer mentionsLast3D;
    @JsonProperty("mentionsPrior3D")
    private Integer mentionsPrior3D;
    @JsonProperty("dominanceChange")
    private Double dominanceChange;
    @JsonProperty("marketCap")
    private Double marketCap;
    @JsonProperty("currentPrice")
    private Double currentPrice;
    @JsonProperty("changePercent")
    private Double changePercent;
    @JsonProperty("change")
    private Double change;
    @JsonProperty("volume")
    private Double volume;
    @JsonProperty("week52High")
    private Double week52High;
    @JsonProperty("week52Low")
    private Double week52Low;
    @JsonProperty("pctOff52wHigh")
    private Double pctOff52wHigh;
    @JsonProperty("pctOff52wLow")
    private Double pctOff52wLow;
    @JsonProperty("analystBuyRatioPct")
    private Double analystBuyRatioPct;
    @JsonProperty("analystTargetUpsidePct")
    private Double analystTargetUpsidePct;
    @JsonProperty("analystCount")
    private Integer analystCount;
    @JsonProperty("analystRatingMomentum30D")
    private Double analystRatingMomentum30D;
    @JsonProperty("analystRatingMean")
    private Double analystRatingMean;
    @JsonProperty("pctOff200dMa")
    private Double pctOff200dMa;
    @JsonProperty("pctOff50dMa")
    private Double pctOff50dMa;
    @JsonProperty("maCrossState")
    private Double maCrossState;
    @JsonProperty("return1M")
    private Double return1M;
    @JsonProperty("return3M")
    private Double return3M;
    @JsonProperty("return6M")
    private Double return6M;
    @JsonProperty("return1Y")
    private Double return1Y;
    @JsonProperty("volatility30D")
    private Double volatility30D;
    @JsonProperty("sentisenseScoreBars7D")
    private List<Double> sentisenseScoreBars7D;
    @JsonProperty("sentisenseScoreBars30D")
    private List<Double> sentisenseScoreBars30D;
    @JsonProperty("priceSparkline30D")
    private List<Double> priceSparkline30D;
    @JsonProperty("lastUpdated")
    private Long lastUpdated;
    @JsonProperty("priceAsOf")
    private Long priceAsOf;
    @JsonProperty("ratingLetter")
    private String ratingLetter;
    @JsonProperty("ratingScore")
    private Double ratingScore;
    @JsonProperty("ratingPercentile")
    private Double ratingPercentile;
    @JsonProperty("ivRank1y")
    private Double ivRank1y;
    @JsonProperty("pcVol")
    private Double pcVol;
    @JsonProperty("pcVolPctl1y")
    private Double pcVolPctl1y;
    @JsonProperty("skew25dPctl1y")
    private Double skew25dPctl1y;
    @JsonProperty("optionsInterestScore")
    private Double optionsInterestScore;
    @JsonProperty("maxUnusualPremium")
    private Double maxUnusualPremium;
    @JsonProperty("expectedMove20d")
    private Double expectedMove20d;
    @JsonProperty("optionsAsOf")
    private String optionsAsOf;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * 7-day average SentiSense Score.
     */
    public Double getSentiSenseScore7D() {
        return sentiSenseScore7D;
    }

    /**
     * 1-month average SentiSense Score.
     */
    public Double getSentiSenseScore1M() {
        return sentiSenseScore1M;
    }

    /**
     * True when the 7-day Score window holds fewer than 10 directional mentions (bullish plus
     * bearish). It does not change the Score and is not filterable. Absent when sample metadata is
     * unavailable.
     */
    public Boolean getSentiSenseScore7DThinSample() {
        return sentiSenseScore7DThinSample;
    }

    /**
     * Same as <code>sentiSenseScore7DThinSample</code> for the 30-day Score, at fewer than 20
     * directional mentions.
     */
    public Boolean getSentiSenseScore1MThinSample() {
        return sentiSenseScore1MThinSample;
    }

    /**
     * 7-day Score minus the 1-month baseline; positive means strengthening.
     */
    public Double getScoreChange7D() {
        return scoreChange7D;
    }

    /**
     * Side of the neutral band the 7-day Score sits on: <code>1</code> / <code>0</code> /
     * <code>-1</code>.
     */
    public Double getSentimentDirection() {
        return sentimentDirection;
    }

    /**
     * The <code>socialDominance</code> field.
     */
    public Double getSocialDominance() {
        return socialDominance;
    }

    /**
     * The <code>mentionShare</code> field.
     */
    public Double getMentionShare() {
        return mentionShare;
    }

    /**
     * The <code>mentionVelocity</code> field.
     */
    public Double getMentionVelocity() {
        return mentionVelocity;
    }

    /**
     * Mentions over the last 3 complete New York days, the newer count <code>mentionVelocity</code>
     * compares. <code>null</code> for a stock with no mention history, <code>0</code> for one with
     * history but no mentions in the window; absent from a server older than the field.
     */
    public Integer getMentionsLast3D() {
        return mentionsLast3D;
    }

    /**
     * Mentions over the 3 days before those. <code>mentionVelocity</code> is <code>null</code> when
     * this is below 10. Neither count is filterable.
     */
    public Integer getMentionsPrior3D() {
        return mentionsPrior3D;
    }

    /**
     * The <code>dominanceChange</code> field.
     */
    public Double getDominanceChange() {
        return dominanceChange;
    }

    /**
     * USD.
     */
    public Double getMarketCap() {
        return marketCap;
    }

    /**
     * The <code>currentPrice</code> field.
     */
    public Double getCurrentPrice() {
        return currentPrice;
    }

    /**
     * The <code>changePercent</code> field.
     */
    public Double getChangePercent() {
        return changePercent;
    }

    /**
     * The <code>change</code> field.
     */
    public Double getChange() {
        return change;
    }

    /**
     * The <code>volume</code> field.
     */
    public Double getVolume() {
        return volume;
    }

    /**
     * The <code>week52High</code> field.
     */
    public Double getWeek52High() {
        return week52High;
    }

    /**
     * The <code>week52Low</code> field.
     */
    public Double getWeek52Low() {
        return week52Low;
    }

    /**
     * Signed-negative percent below the 52-week high.
     */
    public Double getPctOff52wHigh() {
        return pctOff52wHigh;
    }

    /**
     * Signed-positive percent above the 52-week low.
     */
    public Double getPctOff52wLow() {
        return pctOff52wLow;
    }

    /**
     * Share of rating analysts saying buy, 0..100. Higher is more bullish.
     */
    public Double getAnalystBuyRatioPct() {
        return analystBuyRatioPct;
    }

    /**
     * The <code>analystTargetUpsidePct</code> field.
     */
    public Double getAnalystTargetUpsidePct() {
        return analystTargetUpsidePct;
    }

    /**
     * The <code>analystCount</code> field.
     */
    public Integer getAnalystCount() {
        return analystCount;
    }

    /**
     * The <code>analystRatingMomentum30D</code> field.
     */
    public Double getAnalystRatingMomentum30D() {
        return analystRatingMomentum30D;
    }

    /**
     * Vendor 1-to-5 scale. <b>INVERTED: 1.0 is strong buy.</b>
     */
    public Double getAnalystRatingMean() {
        return analystRatingMean;
    }

    /**
     * The <code>pctOff200dMa</code> field.
     */
    public Double getPctOff200dMa() {
        return pctOff200dMa;
    }

    /**
     * The <code>pctOff50dMa</code> field.
     */
    public Double getPctOff50dMa() {
        return pctOff50dMa;
    }

    /**
     * Ordinal: <code>1</code> golden cross, <code>-1</code> death cross, <code>0</code> neither.
     */
    public Double getMaCrossState() {
        return maCrossState;
    }

    /**
     * The <code>return1M</code> field.
     */
    public Double getReturn1M() {
        return return1M;
    }

    /**
     * The <code>return3M</code> field.
     */
    public Double getReturn3M() {
        return return3M;
    }

    /**
     * The <code>return6M</code> field.
     */
    public Double getReturn6M() {
        return return6M;
    }

    /**
     * The <code>return1Y</code> field.
     */
    public Double getReturn1Y() {
        return return1Y;
    }

    /**
     * The <code>volatility30D</code> field.
     */
    public Double getVolatility30D() {
        return volatility30D;
    }

    /**
     * Daily Score values for the last 7 days, oldest first.
     */
    public List<Double> getSentisenseScoreBars7D() {
        return sentisenseScoreBars7D;
    }

    /**
     * Weekly-grouped Score values across the last 30 days, oldest first.
     */
    public List<Double> getSentisenseScoreBars30D() {
        return sentisenseScoreBars30D;
    }

    /**
     * Daily closes for the last 30 days, oldest first.
     */
    public List<Double> getPriceSparkline30D() {
        return priceSparkline30D;
    }

    /**
     * Epoch seconds: when the row's snapshot was built. For the price's age read
     * <code>priceAsOf</code>.
     */
    public Long getLastUpdated() {
        return lastUpdated;
    }

    /**
     * When the market data behind <code>currentPrice</code>, <code>change</code> and
     * <code>changePercent</code> is from, epoch <b>milliseconds</b>: the same field and unit as
     * <code>priceAsOf</code> on the quote endpoints. <code>null</code> outside regular hours, on a
     * previous-close fallback, and when no quote was available, so read <code>null</code> as unknown
     * rather than fresh. Absent on responses from before the field shipped.
     */
    public Long getPriceAsOf() {
        return priceAsOf;
    }

    /**
     * SentiSense Rating letter, <code>"A"</code> to <code>"F"</code>. <code>null</code> for an unrated
     * stock.
     */
    public String getRatingLetter() {
        return ratingLetter;
    }

    /**
     * The graded 0-100 Rating score a Rating sort orders by. <code>null</code> when unrated.
     */
    public Double getRatingScore() {
        return ratingScore;
    }

    /**
     * The 0-100 rank among the stocks rated that day, before risk adjustments. <code>null</code> when
     * unrated.
     */
    public Double getRatingPercentile() {
        return ratingPercentile;
    }

    /**
     * IV rank, 0-100: where implied volatility sits in its own trailing one-year range. End of day,
     * from the nightly options board; <code>optionsAsOf</code> says which session. <code>null</code>
     * when the stock has no reading; absent on responses from before the field shipped.
     */
    public Double getIvRank1y() {
        return ivRank1y;
    }

    /**
     * Put volume divided by call volume in that session. End of day.
     */
    public Double getPcVol() {
        return pcVol;
    }

    /**
     * Percentile, 0-100, of <code>pcVol</code> against the stock's own trailing year. End of day.
     */
    public Double getPcVolPctl1y() {
        return pcVolPctl1y;
    }

    /**
     * Percentile, 0-100, of the 25-delta skew against the stock's own trailing year. End of day.
     */
    public Double getSkew25dPctl1y() {
        return skew25dPctl1y;
    }

    /**
     * Composite 0-100 options interest score; <code>null</code> when unscored. End of day.
     */
    public Double getOptionsInterestScore() {
        return optionsInterestScore;
    }

    /**
     * Dollar premium of the session's largest unusual contract; <code>null</code> when there was none.
     * End of day.
     */
    public Double getMaxUnusualPremium() {
        return maxUnusualPremium;
    }

    /**
     * Options-implied 90% expected move over 20 trading sessions as a <b>fraction</b> of price
     * (<code>0.2</code> is 20%), the same number as <code>expectedMove20d</code> on the options
     * endpoints. End of day.
     */
    public Double getExpectedMove20d() {
        return expectedMove20d;
    }

    /**
     * ISO date (<code>YYYY-MM-DD</code>) of the session the options values are from. <code>null</code>
     * when no valid options overview row was joined for the ticker; individual readings may still be
     * <code>null</code> when the date is present.
     */
    public String getOptionsAsOf() {
        return optionsAsOf;
    }
}
