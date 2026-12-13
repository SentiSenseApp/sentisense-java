package ai.sentisense;

import ai.sentisense.models.OptionsOverview;
import ai.sentisense.models.PreviewResponse;

/**
 * Market-wide options intelligence.
 *
 * <p>Per-ticker options live on <code>client.stocks</code> (<code>getOptionsSummary</code>,
 * <code>getOptionsHistory</code>), next to everything else keyed by a symbol. This resource holds
 * the surfaces that have no ticker at all, the same split the market-wide mood and screener
 * resources use.
 */
public final class OptionsResource {
    private final HttpCore core;

    OptionsResource(HttpCore core) {
        this.core = core;
    }

    /**
     * Get the market-wide options radar: where implied volatility, put/call flow and skew are unusual
     * today, ranked.
     *
     * <p>End of day, not live. <code>asOf</code> is the latest completed session and the build refreshes
     * the following morning, so this is positioning, not a quote feed.
     *
     * <p><b>The response carries two separately-ranked boards.</b> <code>data.rows</code> is the covered
     * stock universe and <code>data.etfRows</code> is the covered ETF universe. Do not merge them:
     * each row's readings are percentiles of that ticker's own trailing history, so a rank built
     * across both boards compares numbers measured against different baselines. The aggregates are
     * split the same way, with the <code>etf</code>-prefixed fields describing the ETF board alone.
     *
     * <p><code>data</code> is <code>null</code> before the first nightly build populates it, which is a
     * cold-start state rather than an error.
     *
     * <p>Tiering: a PRO key receives every row. A FREE key receives the top 25 rows of each board and the
     * top 3 session highlights of each board, plus every aggregate for both boards, with
     * <code>isPreview</code> true and the envelope's <code>totalCount</code> reporting the full stock
     * board; <code>data.etfTotalCount</code> does the same for the ETF board.
     *
     * <p>Drill into any row with <code>client.stocks().getOptionsSummary(ticker)</code> for its full
     * dossier, or <code>client.stocks().getOptionsHistory(ticker)</code> to chart how a reading has
     * trended.
     *
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<OptionsOverview> getOverview() {
        return core.get("/api/v1/options/overview", null, Types.preview(OptionsOverview.class));
    }
}
