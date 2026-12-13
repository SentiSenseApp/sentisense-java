package ai.sentisense;

import static ai.sentisense.Query.seg;

import ai.sentisense.models.AISummary;
import ai.sentisense.models.ChartData;
import ai.sentisense.models.CompanyKpisData;
import ai.sentisense.models.EtfMembership;
import ai.sentisense.models.FloatInfo;
import ai.sentisense.models.Fundamentals;
import ai.sentisense.models.FundamentalsHistory;
import ai.sentisense.models.FundamentalsPe;
import ai.sentisense.models.FundamentalsPeriodsResponse;
import ai.sentisense.models.HistoricalRevenue;
import ai.sentisense.models.KpiCoverageResponse;
import ai.sentisense.models.KpiTypeEntry;
import ai.sentisense.models.MarketStatus;
import ai.sentisense.models.MetricsBreakdown;
import ai.sentisense.models.OptionsHistory;
import ai.sentisense.models.OptionsIntradayHistory;
import ai.sentisense.models.OptionsSummary;
import ai.sentisense.models.PreviewResponse;
import ai.sentisense.models.ShortInterest;
import ai.sentisense.models.ShortVolume;
import ai.sentisense.models.SimilarStock;
import ai.sentisense.models.StockDetail;
import ai.sentisense.models.StockEntity;
import ai.sentisense.models.StockGraph;
import ai.sentisense.models.StockImage;
import ai.sentisense.models.StockPrice;
import ai.sentisense.models.StockProfile;
import ai.sentisense.models.StockQuote;
import ai.sentisense.models.StockRatingResponse;
import ai.sentisense.models.StockSentiment;
import ai.sentisense.models.TtmFundamentals;
import ai.sentisense.params.GetAISummaryOptions;
import ai.sentisense.params.GetChartOptions;
import ai.sentisense.params.GetDescriptionsOptions;
import ai.sentisense.params.GetFundamentalsHistoryOptions;
import ai.sentisense.params.GetFundamentalsOptions;
import ai.sentisense.params.GetFundamentalsPeOptions;
import ai.sentisense.params.GetImagesOptions;
import ai.sentisense.params.GetMetricsBreakdownOptions;
import ai.sentisense.params.GetOptionsHistoryOptions;
import ai.sentisense.params.GetOptionsIntradayHistoryOptions;
import ai.sentisense.params.GetProfileOptions;
import ai.sentisense.params.GetShortInterestOptions;
import ai.sentisense.params.GetShortVolumeOptions;
import ai.sentisense.params.GetSimilarOptions;
import ai.sentisense.params.GetStockEtfsOptions;
import ai.sentisense.params.GetStockGraphOptions;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/** Stocks: prices, quotes, profiles, sentiment, charts, fundamentals, KPIs, options and the Rating. */
public final class StocksResource {
    private final HttpCore core;

    StocksResource(HttpCore core) {
        this.core = core;
    }

