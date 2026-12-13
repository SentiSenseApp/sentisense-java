package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>ChartDataPoint</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChartDataPoint extends ApiObject {
    @JsonProperty("timestamp")
    private Long timestamp;
    @JsonProperty("date")
    private String date;
    @JsonProperty("open")
    private Double open;
    @JsonProperty("high")
    private Double high;
    @JsonProperty("low")
    private Double low;
    @JsonProperty("close")
    private Double close;
    @JsonProperty("volume")
    private Double volume;
    @JsonProperty("session")
    private String session;
    @JsonProperty("adjusted")
    private Boolean adjusted;

    /**
     * Unix timestamp in milliseconds.
     */
    public Long getTimestamp() {
        return timestamp;
    }

    /**
     * The <code>date</code> field.
     */
    public String getDate() {
        return date;
    }

    /**
     * The <code>open</code> field.
     */
    public Double getOpen() {
        return open;
    }

    /**
     * The <code>high</code> field.
     */
    public Double getHigh() {
        return high;
    }

    /**
     * The <code>low</code> field.
     */
    public Double getLow() {
        return low;
    }

    /**
     * The <code>close</code> field.
     */
    public Double getClose() {
        return close;
    }

    /**
     * The <code>volume</code> field.
     */
    public Double getVolume() {
        return volume;
    }

    /**
     * US-equity market session: "pre" (04:00–09:30 ET), "regular" (09:30–16:00 ET), or "post"
     * (16:00–20:00 ET). Populated for intraday timeframes (1D / 5D / 1W / 1M); <code>null</code> for
     * daily / weekly bars (3M and longer) that span whole sessions.
     */
    public String getSession() {
        return session;
    }

    /**
     * True when the bar is restated to the stock's current share count rather than served as it
     * printed at the time. Always true on this endpoint.
     *
     * <p>A stock that has split since a bar was printed would otherwise show that bar on a different
     * basis from the current one, so both prices and volume are converted to current shares. The
     * practical consequence is on <code>volume</code>: for a stock with a large cumulative split
     * factor, older bars can report share counts many times the raw prints of the day, which is the
     * restatement and not an error. Prices through <code>5Y</code> are split-adjusted;
     * <code>10Y</code> and <code>MAX</code> are split- and dividend-adjusted.
     */
    public Boolean getAdjusted() {
        return adjusted;
    }
}
