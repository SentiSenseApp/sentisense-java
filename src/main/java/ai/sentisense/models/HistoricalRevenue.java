package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * The income-statement series from <code>stocks().getHistoricalRevenue()</code>: revenue, gross
 * profit, operating income, net income and EPS per fiscal period, recent periods only (roughly the
 * last three to four years). For longer history use
 * <code>stocks().getFundamentalsHistory()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class HistoricalRevenue extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("timeframe")
    private String timeframe;
    @JsonProperty("count")
    private Integer count;
    @JsonProperty("reason")
    private String reason;
    @JsonProperty("dataPoints")
    private List<HistoricalRevenuePoint> dataPoints;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * <code>"quarterly"</code> or <code>"annual"</code>.
     */
    public String getTimeframe() {
        return timeframe;
    }

    /**
     * Number of entries in <code>dataPoints</code>.
     */
    public Integer getCount() {
        return count;
    }

    /**
     * Set when there is no data: <code>dataPoints</code> is then empty.
     */
    public String getReason() {
        return reason;
    }

    /**
     * The <code>dataPoints</code> field.
     */
    public List<HistoricalRevenuePoint> getDataPoints() {
        return dataPoints;
    }
}