    /**
     * List all available ticker symbols.
     *
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<String> list() {
        return core.get("/api/v1/stocks", null, Types.list(String.class));
    }

    /**
     * List all stocks with company names, kbEntityId, urlSlug.
     *
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<StockDetail> listDetailed() {
        return withLegacyNames(core.getTree("/api/v1/stocks/detailed", null));
    }

    /**
     * Get popular ticker symbols.
     *
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<String> listPopular() {
        return core.get("/api/v1/stocks/popular", null, Types.list(String.class));
    }

    /**
     * Get popular stocks with details.
     *
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<StockDetail> listPopularDetailed() {
        return withLegacyNames(core.getTree("/api/v1/stocks/popular/detailed", null));
    }

    /**
     * Get real-time price for a single ticker.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public StockPrice getPrice(String ticker) {
        Objects.requireNonNull(ticker, "ticker");
        return core.get("/api/v1/stocks/price", Query.of("ticker", ticker), StockPrice.class);
    }

    /**
     * Get aggregate quote snapshot: live price, today OHLC, 52-week range, market cap, P/E, EPS TTM,
     * and dividend yield in a single call. All fields except <code>ticker</code> may be null when
     * upstream data is unavailable.
     *
     * <p>A fund ticker gets a normal quote without AUM or NAV, plus <code>seeInstead</code> pointing at
     * the fund quote when that covers it: call <code>etfs().quote()</code> for those fields.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public StockQuote getQuote(String ticker) {
        return core.get("/api/v1/stocks/" + seg(ticker) + "/quote", null, StockQuote.class);
    }

    /**
     * Get real-time prices for multiple tickers.
     *
     * @param tickers the symbols
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<StockPrice> getPrices(List<String> tickers) {
        Objects.requireNonNull(tickers, "tickers");
        return core.get(
                "/api/v1/stocks/prices",
                Query.of("tickers", String.join(",", tickers)),
                Types.list(StockPrice.class));
    }

    /**
     * Get batch company logo URLs.
     *
     * @param tickers the symbols
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded entries, keyed by ticker
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public Map<String, StockImage> getImages(List<String> tickers, GetImagesOptions options) {
        Objects.requireNonNull(tickers, "tickers");
        return core.get(
                "/api/v1/stocks/images",
                Query.with(
                        Query.of("tickers", String.join(",", tickers)),
                        options == null ? null : options.toQueryParams()),
                Types.map(StockImage.class));
    }

    /**
     * Same as {@link #getImages(List<String>, GetImagesOptions)} with the server's defaults.
     *
     * @param tickers the symbols
     * @return the decoded entries, keyed by ticker
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public Map<String, StockImage> getImages(List<String> tickers) {
        return getImages(tickers, null);
    }

    /**
     * Get company profiles with branding, market cap, sector.
     *
     * @param tickers the symbols
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded entries, keyed by ticker
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public Map<String, StockProfile> getDescriptions(
            List<String> tickers, GetDescriptionsOptions options) {
        Objects.requireNonNull(tickers, "tickers");
        return core.get(
                "/api/v1/stocks/descriptions",
                Query.with(
                        Query.of("tickers", String.join(",", tickers)),
                        options == null ? null : options.toQueryParams()),
                Types.map(StockProfile.class));
    }

    /**
     * Same as {@link #getDescriptions(List<String>, GetDescriptionsOptions)} with the server's defaults.
     *
     * @param tickers the symbols
     * @return the decoded entries, keyed by ticker
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public Map<String, StockProfile> getDescriptions(List<String> tickers) {
        return getDescriptions(tickers, null);
    }

    /**
     * Get peer/similar stocks.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<SimilarStock> getSimilar(String ticker, GetSimilarOptions options) {
        return core.get(
                "/api/v1/stocks/" + seg(ticker) + "/similar",
                options == null ? null : options.toQueryParams(),
                Types.list(SimilarStock.class));
    }

    /**
     * Same as {@link #getSimilar(String, GetSimilarOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<SimilarStock> getSimilar(String ticker) {
        return getSimilar(ticker, null);
    }

    /**
     * List the ETFs that hold a stock, heaviest weight first.
     *
     * <p>Returns a bare list (no preview envelope) on every tier, sorted by <code>weightPct</code>
     * descending, then <code>etfTicker</code> ascending. A ticker no tracked fund holds, or an unknown
     * ticker, returns an empty list rather than throwing. Only funds SentiSense tracks with a holdings
     * file are searched, and some funds' holdings are partial, so the list is not every fund in the
     * market. <code>ticker</code> is case-insensitive. Counts against the monthly quota like other
     * data endpoints.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<EtfMembership> getEtfs(String ticker, GetStockEtfsOptions options) {
        return core.get(
                "/api/v1/stocks/" + seg(ticker) + "/etfs",
                options == null ? null : options.toQueryParams(),
                Types.list(EtfMembership.class));
    }

    /**
     * Same as {@link #getEtfs(String, GetStockEtfsOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<EtfMembership> getEtfs(String ticker) {
        return getEtfs(ticker, null);
    }

    /**
     * Get company profile (CEO, sector, industry, market data).
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public StockProfile getProfile(String ticker, GetProfileOptions options) {
        return core.get(
                "/api/v1/stocks/" + seg(ticker) + "/profile",
                options == null ? null : options.toQueryParams(),
                StockProfile.class);
    }

    /**
     * Same as {@link #getProfile(String, GetProfileOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public StockProfile getProfile(String ticker) {
        return getProfile(ticker, null);
    }

    /**
     * Get the headline sentiment picture for a stock in one call.
     *
     * <p>Returns the SentiSense Score with its 30-day regime, mention volume and social dominance,
     * per-source tone in <code>bySource</code>, plus related tickers, story drivers, a narrative and
     * an FAQ. Available in full on every API-key tier.
     *
     * <p>Use <code>entityMetrics().getMetrics(ticker, "sentiment", ...)</code> instead when you need a
     * time series over a specific window rather than the headline read. Returns 404 for tickers with
     * no sentiment coverage.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<StockSentiment> getSentiment(String ticker) {
        return core.get(
                "/api/v1/stocks/" + seg(ticker) + "/sentiment", null,
                Types.preview(StockSentiment.class));
    }

    /**
     * Get related entities (people, products, partners).
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<StockEntity> getEntities(String ticker) {
        return core.get(
                "/api/v1/stocks/" + seg(ticker) + "/entities", null, Types.list(StockEntity.class));
    }

    /**
     * Get the company knowledge graph around a stock: the people, products, peers and other entities
     * linked to the company, and the typed relationships between them.
     *
     * <p>Every identifier in the response is a slug, the same handle the metric and document endpoints
     * take, so a node can be passed straight to them. <code>depth</code> is 1 (default) or 2,
     * <code>cap</code> limits the number of non-root nodes (1 to 200, default 75); the root is always
     * included in addition. Out-of-range values are rejected with a 400. A ticker with no graph
     * returns a <code>NotFoundException</code>.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public StockGraph getGraph(String ticker, GetStockGraphOptions options) {
        return core.get(
                "/api/v1/stocks/" + seg(upper(ticker)) + "/graph",
                options == null ? null : options.toQueryParams(),
                StockGraph.class);
    }

    /**
     * Same as {@link #getGraph(String, GetStockGraphOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public StockGraph getGraph(String ticker) {
        return getGraph(ticker, null);
    }

    /**
     * Get AI-generated stock analysis report. Requires PRO tier.
     *
     * <p><code>depth: "deep"</code> returns the full curated report and consumes one report view on
     * metered tiers; the default <code>"basic"</code> returns the one-paragraph summary.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public AISummary getAISummary(String ticker, GetAISummaryOptions options) {
        return core.get(
                "/api/v1/stocks/" + seg(ticker) + "/ai-summary",
                options == null ? null : options.toQueryParams(),
                AISummary.class);
    }

    /**
     * Same as {@link #getAISummary(String, GetAISummaryOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public AISummary getAISummary(String ticker) {
        return getAISummary(ticker, null);
    }

    /**
     * Get sentiment/mention metrics breakdown by entity.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param metricType the metric, such as {@code "sentiment"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public MetricsBreakdown getMetricsBreakdown(
            String ticker, String metricType, GetMetricsBreakdownOptions options) {
        return core.get(
                "/api/v1/stocks/" + seg(ticker) + "/metrics/" + seg(metricType) + "/breakdown",
                options == null ? null : options.toQueryParams(),
                MetricsBreakdown.class);
    }

    /**
     * Same as {@link #getMetricsBreakdown(String, String, GetMetricsBreakdownOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param metricType the metric, such as {@code "sentiment"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public MetricsBreakdown getMetricsBreakdown(String ticker, String metricType) {
        return getMetricsBreakdown(ticker, metricType, null);
    }

    /**
     * Get historical OHLCV chart data.
     *
     * <p>The API returns a bare list of points; this normalizes it to <code>{ ticker, timeframe, data
     * }</code>. <code>timeframe</code> echoes the requested value (defaulting to "1M", matching the
     * server default when omitted).
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public ChartData getChart(String ticker, GetChartOptions options) {
        Objects.requireNonNull(ticker, "ticker");
        Map<String, Object> params = Query.with(
                Query.of("ticker", ticker), options == null ? null : options.toQueryParams());
        // The API returns a bare array of points; this wraps it as {ticker, timeframe, data}, with
        // timeframe echoing the request ("1M", the server default, when omitted).
        JsonNode points = core.getTree("/api/v1/stocks/chart", params);
        Object timeframe = params.get("timeframe");
        ObjectNode chart = HttpCore.MAPPER.createObjectNode();
        chart.put("ticker", ticker);
        chart.put("timeframe", timeframe == null ? "1M" : timeframe.toString());
        chart.set("data", points);
        return core.convert(chart, Types.of(ChartData.class));
    }

    /**
     * Same as {@link #getChart(String, GetChartOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public ChartData getChart(String ticker) {
        return getChart(ticker, null);
    }

    /**
     * Get current market open/closed/pre-market/after-hours status.
     *
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public MarketStatus getMarketStatus() {
        return core.get("/api/v1/stocks/market-status", null, MarketStatus.class);
    }

    /**
     * Get financial statement data for one reporting period: income statement, balance sheet, and cash
     * flow, including <code>capitalExpenditure</code> and <code>freeCashFlow</code>.
     *
     * <p>Capital expenditure is signed as filed, so normally negative. See <code>Fundamentals</code> for
     * the free-cash-flow relationship and when it is <code>null</code>.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public Fundamentals getFundamentals(String ticker, GetFundamentalsOptions options) {
        Objects.requireNonNull(ticker, "ticker");
        return core.get(
                "/api/v1/stocks/fundamentals",
                Query.with(Query.of("ticker", ticker), options == null ? null : options.toQueryParams()),
                Fundamentals.class);
    }

    /**
     * Same as {@link #getFundamentals(String, GetFundamentalsOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public Fundamentals getFundamentals(String ticker) {
        return getFundamentals(ticker, null);
    }

    /**
     * Get up to 40 quarters or 20 years of full financial statements, newest first: the same period
     * object as <code>getFundamentals()</code>, with the trailing-twelve-month, price-ratio and market
     * fields null on every row. A ticker with no statements returns an empty <code>periods</code> and
     * a <code>reason</code> rather than throwing.
     *
     * <p>Periods served from an SEC-backed record carry the optional provenance fields
     * <code>source</code>, <code>sourceRef</code>, <code>secFiled</code> and <code>lineSources</code>;
     * see <code>Fundamentals</code>.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public FundamentalsHistory getFundamentalsHistory(
            String ticker, GetFundamentalsHistoryOptions options) {
        Objects.requireNonNull(ticker, "ticker");
        return core.get(
                "/api/v1/stocks/fundamentals/history",
                Query.with(Query.of("ticker", ticker), options == null ? null : options.toQueryParams()),
                FundamentalsHistory.class);
    }

    /**
     * Same as {@link #getFundamentalsHistory(String, GetFundamentalsHistoryOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public FundamentalsHistory getFundamentalsHistory(String ticker) {
        return getFundamentalsHistory(ticker, null);
    }

    /**
     * Get price-to-earnings for one stock: the trailing and forward P/E at the latest price, and the
     * trailing P/E over time.
     *
     * <p>Trailing P/E uses diluted GAAP EPS for the last twelve months, from the filings public before
     * each history date; forward P/E uses the analysts' mean EPS estimate for the next twelve months.
     * <code>forward.fy1</code> and <code>forward.fy2</code> are PRO: a free key gets them for the
     * sample companies only. A ticker with no statements resolves with an
     * <code>unavailableReason</code> on each block, not an error. The response carries no prices.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults (quarterly points over 5
     *     years)
     * @return the decoded response
     * @throws IllegalArgumentException when the options set <code>range</code> together with
     *     <code>from</code> or <code>to</code>; no request is sent
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public FundamentalsPe getFundamentalsPe(String ticker, GetFundamentalsPeOptions options) {
        Objects.requireNonNull(ticker, "ticker");
        return core.get(
                "/api/v1/stocks/fundamentals/pe",
                Query.with(Query.of("ticker", ticker), options == null ? null : options.toQueryParams()),
                FundamentalsPe.class);
    }

    /**
     * Same as {@link #getFundamentalsPe(String, GetFundamentalsPeOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public FundamentalsPe getFundamentalsPe(String ticker) {
        return getFundamentalsPe(ticker, null);
    }

    /**
     * Get available fiscal periods. The periods are in <code>periods</code>.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public FundamentalsPeriodsResponse getFundamentalsPeriods(String ticker) {
        Objects.requireNonNull(ticker, "ticker");
        return core.get(
                "/api/v1/stocks/fundamentals/periods",
                Query.of("ticker", ticker),
                FundamentalsPeriodsResponse.class);
    }

    /**
     * Get the trailing-twelve-month fundamentals snapshot: TTM ratios, a different shape from the
     * per-period statement data <code>getFundamentals()</code> returns.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public TtmFundamentals getCurrentFundamentals(String ticker) {
        Objects.requireNonNull(ticker, "ticker");
        return core.get(
                "/api/v1/stocks/fundamentals/current", Query.of("ticker", ticker), TtmFundamentals.class);
    }

    /**
     * Get the income-statement series: revenue, gross profit, operating income, net income and EPS
     * per fiscal period, recent periods only (roughly the last three to four years). For longer
     * history use {@link #getFundamentalsHistory(String, GetFundamentalsHistoryOptions)}.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public HistoricalRevenue getHistoricalRevenue(String ticker) {
        Objects.requireNonNull(ticker, "ticker");
        return core.get(
                "/api/v1/stocks/fundamentals/historical/revenue",
                Query.of("ticker", ticker),
                HistoricalRevenue.class);
    }

    /**
     * Get short interest history (FINRA), newest first: shares short, days to cover and average daily
     * volume per settlement date. <code>limit</code> defaults to 24 settlement dates.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public ShortInterest getShortInterest(String ticker, GetShortInterestOptions options) {
        Objects.requireNonNull(ticker, "ticker");
        return core.get(
                "/api/v1/stocks/short-interest",
                Query.with(Query.of("ticker", ticker), options == null ? null : options.toQueryParams()),
                ShortInterest.class);
    }

    /**
     * Same as {@link #getShortInterest(String, GetShortInterestOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public ShortInterest getShortInterest(String ticker) {
        return getShortInterest(ticker, null);
    }

    /**
     * Get float information.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public FloatInfo getFloat(String ticker) {
        Objects.requireNonNull(ticker, "ticker");
        return core.get("/api/v1/stocks/float", Query.of("ticker", ticker), FloatInfo.class);
    }

    /**
     * Get daily short volume, newest first: shares sold short against total volume on the reporting
     * venues. <code>limit</code> defaults to 90 trading days.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public ShortVolume getShortVolume(String ticker, GetShortVolumeOptions options) {
        Objects.requireNonNull(ticker, "ticker");
        return core.get(
                "/api/v1/stocks/short-volume",
                Query.with(Query.of("ticker", ticker), options == null ? null : options.toQueryParams()),
                ShortVolume.class);
    }

    /**
     * Same as {@link #getShortVolume(String, GetShortVolumeOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public ShortVolume getShortVolume(String ticker) {
        return getShortVolume(ticker, null);
    }

    /**
     * Get company-specific KPI time-series for a ticker. Returns curated GAAP and non-GAAP metrics
     * from earnings filings (e.g. iPhone unit sales, Tesla deliveries, AWS revenue).
     *
     * <p>Free users receive metadata only with an empty <code>kpis</code> list; PRO users receive the
     * full series. Returns 404 for tickers that do not yet have curated coverage.
     *
     * <p>Coverage today: near-complete for the S&amp;P 500 plus extended universe (900+ tickers). Use
     * <code>listKpiCoverage()</code> to enumerate.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<CompanyKpisData> getKpis(String ticker) {
        return core.get(
                "/api/v1/stocks/" + seg(upper(ticker)) + "/kpis", null,
                Types.preview(CompanyKpisData.class));
    }

    /**
     * List every ticker with curated KPI coverage. Returns <code>{count, tickers: [...]}</code> with
     * lightweight metadata (ticker, companyName, lastUpdated, kpiCount). Sorted alphabetically by
     * ticker.
     *
     * <p>Auth: API key required, but the call does NOT consume your monthly quota (rate-limit-per-minute
     * still applies).
     *
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public KpiCoverageResponse listKpiCoverage() {
        return core.get("/api/v1/stocks/with-kpis", null, KpiCoverageResponse.class);
    }

    /**
     * List the KPI metadata tuples available for a ticker (<code>id, name, category, chartType</code>)
     * without paying the cost of the full series payload. Mirrors the
     * <code>/api/v1/insights/stock/{ticker}/types</code> precedent.
     *
     * <p>Auth: API key required, no quota cost. 404 if the ticker has no curated KPIs.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<KpiTypeEntry> getKpiTypes(String ticker) {
        return core.get(
                "/api/v1/stocks/" + seg(upper(ticker)) + "/kpis/types", null,
                Types.list(KpiTypeEntry.class));
    }

    /**
     * Get the end-of-day options dossier for one stock or ETF: the session's aggregate, its percentile
     * context, the open-interest wall structure with max pain, and the contracts whose volume ran far
     * ahead of their open interest.
     *
     * <p>End of day, not live. <code>asOf</code> is the prior trading session and the data refreshes the
     * following morning, so this is positioning, not a quote feed.
     *
     * <p><b><code>data</code> is <code>null</code> for a ticker outside the covered universe</b>, which
     * is the most actively optioned US names plus the tracked ETFs, and for a covered ticker with no
     * snapshot yet. An unknown symbol behaves the same way rather than answering 404, so treat a null
     * as "no coverage", never as an error. A covered ticker still building its baseline returns its
     * raw readings with the percentiles omitted.
     *
     * <p>Percentiles compare a ticker to its own trailing history, never to another ticker, so an ETF's
     * readings are not comparable with a single stock's.
     *
     * <p>Tiering: a PRO key always receives the full dossier. A FREE key receives it for the first ten
     * calls each calendar month and a headline-only preview after that, with <code>isPreview</code>
     * true; calls that return a null <code>data</code> never spend that allowance. The headline
     * preview has no nested objects: its readings arrive flat as <code>data.ivRank1y</code>,
     * <code>data.atmIv</code>, <code>data.expectedMove1d</code>, <code>data.pcVol</code>,
     * <code>data.pcVolPctl1y</code> and <code>data.maxPain</code>. On a FREE key the envelope's
     * <code>dossierAllowance</code>, when available, says how many full dossiers are left this
     * calendar month and when the count resets.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<OptionsSummary> getOptionsSummary(String ticker) {
        return core.get(
                "/api/v1/stocks/" + seg(upper(ticker)) + "/options/summary", null,
                Types.preview(OptionsSummary.class));
    }

    /**
     * Get the daily options aggregates for one stock or ETF as a time series, oldest first. Use it to
     * chart how a reading has trended: implied volatility, put/call flow, skew.
     *
     * <p>Each element has the same shape as the dossier's <code>latest</code> aggregate, so a chart built
     * off <code>getOptionsSummary</code> reads this series without a second mapping.
     *
     * <p><b>A null payload is not how this one reports no coverage.</b> Unlike
     * <code>Stocks.getOptionsSummary</code>, an uncovered ticker, an unknown symbol and a covered
     * ticker with nothing stored yet all answer with a populated object whose <code>series</code> is
     * empty. Check the array's length, not the payload.
     *
     * <p>The window served is not always the window requested: an unrecognised value clamps to
     * <code>"1y"</code> rather than erroring, and a FREE key always receives <code>"1y"</code>. Read
     * <code>data.window</code> for what you actually got. <code>"5y"</code> means all stored history,
     * currently a little over two years, so it can answer with nearly the same series as
     * <code>"2y"</code>.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<OptionsHistory> getOptionsHistory(
            String ticker, GetOptionsHistoryOptions options) {
        return core.get(
                "/api/v1/stocks/" + seg(upper(ticker)) + "/options/history",
                options == null ? null : options.toQueryParams(),
                Types.preview(OptionsHistory.class));
    }

    /**
     * Same as {@link #getOptionsHistory(String, GetOptionsHistoryOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<OptionsHistory> getOptionsHistory(String ticker) {
        return getOptionsHistory(ticker, null);
    }

    /**
     * Get one stock's or ETF's intraday options series for one session: its numbers at every 15-minute
     * cycle of the intraday board, oldest cycle first.
     *
     * <p>Use it to test an intraday signal against what the board actually showed at each point in the
     * day, then compare it with the session's end-of-day row from
     * <code>Stocks.getOptionsHistory</code>. Each point carries call and put volume so far, the
     * put/call ratio, the unusual-contract count, the percentile of the largest qualifying contract
     * against the ticker's own year, and the ATM implied volatility. It never carries a contract
     * symbol, strike, price, premium, open interest or print size.
     *
     * <p><b>PRO only.</b> A FREE key receives the standard preview: <code>isPreview</code> true,
     * <code>previewReason</code> <code>"PRO_REQUIRED"</code>, an <code>upgrade</code> hint, and
     * <code>data: null</code>.
     *
     * <p><b>No data is an empty <code>series</code>, not a null payload.</b> A weekend, a holiday, a
     * session from before the history was kept, a ticker outside the board and an unknown symbol all
     * answer with <code>data.series</code> empty. <code>data.missingCycles</code> lists cycles with no
     * stored history (a cycle that published no board, or one whose history was lost), where the
     * ticker's numbers are unknown rather than zero. <code>data.cycles</code> counts the session's
     * stored cycles, so <code>series</code> can be shorter. A malformed or future <code>session</code>
     * throws an <code>ApiException</code> (status 400, code <code>invalid_session</code>). A 503 means
     * the stored series could not be read; it is retried like any other 503 and never answered with a
     * partial series.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<OptionsIntradayHistory> getOptionsIntradayHistory(
            String ticker, GetOptionsIntradayHistoryOptions options) {
        return core.get(
                "/api/v1/stocks/" + seg(upper(ticker)) + "/options/intraday-history",
                options == null ? null : options.toQueryParams(),
                Types.preview(OptionsIntradayHistory.class));
    }

    /**
     * Same as {@link #getOptionsIntradayHistory(String, GetOptionsIntradayHistoryOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<OptionsIntradayHistory> getOptionsIntradayHistory(String ticker) {
        return getOptionsIntradayHistory(ticker, null);
    }

    /**
     * Get the SentiSense Rating for one stock: where it ranks against the other stocks rated that day,
     * and the six dimensions the rank is blended from.
     *
     * <p>The Rating is a *relative*, automatically generated research signal, for informational and
     * educational purposes only. It ranks a stock against its cross-section; it is not financial,
     * investment or trading advice and it is not a recommendation about any security.
     * <code>disclaimer</code> carries the wording to display alongside a grade. Methodology:
     * https://sentisense.ai/methodology/#sentisense-rating
     *
     * <p><b>Two shapes, told apart by <code>rated</code>.</b> A graded stock decodes to
     * <code>StockRating</code> (<code>score</code>, <code>letter</code>, <code>percentile</code>,
     * <code>composite</code>, <code>ratedCount</code>, <code>methodologyVersion</code>); an ungraded
     * one to <code>StockNotRated</code> (<code>reason</code>, <code>dimensionsPresent</code>,
     * <code>presentDimensions</code>). Branch on <code>getRated()</code> or the subclass rather than
     * testing a field for <code>null</code>.
     *
     * <p><b>Having no grade is a normal 200, not a 404.</b> ETFs and tickers outside the swept universe
     * answer with <code>rated</code> false, and the composition still arrives so a card can render.
     * Only a ticker that resolves to nothing we track throws <code>NotFoundException</code>; a request
     * with no usable key throws <code>AuthenticationException</code>.
     *
     * <p><code>dimensions</code> always holds all six rows in a fixed order, including the ones with no
     * data, which arrive with <code>present</code> false and a <code>null</code> percentile. Read
     * <code>present</code> first and never read a missing percentile as zero.
     *
     * <p><b><code>score</code> and <code>percentile</code> are different numbers.</b>
     * <code>percentile</code> is the rank of the blended signals against the day's rated set, and
     * <code>score = percentile - (the sum of riskAdjustments[].points)</code>, floored at 10 when
     * fewer than five dimensions are available and at 0 otherwise. <code>letter</code> is the band
     * <code>score</code> falls in, at edges 90, 70, 30 and 10, while <code>bucketLetter</code> is the
     * band the percentile alone would fall in, so a difference between the two letters is exactly what
     * the conditions cost. <code>riskConditions</code> names the active ones,
     * <code>riskAdjustments</code> gives the points each cost (graded, up to 12 apiece), and
     * <code>penaltyPoints</code> is their sum. <code>letter</code> is served as stored, so read it
     * instead of computing your own bucket edges. The five fields arrive from the next API deploy
     * onward and are optional, so a response served before then still parses.
     *
     * <p>For the daily history of a stock's score, ask <code>client.entityMetrics.getMetrics</code> for
     * the <code>sentisense_rating</code> metric.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public StockRatingResponse getRating(String ticker) {
        return core.get("/api/v1/rating/" + seg(upper(ticker)), null, StockRatingResponse.class);
    }

    /**
     * Fills the legacy {@code name} from the fields the API actually sends: the detailed lists
     * return {@code simpleName} and {@code companyName} and have never sent {@code name}.
     */
    private List<StockDetail> withLegacyNames(JsonNode rows) {
        if (rows != null && rows.isArray()) {
            for (JsonNode row : rows) {
                if (row instanceof ObjectNode && !hasText(row.get("name"))) {
                    String name = hasText(row.get("simpleName"))
                            ? row.get("simpleName").asText()
                            : hasText(row.get("companyName")) ? row.get("companyName").asText() : "";
                    ((ObjectNode) row).put("name", name);
                }
            }
        }
        return core.convert(rows, Types.list(StockDetail.class));
    }

    private static boolean hasText(JsonNode node) {
        return node != null && node.isTextual() && !node.asText().isEmpty();
    }

    static String upper(String value) {
        return Objects.requireNonNull(value, "ticker").toUpperCase(Locale.ROOT);
    }
}
