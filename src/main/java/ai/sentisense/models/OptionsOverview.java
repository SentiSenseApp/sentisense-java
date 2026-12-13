package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * The market-wide options radar, from <code>client.options().getOverview()</code>.
 *
 * <p><b>Two separately-ranked boards, never one.</b> <code>rows</code> is the covered stock universe
 * and <code>etfRows</code> is the covered ETF universe, each already sorted by
 * <code>interestScore</code> descending with unscored building-baseline rows last. Concatenating
 * them produces a ranking that means nothing, because every reading behind the score is a
 * percentile of that ticker's own past: an ETF's 90th percentile and a single stock's 90th
 * percentile are measured against different histories.
 *
 * <p>The aggregates split the same way. <code>medianIvRank</code>, <code>marketPcVol</code>,
 * <code>extremeCount</code> and <code>coverageCount</code> describe the stock board only; the four
 * <code>etf</code>-prefixed fields describe the ETF board and are omitted entirely when a build
 * has no ETF rows.
 *
 * <p>End of day, not live: <code>asOf</code> is the latest completed session. The exception is
 * <code>intradayActiveCount</code>, <code>intradayRanking</code> and <code>capabilities</code>,
 * which summarize today's intraday board across stocks, are dated by <code>intradayAsOf</code>
 * (epoch seconds) and <code>intradayAsOfEt</code>, are the same on every tier, and are omitted
 * before the day's first board.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsOverview extends ApiObject {
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("medianIvRank")
    private Double medianIvRank;
    @JsonProperty("marketPcVol")
    private Double marketPcVol;
    @JsonProperty("extremeCount")
    private Integer extremeCount;
    @JsonProperty("coverageCount")
    private Integer coverageCount;
    @JsonProperty("rows")
    private List<OptionsOverviewRow> rows;
    @JsonProperty("etfRows")
    private List<OptionsOverviewRow> etfRows;
    @JsonProperty("highlights")
    private List<OptionsHighlight> highlights;
    @JsonProperty("etfHighlights")
    private List<OptionsHighlight> etfHighlights;
    @JsonProperty("etfMedianIvRank")
    private Double etfMedianIvRank;
    @JsonProperty("etfMarketPcVol")
    private Double etfMarketPcVol;
    @JsonProperty("etfExtremeCount")
    private Integer etfExtremeCount;
    @JsonProperty("etfCoverageCount")
    private Integer etfCoverageCount;
    @JsonProperty("etfTotalCount")
    private Integer etfTotalCount;
    @JsonProperty("builtAt")
    private Long builtAt;
    @JsonProperty("highlightPolicy")
    private String highlightPolicy;
    @JsonProperty("etfHighlightPolicy")
    private String etfHighlightPolicy;
    @JsonProperty("intradayActiveCount")
    private Integer intradayActiveCount;
    @JsonProperty("intradayRanking")
    private List<String> intradayRanking;
    @JsonProperty("intradayAsOf")
    private Long intradayAsOf;
    @JsonProperty("intradayAsOfEt")
    private String intradayAsOfEt;
    @JsonProperty("capabilities")
    private OptionsCapabilities capabilities;

    /**
     * Session the build describes, ISO calendar day.
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * Median <code>ivRank1y</code> across the stock board.
     */
    public Double getMedianIvRank() {
        return medianIvRank;
    }

    /**
     * Median put/call volume ratio across the stock board.
     */
    public Double getMarketPcVol() {
        return marketPcVol;
    }

    /**
     * Stock rows reading as extreme today, out of <code>coverageCount</code>.
     */
    public Integer getExtremeCount() {
        return extremeCount;
    }

    /**
     * Full size of the stock board, which stays the full number even on a truncated FREE response.
     */
    public Integer getCoverageCount() {
        return coverageCount;
    }

    /**
     * The stock board, ranked. FREE keys receive the top 25; the envelope's <code>totalCount</code>
     * carries the full size.
     */
    public List<OptionsOverviewRow> getRows() {
        return rows;
    }

    /**
     * The ETF board, ranked independently. FREE keys receive the top 25; <code>etfTotalCount</code>
     * carries the full size. Omitted entirely when a build has no ETF rows.
     */
    public List<OptionsOverviewRow> getEtfRows() {
        return etfRows;
    }

    /**
     * Stock session highlights, up to 3 for FREE keys and 10 for PRO. Omitted when empty.
     */
    public List<OptionsHighlight> getHighlights() {
        return highlights;
    }

    /**
     * ETF session highlights, up to 3 for FREE keys and 10 for PRO. Omitted when empty.
     */
    public List<OptionsHighlight> getEtfHighlights() {
        return etfHighlights;
    }

    /**
     * Median <code>ivRank1y</code> across the ETF board.
     */
    public Double getEtfMedianIvRank() {
        return etfMedianIvRank;
    }

    /**
     * Median put/call volume ratio across the ETF board.
     */
    public Double getEtfMarketPcVol() {
        return etfMarketPcVol;
    }

    /**
     * ETF rows reading as extreme today, out of <code>etfCoverageCount</code>.
     */
    public Integer getEtfExtremeCount() {
        return etfExtremeCount;
    }

    /**
     * Full size of the ETF board, which stays the full number even on a truncated FREE response.
     */
    public Integer getEtfCoverageCount() {
        return etfCoverageCount;
    }

    /**
     * Full ETF board size on a FREE response, mirroring what the envelope's <code>totalCount</code>
     * does for stocks.
     */
    public Integer getEtfTotalCount() {
        return etfTotalCount;
    }

    /**
     * When this board was built, Unix epoch seconds (UTC). Pair it with <code>asOf</code>.
     */
    public Long getBuiltAt() {
        return builtAt;
    }

    /**
     * The rule the stock <code>highlights</code> were chosen by, <code>"ex0dte-v1"</code>. Absent when
     * that list was built before the rule existed.
     */
    public String getHighlightPolicy() {
        return highlightPolicy;
    }

    /**
     * The same for <code>etfHighlights</code>.
     */
    public String getEtfHighlightPolicy() {
        return etfHighlightPolicy;
    }

    /**
     * Stocks on today's intraday board with at least one unusual contract so far. Stock board only.
     */
    public Integer getIntradayActiveCount() {
        return intradayActiveCount;
    }

    /**
     * Up to 25 of those tickers, most unusual for their own history first.
     */
    public List<String> getIntradayRanking() {
        return intradayRanking;
    }

    /**
     * Snapshot time of the intraday board <code>intradayActiveCount</code> and
     * <code>intradayRanking</code> were read from, Unix epoch seconds. Omitted with them.
     */
    public Long getIntradayAsOf() {
        return intradayAsOf;
    }

    /**
     * The same moment as <code>"HH:mm ET"</code>. Omitted with them.
     */
    public String getIntradayAsOfEt() {
        return intradayAsOfEt;
    }

    /**
     * Where the intraday board lives and who can open it.
     */
    public OptionsCapabilities getCapabilities() {
        return capabilities;
    }
}
