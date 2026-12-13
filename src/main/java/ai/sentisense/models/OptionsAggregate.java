package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One session's aggregate options activity for a ticker.
 *
 * <p>Every field is optional because the response omits anything it cannot compute rather than
 * sending a null, so check for presence rather than comparing against <code>null</code>. Ratio and
 * implied-volatility fields drop out first: <code>pcVol</code> is absent when call volume is zero.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsAggregate extends ApiObject {
    @JsonProperty("date")
    private String date;
    @JsonProperty("callVol")
    private Double callVol;
    @JsonProperty("putVol")
    private Double putVol;
    @JsonProperty("callOi")
    private Double callOi;
    @JsonProperty("putOi")
    private Double putOi;
    @JsonProperty("pcVol")
    private Double pcVol;
    @JsonProperty("pcOi")
    private Double pcOi;
    @JsonProperty("vwIv")
    private Double vwIv;
    @JsonProperty("atmIv")
    private Double atmIv;
    @JsonProperty("skew25d")
    private Double skew25d;
    @JsonProperty("atmIv60")
    private Double atmIv60;
    @JsonProperty("atmIv90")
    private Double atmIv90;
    @JsonProperty("iv25c")
    private Double iv25c;
    @JsonProperty("iv25p")
    private Double iv25p;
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
    @JsonProperty("netDelta")
    private Double netDelta;
    @JsonProperty("notionalVol")
    private Double notionalVol;
    @JsonProperty("contracts")
    private Double contracts;
    @JsonProperty("maxUnusualPremium")
    private Double maxUnusualPremium;
    @JsonProperty("maxUnusualPremiumEx0dte")
    private Double maxUnusualPremiumEx0dte;
    @JsonProperty("unusualOi")
    private List<OptionsOiFollowUp> unusualOi;

    /**
     * Session date, ISO calendar day <code>"YYYY-MM-DD"</code>.
     */
    public String getDate() {
        return date;
    }

    /**
     * The <code>callVol</code> field.
     */
    public Double getCallVol() {
        return callVol;
    }

    /**
     * The <code>putVol</code> field.
     */
    public Double getPutVol() {
        return putVol;
    }

    /**
     * Call open interest going into this session, counted at the previous close.
     */
    public Double getCallOi() {
        return callOi;
    }

    /**
     * Put open interest going into this session, counted at the previous close.
     */
    public Double getPutOi() {
        return putOi;
    }

    /**
     * Put/call volume ratio.
     */
    public Double getPcVol() {
        return pcVol;
    }

    /**
     * Put/call open-interest ratio, from the same open interest as <code>callOi</code> and
     * <code>putOi</code>: going into this session, counted at the previous close.
     */
    public Double getPcOi() {
        return pcOi;
    }

    /**
     * Volume-weighted implied volatility.
     */
    public Double getVwIv() {
        return vwIv;
    }

    /**
     * At-the-money implied volatility, read on the listed expiry closest to 30 calendar days out, with
     * no interpolation to a constant 30-day maturity.
     */
    public Double getAtmIv() {
        return atmIv;
    }

    /**
     * <code>iv25p - iv25c</code>: positive means puts are bid up relative to calls. Read on the same
     * listed expiry as <code>atmIv</code>, the one closest to 30 calendar days out, with no
     * interpolation.
     */
    public Double getSkew25d() {
        return skew25d;
    }

    /**
     * Roughly 60-day and 90-day at-the-money implied volatility: the term structure.
     */
    public Double getAtmIv60() {
        return atmIv60;
    }

    /**
     * The <code>atmIv90</code> field.
     */
    public Double getAtmIv90() {
        return atmIv90;
    }

    /**
     * Raw 25-delta call and put implied volatilities, read on the listed expiry closest to 30 calendar
     * days out, with no interpolation.
     */
    public Double getIv25c() {
        return iv25c;
    }

    /**
     * The <code>iv25p</code> field.
     */
    public Double getIv25p() {
        return iv25p;
    }

    /**
     * Calibrated 90% expected move over 1 trading session, as a fraction of price, so
     * <code>0.0407</code> is 4.07%. <code>k * atmIv * Math.sqrt(h / 252)</code> with an empirical
     * <code>k</code> (1.48 here) fit on SentiSense's own stored option history. The 90% is a measured
     * historical coverage rate, not a guarantee, and the range carries no direction and no price
     * target.
     */
    public Double getExpectedMove1d() {
        return expectedMove1d;
    }

    /**
     * The same calibrated 90% range over 5 trading sessions (<code>k</code> = 1.56).
     */
    public Double getExpectedMove5d() {
        return expectedMove5d;
    }

    /**
     * The same calibrated 90% range over 20 trading sessions (<code>k</code> = 1.56).
     */
    public Double getExpectedMove20d() {
        return expectedMove20d;
    }

    /**
     * One-sigma expected move over 1 trading session, <code>atmIv * Math.sqrt(h / 252)</code>: the
     * industry convention, roughly 68% of moves, with no calibration applied.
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
     * The <code>netDelta</code> field.
     */
    public Double getNetDelta() {
        return netDelta;
    }

    /**
     * Estimated premium activity: session volume times the closing mark times 100, summed in USD. A
     * valuation at the mark, not observed spending. A session completed from a secondary feed is
     * valued at each contract's last trade instead, and keeps those values unless a complete primary
     * chain arrives within the next four trading sessions.
     */
    public Double getNotionalVol() {
        return notionalVol;
    }

    /**
     * The <code>contracts</code> field.
     */
    public Double getContracts() {
        return contracts;
    }

    /**
     * Largest unusual-contract premium this session; zero when none qualified. Valued at the closing
     * mark like <code>notionalVol</code>, so an estimate rather than money paid, and at the last trade
     * on a session completed from a secondary feed.
     */
    public Double getMaxUnusualPremium() {
        return maxUnusualPremium;
    }

    /**
     * Premium of the session's highlight contract: the largest qualifying premium with an expiry at
     * least one day after the session. Zero when the session was evaluated and none qualified; absent
     * on sessions recorded before this rule existed.
     */
    public Double getMaxUnusualPremiumEx0dte() {
        return maxUnusualPremiumEx0dte;
    }

    /**
     * Open-interest follow-up for the session's unusual contracts, plus its highlight contract when
     * that is not one of them. Absent until the follow-up has been read.
     */
    public List<OptionsOiFollowUp> getUnusualOi() {
        return unusualOi;
    }
}
