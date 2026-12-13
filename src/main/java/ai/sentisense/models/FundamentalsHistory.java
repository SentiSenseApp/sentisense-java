package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * What <code>stocks().getFundamentalsHistory()</code> returns: up to 40 quarters or 20 years of
 * periods, newest first by <code>periodEndDate</code>.
 *
 * <p>Each period is the object <code>Fundamentals</code> describes, with the trailing-twelve-month,
 * price-ratio and market fields (<code>revenueTTM</code>, <code>netIncomeTTM</code>,
 * <code>epsTTM</code>, <code>quartersIncluded</code>, <code>peRatio</code>, <code>pbRatio</code>,
 * <code>psRatio</code>, <code>marketCap</code>, <code>currentPrice</code>) null on every row;
 * those are filled only by <code>getFundamentals()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FundamentalsHistory extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("timeframe")
    private String timeframe;
    @JsonProperty("count")
    private Integer count;
    @JsonProperty("reason")
    private String reason;
    @JsonProperty("periods")
    private List<Fundamentals> periods;

    /**
     * The canonical spelling of the security answered for: <code>BRK-A</code> and <code>BRKA</code>
     * both return <code>"BRK.A"</code>, and a recognised former ticker returns the current one.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * <code>"quarterly"</code> or <code>"annual"</code>, as requested.
     */
    public String getTimeframe() {
        return timeframe;
    }

    /**
     * Number of periods returned, below <code>limit</code> when fewer exist.
     */
    public Integer getCount() {
        return count;
    }

    /**
     * A fixed explanation when <code>periods</code> is empty: a ticker with no statements (an unknown
     * symbol, an ETF, a very recent listing) returns <code>count: 0</code>, an empty
     * <code>periods</code> and this reason, not a <code>NotFoundException</code>. Read it only when
     * <code>periods</code> is empty.
     */
    public String getReason() {
        return reason;
    }

    /**
     * Newest first. Two rows can share a <code>periodEndDate</code> when the provider republished a
     * period.
     */
    public List<Fundamentals> getPeriods() {
        return periods;
    }
}
