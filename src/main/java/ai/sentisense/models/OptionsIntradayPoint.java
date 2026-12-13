package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One ticker's numbers at one cycle of the intraday options board: counts, a ratio, a percentile
 * and a ticker-level implied volatility, as the board showed them at <code>asOf</code>. It carries
 * no contract symbol, strike, price, premium, open interest or print size. Readings the server
 * cannot compute are omitted, never zero-filled.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsIntradayPoint extends ApiObject {
    @JsonProperty("cycle")
    private Integer cycle;
    @JsonProperty("asOf")
    private Long asOf;
    @JsonProperty("asOfEt")
    private String asOfEt;
    @JsonProperty("callVol")
    private Double callVol;
    @JsonProperty("putVol")
    private Double putVol;
    @JsonProperty("pcVol")
    private Double pcVol;
    @JsonProperty("unusualCount")
    private Integer unusualCount;
    @JsonProperty("maxPremiumPctl1y")
    private Double maxPremiumPctl1y;
    @JsonProperty("atmIv")
    private Double atmIv;

    /**
     * The board's cycle number within the session, starting at 1.
     */
    public Integer getCycle() {
        return cycle;
    }

    /**
     * The cycle's snapshot time, Unix epoch seconds.
     */
    public Long getAsOf() {
        return asOf;
    }

    /**
     * The same moment as <code>"HH:mm ET"</code>.
     */
    public String getAsOfEt() {
        return asOfEt;
    }

    /**
     * Calls traded so far this session, across the chain.
     */
    public Double getCallVol() {
        return callVol;
    }

    /**
     * Puts traded so far this session.
     */
    public Double getPutVol() {
        return putVol;
    }

    /**
     * <code>putVol / callVol</code>. Absent when <code>callVol</code> is 0.
     */
    public Double getPcVol() {
        return pcVol;
    }

    /**
     * Contracts passing the unusual rule so far this session, up to 5: the same count as
     * <code>intradayFlow.unusualCount</code> on the dossier.
     */
    public Integer getUnusualCount() {
        return unusualCount;
    }

    /**
     * Percentile (0-100) of the ticker's largest qualifying unusual contract so far this session
     * (same-day expiries excluded) against its own trailing year. Absent when nothing qualifies, and
     * while that history holds fewer than 60 sessions.
     */
    public Double getMaxPremiumPctl1y() {
        return maxPremiumPctl1y;
    }

    /**
     * At-the-money implied volatility as a fraction (<code>0.42</code> is 42%), read on the listed
     * expiry closest to 30 calendar days out. Closely related to the end-of-day <code>atmIv</code>,
     * but the two can differ on the same chain, so do not treat them as interchangeable. Absent when
     * that expiry has no usable contract.
     */
    public Double getAtmIv() {
        return atmIv;
    }
}
