package ai.sentisense;

import static ai.sentisense.Query.seg;
import static ai.sentisense.StocksResource.upper;

import ai.sentisense.models.Insight;
import ai.sentisense.models.PreviewResponse;
import ai.sentisense.params.GetInsightsOptions;
import ai.sentisense.params.GetLatestInsightsOptions;
import ai.sentisense.params.GetStockInsightsRangeOptions;
import ai.sentisense.params.GetUserInsightsOptions;
import java.util.List;
import java.util.Objects;

/** AI-generated insights for stocks, the market and the signed-in user. */
public final class InsightsResource {
    private final HttpCore core;

    InsightsResource(HttpCore core) {
        this.core = core;
    }

    /**
     * Get AI-generated insights for a specific stock, sorted by urgency then confidence.
     *
     * <p>Returns the preview envelope: read the insights as <code>.data</code>. PRO callers get the full
     * list with <code>isPreview: false</code>; free callers get the top 3 with <code>isPreview:
     * true</code> and <code>totalCount</code> carrying the untruncated size.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<Insight>> stock(String ticker, GetInsightsOptions options) {
        return core.get(
                "/api/v1/insights/stock/" + seg(upper(ticker)),
                options == null ? null : options.toQueryParams(),
                Types.previewList(Insight.class));
    }

    /**
     * Same as {@link #stock(String, GetInsightsOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<Insight>> stock(String ticker) {
        return stock(ticker, null);
    }

    /**
     * Get AI insights for a stock within a date range.
     *
     * <p>Returns the preview envelope: read the insights as <code>.data</code>. Free callers receive the
     * top 3, PRO callers the full list. The server returns 400 if <code>startDate</code> is after
     * <code>endDate</code>.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options the request parameters
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<Insight>> stockRange(
            String ticker, GetStockInsightsRangeOptions options) {
        Objects.requireNonNull(options, "options");
        return core.get(
                "/api/v1/insights/stock/" + seg(upper(ticker)) + "/range",
                options.toQueryParams(),
                Types.previewList(Insight.class));
    }

    /**
     * Get AI-generated market-level insights, sorted by urgency then confidence.
     *
     * <p>Returns the preview envelope: read the insights as <code>.data</code>. PRO callers get the full
     * list with <code>isPreview: false</code>; free callers get the top 5 with <code>isPreview:
     * true</code> and <code>totalCount</code> carrying the untruncated size.
     *
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<Insight>> market() {
        return core.get("/api/v1/insights/market", null, Types.previewList(Insight.class));
    }

    /**
     * Get the latest AI insights across all tracked stocks, newest first.
     *
     * <p>Returns the preview envelope: read the insights as <code>.data</code>. Free callers receive the
     * top 5, PRO callers up to <code>limit</code> (clamped to 1-200).
     *
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<Insight>> latest(GetLatestInsightsOptions options) {
        return core.get(
                "/api/v1/insights/latest",
                options == null ? null : options.toQueryParams(),
                Types.previewList(Insight.class));
    }

    /**
     * Same as {@link #latest(GetLatestInsightsOptions)} with the server's defaults.
     *
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<Insight>> latest() {
        return latest(null);
    }

    /**
     * Get personalized insights for the authenticated user.
     *
     * <p>Biased toward the user's watchlist and portfolio when available; falls back to market-level
     * insights otherwise. API key authentication required. Returns the preview envelope: read the
     * insights as <code>.data</code>.
     *
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<Insight>> user(GetUserInsightsOptions options) {
        return core.get(
                "/api/v1/insights/user",
                options == null ? null : options.toQueryParams(),
                Types.previewList(Insight.class));
    }

    /**
     * Same as {@link #user(GetUserInsightsOptions)} with the server's defaults.
     *
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<Insight>> user() {
        return user(null);
    }

    /**
     * Get available insight types for a specific stock. API key required.
     *
     * <p>Returns an array of insight type strings (e.g., <code>["sentiment_shift",
     * "options_activity"]</code>).
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<String> types(String ticker) {
        return core.get(
                "/api/v1/insights/stock/" + seg(upper(ticker)) + "/types", null,
                Types.list(String.class));
    }
}
