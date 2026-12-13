package ai.sentisense;

import static ai.sentisense.Query.seg;
import static ai.sentisense.StocksResource.upper;

import ai.sentisense.models.ClusterBuy;
import ai.sentisense.models.InsiderActivityResponse;
import ai.sentisense.models.InsiderTrade;
import ai.sentisense.models.PreviewResponse;
import ai.sentisense.params.GetInsiderOptions;
import ai.sentisense.params.GetInsiderTradesOptions;
import java.util.List;

/** Insider trading from SEC Form 4 filings: market-wide activity, per-stock trades, cluster buys. */
public final class InsiderResource {
    private final HttpCore core;

    InsiderResource(HttpCore core) {
        this.core = core;
    }

    /**
     * Get market-wide insider activity: top buys and sells aggregated by ticker.
     *
     * <p>PRO-gated. Free-tier users receive a preview (top 5 per direction) with <code>isPreview:
     * true</code> in the response.
     *
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<InsiderActivityResponse> getActivity(GetInsiderOptions options) {
        return core.get(
                "/api/v1/insider/activity",
                options == null ? null : options.toQueryParams(),
                Types.preview(InsiderActivityResponse.class));
    }

    /**
     * Same as {@link #getActivity(GetInsiderOptions)} with the server's defaults.
     *
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<InsiderActivityResponse> getActivity() {
        return getActivity(null);
    }

    /**
     * Get individual insider transactions for a specific stock, newest first.
     *
     * <p>PRO-gated. Free users receive a preview of the top 5 transactions.
     *
     * <p>Pass <code>limit</code> for only the newest rows of the window: <code>totalCount</code> on the
     * envelope then holds the number of rows in the whole window, on every tier. The server caps
     * <code>limit</code> at 1000. Omit it for every row in the window.
     *
     * <p>Servers released before the week of 2026-11-23 ignore <code>limit</code> and return every row in
     * the window.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<InsiderTrade>> getTrades(String ticker, GetInsiderTradesOptions options) {
        return core.get(
                "/api/v1/insider/trades/" + seg(upper(ticker)),
                options == null ? null : options.toQueryParams(),
                Types.previewList(InsiderTrade.class));
    }

    /**
     * Same as {@link #getTrades(String, GetInsiderTradesOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<InsiderTrade>> getTrades(String ticker) {
        return getTrades(ticker, null);
    }

    /**
     * Get cluster buy signals: stocks where 3+ distinct insiders bought recently.
     *
     * <p>PRO-gated. Free users receive a preview of the top 3 signals.
     *
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<ClusterBuy>> getClusterBuys(GetInsiderOptions options) {
        return core.get(
                "/api/v1/insider/cluster-buys",
                options == null ? null : options.toQueryParams(),
                Types.previewList(ClusterBuy.class));
    }

    /**
     * Same as {@link #getClusterBuys(GetInsiderOptions)} with the server's defaults.
     *
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<ClusterBuy>> getClusterBuys() {
        return getClusterBuys(null);
    }
}
