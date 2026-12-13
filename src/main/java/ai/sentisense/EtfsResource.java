package ai.sentisense;

import static ai.sentisense.Query.seg;
import static ai.sentisense.StocksResource.upper;

import ai.sentisense.models.EtfAnalystAggregate;
import ai.sentisense.models.EtfHoldings;
import ai.sentisense.models.EtfInfo;
import ai.sentisense.models.EtfInsiderAggregate;
import ai.sentisense.models.EtfQuote;
import ai.sentisense.models.EtfSentimentAggregate;
import ai.sentisense.models.PreviewResponse;
import ai.sentisense.params.GetEtfInsiderAggregateOptions;
import java.util.List;

/**
 * ETF discovery, composition (holdings), and holdings-weighted aggregate views.
 *
 * <p>Funds aren't rated by analysts directly, don't have insiders of their own, and may not get many
 * direct news mentions, but the companies inside them do. The aggregate endpoints synthesize
 * fund-level views from each constituent's per-stock data, weighted by allocation, with a coverage
 * block so consumers see how much of the fund's AUM the underlying data covered.
 *
 * <p>Beta as of 2026-05-15: starting with a limited set of widely-traded funds.
 */
public final class EtfsResource {
    private final HttpCore core;

    EtfsResource(HttpCore core) {
        this.core = core;
    }

    /**
     * List every ETF tracked by SentiSense, sorted by ticker.
     *
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<EtfInfo> list() {
        return core.get("/api/v1/etfs", null, Types.list(EtfInfo.class));
    }

    /**
     * Get the quote snapshot for an ETF: price, day and 52-week range, volume, dividend yield, AUM,
     * expense ratio, NAV and inception date.
     *
     * <p>Fails with a 400 <code>ApiException</code> whose <code>code</code> is
     * <code>"ticker_is_not_etf"</code> when the symbol is a stock (use
     * <code>stocks().getQuote()</code> for those), and a <code>NotFoundException</code> when there is
     * no price data for the fund.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public EtfQuote quote(String ticker) {
        return core.get("/api/v1/etfs/" + seg(upper(ticker)) + "/quote", null, EtfQuote.class);
    }

    /**
     * Get the full holdings composition for an ETF, including per-holding weights and freshness
     * metadata. Returns 404 for unknown ETFs or commodity-only funds.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public EtfHoldings holdings(String ticker) {
        return core.get("/api/v1/etfs/" + seg(upper(ticker)) + "/holdings", null, EtfHoldings.class);
    }

    /**
     * Get the holdings-weighted analyst consensus for an ETF, including the top per-holding
     * contributors that drive the weighted upside.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<EtfAnalystAggregate> analystAggregate(String ticker) {
        return core.get(
                "/api/v1/etfs/" + seg(upper(ticker)) + "/aggregates/analyst", null,
                Types.preview(EtfAnalystAggregate.class));
    }

    /**
     * Get the holdings-weighted SEC Form 4 insider aggregate for an ETF over a configurable trailing
     * window, including per-holding <code>topContributors</code> with signed contribution to the
     * weighted headline.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<EtfInsiderAggregate> insiderAggregate(
            String ticker, GetEtfInsiderAggregateOptions options) {
        return core.get(
                "/api/v1/etfs/" + seg(upper(ticker)) + "/aggregates/insider",
                options == null ? null : options.toQueryParams(),
                Types.preview(EtfInsiderAggregate.class));
    }

    /**
     * Same as {@link #insiderAggregate(String, GetEtfInsiderAggregateOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<EtfInsiderAggregate> insiderAggregate(String ticker) {
        return insiderAggregate(ticker, null);
    }

    /**
     * Get two SentiSense Score readings side-by-side: <code>constituentsWeighted</code> (precomputed
     * daily weighted average across the fund's holdings) and <code>direct</code> (score from mentions
     * of the fund's own ticker). The two can diverge, and the gap is itself information.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<EtfSentimentAggregate> sentimentAggregate(String ticker) {
        return core.get(
                "/api/v1/etfs/" + seg(upper(ticker)) + "/aggregates/sentiment", null,
                Types.preview(EtfSentimentAggregate.class));
    }
}
