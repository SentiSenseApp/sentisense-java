package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Price-to-earnings for one stock, from <code>stocks().getFundamentalsPe()</code>: the trailing
 * and forward P/E at the latest price and the trailing P/E over time. The response carries no
 * prices.
 *
 * <p>A ticker with no statements (an ETF, a very recent listing) resolves with an
 * <code>unavailableReason</code> on each block and no points, not an error.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FundamentalsPe extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("reportedCurrency")
    private String reportedCurrency;
    @JsonProperty("trailing")
    private FundamentalsPeTrailing trailing;
    @JsonProperty("forward")
    private FundamentalsPeForward forward;
    @JsonProperty("history")
    private FundamentalsPeHistory history;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The currency of the company's statements; P/E is computed for US-dollar statements only.
     */
    public String getReportedCurrency() {
        return reportedCurrency;
    }

    /**
     * The <code>trailing</code> field.
     */
    public FundamentalsPeTrailing getTrailing() {
        return trailing;
    }

    /**
     * The <code>forward</code> field.
     */
    public FundamentalsPeForward getForward() {
        return forward;
    }

    /**
     * The <code>history</code> field.
     */
    public FundamentalsPeHistory getHistory() {
        return history;
    }
}
