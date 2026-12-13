package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One ticker's row on the market-wide options radar, from
 * <code>client.options().getOverview()</code>.
 *
 * <p>Every percentile here is against <b>that ticker's own trailing history</b>, never against the
 * rest of the board, so a row's <code>ivRank1y</code> says this name's implied volatility is high
 * for itself and says nothing about whether it is high next to another name's.
 *
 * <p>A covered ticker whose baseline is still building (roughly 60 sessions, plus a liquidity floor)
 * carries its raw readings with the percentiles and <code>interestScore</code> omitted, so absent
 * scores mean "not enough history yet", not "nothing interesting".
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsOverviewRow extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("name")
    private String name;
    @JsonProperty("sector")
    private String sector;
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("sentiment")
    private Double sentiment;
    @JsonProperty("interestScore")
    private Double interestScore;
    @JsonProperty("pcVol")
    private Double pcVol;
    @JsonProperty("pcVolPctl1y")
    private Double pcVolPctl1y;
    @JsonProperty("atmIv")
    private Double atmIv;
    @JsonProperty("ivRank1y")
    private Double ivRank1y;
    @JsonProperty("skew25d")
    private Double skew25d;
    @JsonProperty("skewPctl1y")
    private Double skewPctl1y;
    @JsonProperty("notionalVol")
    private Double notionalVol;
    @JsonProperty("ivMove20")
    private Double ivMove20;
    @JsonProperty("expectedMove1d")
    private Double expectedMove1d;
    @JsonProperty("expectedMove5d")
    private Double expectedMove5d;
    @JsonProperty("expectedMove20d")
    private Double expectedMove20d;
    @JsonProperty("expectedMove1s1d")
    private Double expectedMove1s1d;
    @JsonProperty("expectedMove1s5d")
    private Double expectedMove1s5d;
    @JsonProperty("expectedMove1s20d")
    private Double expectedMove1s20d;
    @JsonProperty("observations1y")
    private Integer observations1y;
    @JsonProperty("unusualCount")
    private Integer unusualCount;
    @JsonProperty("maxVolOiRatio")
    private Double maxVolOiRatio;
    @JsonProperty("maxUnusualPremium")
    private Double maxUnusualPremium;
    @JsonProperty("wallSide")
    private String wallSide;
    @JsonProperty("wallStrike")
    private Double wallStrike;
    @JsonProperty("wallShare")
    private Double wallShare;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Company name, or the fund name on an ETF row. Absent when unmapped.
     */
    public String getName() {
        return name;
    }

    /**
     * Sector on a stock row. On an <b>ETF row this carries the fund's asset class</b>
     * (<code>"Equity"</code>, <code>"Bond"</code>, <code>"Commodity"</code>, ...) rather than a
     * sector, so do not feed the two boards' values into one sector breakdown.
     */
    public String getSector() {
        return sector;
    }

    /**
     * Session this row describes, ISO calendar day.
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * Options-implied positioning lean, roughly -1 to 1, negative for put-heavy.
     */
    public Double getSentiment() {
        return sentiment;
    }

    /**
     * Composite 0-100 blend of how extreme this row's readings are. Omitted while the baseline builds.
     */
    public Double getInterestScore() {
        return interestScore;
    }

    /**
     * Put/call volume ratio for the session.
     */
    public Double getPcVol() {
        return pcVol;
    }

    /**
     * Percentile (0-100) of <code>pcVol</code> within this ticker's own trailing year.
     */
    public Double getPcVolPctl1y() {
        return pcVolPctl1y;
    }

    /**
     * At-the-money implied volatility as a fraction, so <code>0.42</code> is 42%, read on the listed
     * expiry closest to 30 calendar days out, with no interpolation to a constant 30-day maturity.
     */
    public Double getAtmIv() {
        return atmIv;
    }

    /**
     * Where <code>atmIv</code> sits in this ticker's own trailing-year range, 0-100.
     */
    public Double getIvRank1y() {
        return ivRank1y;
    }

    /**
     * <code>iv25p - iv25c</code>, on the same scale as the IVs: <code>0.03</code> is three IV points.
     * Read on the same listed expiry as <code>atmIv</code>, the one closest to 30 calendar days out,
     * with no interpolation.
     */
    public Double getSkew25d() {
        return skew25d;
    }

    /**
     * Percentile (0-100) of <code>skew25d</code> within this ticker's own trailing year.
     */
    public Double getSkewPctl1y() {
        return skewPctl1y;
    }

    /**
     * Estimated premium activity this session: volume times the closing mark times 100, summed in USD.
     * A valuation at the mark, not observed spending; a session completed from a secondary feed is
     * valued at each contract's last trade instead.
     */
    public Double getNotionalVol() {
        return notionalVol;
    }

    /**
     * Signed change of <code>atmIv</code> against its ~20-session mean. Rank "biggest IV moves" by
     * absolute value.
     */
    public Double getIvMove20() {
        return ivMove20;
    }

    /**
     * Calibrated 90% expected move over 1 trading session, as a fraction of price.
     */
    public Double getExpectedMove1d() {
        return expectedMove1d;
    }

    /**
     * The same calibrated 90% range over 5 trading sessions.
     */
    public Double getExpectedMove5d() {
        return expectedMove5d;
    }

    /**
     * The same calibrated 90% range over 20 trading sessions.
     */
    public Double getExpectedMove20d() {
        return expectedMove20d;
    }

    /**
     * One-sigma expected move over 1 trading session: the industry convention, uncalibrated.
     */
    public Double getExpectedMove1s1d() {
        return expectedMove1s1d;
    }

    /**
     * One-sigma expected move over 5 trading sessions.
     */
    public Double getExpectedMove1s5d() {
        return expectedMove1s5d;
    }

    /**
     * One-sigma expected move over 20 trading sessions.
     */
    public Double getExpectedMove1s20d() {
        return expectedMove1s20d;
    }

    /**
     * Trailing-1y observation count, which is what drives the building-baseline state.
     */
    public Integer getObservations1y() {
        return observations1y;
    }

    /**
     * Unusually-active contracts this session.
     */
    public Integer getUnusualCount() {
        return unusualCount;
    }

    /**
     * Largest volume/open-interest multiple among them. Absent when <code>unusualCount</code> is 0.
     */
    public Double getMaxVolOiRatio() {
        return maxVolOiRatio;
    }

    /**
     * Largest premium among them, valued at the closing mark like <code>notionalVol</code> (at the
     * last trade on a session completed from a secondary feed). Absent when <code>unusualCount</code>
     * is 0.
     */
    public Double getMaxUnusualPremium() {
        return maxUnusualPremium;
    }

    /**
     * Side of the single heaviest open-interest wall, <code>"call"</code> or <code>"put"</code>.
     */
    public String getWallSide() {
        return wallSide;
    }

    /**
     * Strike of that wall.
     */
    public Double getWallStrike() {
        return wallStrike;
    }

    /**
     * That wall's share of its own side's open interest, 0 to 1.
     */
    public Double getWallShare() {
        return wallShare;
    }
}
