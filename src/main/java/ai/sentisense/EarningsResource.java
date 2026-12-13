package ai.sentisense;

import static ai.sentisense.Query.seg;
import static ai.sentisense.StocksResource.upper;

import ai.sentisense.models.EarningsReactionsResponse;
import ai.sentisense.models.EarningsStatistics;
import ai.sentisense.models.EarningsSummariesResponse;
import ai.sentisense.models.PreviewResponse;
import ai.sentisense.models.RankedEarnings;
import ai.sentisense.models.RecentEarningsEntry;
import ai.sentisense.params.GetEarningsStatisticsOptions;
import ai.sentisense.params.GetEarningsSummariesOptions;
import ai.sentisense.params.GetRankedEarningsOptions;
import ai.sentisense.params.GetRecentEarningsOptions;
import java.util.List;

/**
 * Earnings: what a company actually reported, after the fact.
 *
 * <p>A quarter's results arrive as a press release, a filing, and a call, none of which is a data
 * structure. <code>getSummaries</code> is the assembled version, one object per fiscal quarter,
 * and <code>getRecent</code> is the cross-ticker view of who reported lately. Pair them to drive a
 * post-earnings sweep: list the window, then pull each ticker's analysis report.
 *
 * <p>The forward-looking half of the family lives on <code>client.calendar().getEarnings()</code>,
 * which covers scheduled dates and consensus EPS rather than results.
 *
 * <p>See also: EarningsQuarter
 */
public final class EarningsResource {
    private final HttpCore core;

    EarningsResource(HttpCore core) {
        this.core = core;
    }

    /**
     * Per-quarter earnings analysis report for one ticker, newest first.
     *
     * <p>Each quarter carries the editorial headline, the KPI cards that matter for that company with
     * year-over-year deltas, the guidance language as management phrased it, and a summary of the
     * earnings call.
     *
     * <p>Branch on <code>isPreview</code>: a PRO key receives every hydrated quarter in full, a FREE key
     * receives the latest quarter shaped rather than truncated. <code>totalCount</code> on the
     * envelope counts indexed quarters on both tiers. The returned array can be shorter when a body is
     * unavailable or limit cuts it. Older responses may omit the count. <code>EarningsQuarter</code>
     * documents which fields each tier carries.
     *
     * <p>A quarter typically appears within 48 hours of the company reporting, and the call summary can
     * arrive after the press-release content for the same quarter, so read <code>generatedAt</code>
     * and <code>transcriptGeneratedAt</code> rather than assuming a fixed lag. A ticker with no stored
     * quarter answers with an empty <code>data</code> array, not a 404.
     *
     * <p>The envelope <code>ticker</code> names the listing the per-share figures are quoted for:
     * <code>"BRK.B"</code> for <code>BRK-A</code>, <code>"GOOGL"</code> for <code>GOOG</code>.
     *
     * <p>Use canonical ticker symbols: <code>GOOGL</code> (not <code>GOOG</code>), <code>BRK.B</code>
     * (not <code>BRK-B</code>).
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public EarningsSummariesResponse getSummaries(String ticker, GetEarningsSummariesOptions options) {
        return core.get(
                "/api/v1/stocks/" + seg(upper(ticker)) + "/earnings-summaries",
                options == null ? null : options.toQueryParams(),
                EarningsSummariesResponse.class);
    }

    /**
     * Same as {@link #getSummaries(String, GetEarningsSummariesOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public EarningsSummariesResponse getSummaries(String ticker) {
        return getSummaries(ticker, null);
    }

    /**
     * Which covered companies reported on or after <code>today - days</code>, newest first.
     *
     * <p>Every API key receives the full window it asks for, so <code>isPreview</code> is always
     * <code>false</code> here. The window is bounded by <code>reportDate</code>, so a quarter reported
     * inside it appears even when its call summary lands later, and an empty <code>data</code> array
     * means nobody in the covered set reported in that window.
     *
     * <p>This is the backward-looking feed; <code>client.calendar().getEarnings()</code> is the
     * forward-looking one.
     *
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<RecentEarningsEntry>> getRecent(GetRecentEarningsOptions options) {
        return core.get(
                "/api/v1/earnings/recent",
                options == null ? null : options.toQueryParams(),
                Types.previewList(RecentEarningsEntry.class));
    }

    /**
     * Same as {@link #getRecent(GetRecentEarningsOptions)} with the server's defaults.
     *
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<RecentEarningsEntry>> getRecent() {
        return getRecent(null);
    }

    /**
     * Measured price reactions to a ticker's last earnings reports, newest first.
     *
     * <p>Use this after <code>getRecent</code> when you need one company's realized post-report history.
     * <code>client.calendar().getEarnings()</code> is the forward-looking schedule instead. This
     * endpoint returns its payload directly, without a preview envelope, and every API key receives
     * the full series.
     *
     * <p><code>timing</code> is always present on each row and can be <code>null</code> when the reacting
     * session was inferred rather than observed.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public EarningsReactionsResponse getReactions(String ticker) {
        return core.get(
                "/api/v1/stocks/" + seg(upper(ticker)) + "/earnings/reactions", null,
                EarningsReactionsResponse.class);
    }

    /**
     * Market-wide earnings outcomes and realized reaction statistics.
     *
     * <p>Use this for aggregate beat, miss, inline, and post-report move rates. <code>getRecent</code>
     * returns individual recent reports, while <code>client.calendar().getEarnings()</code> covers
     * upcoming dates. The response uses the preview envelope, but every API key receives the full body
     * and <code>isPreview</code> is always <code>false</code>.
     *
     * <p><code>baseline</code> and <code>deviation</code> are omitted for long-span windows, and rates
     * can be <code>null</code> when their denominator is zero.
     *
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<EarningsStatistics> getStatistics(GetEarningsStatisticsOptions options) {
        return core.get(
                "/api/v1/earnings/statistics",
                options == null ? null : options.toQueryParams(),
                Types.preview(EarningsStatistics.class));
    }

    /**
     * Same as {@link #getStatistics(GetEarningsStatisticsOptions)} with the server's defaults.
     *
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<EarningsStatistics> getStatistics() {
        return getStatistics(null);
    }

    /**
     * Important recently reported and upcoming earnings in one ranking.
     *
     * <p>Use this to prioritize a cross-ticker sweep. Follow reported rows with <code>getReactions</code>
     * for realized history; use <code>getRecent</code> for an unranked recent feed or
     * <code>client.calendar().getEarnings()</code> for the broader forward schedule.
     *
     * <p>A PRO key receives the full ranking. A FREE key receives the first three rows in each section
     * with <code>totalInWindow</code> left intact. Optional row fields are omitted when null, so check
     * them before use.
     *
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<RankedEarnings> getRanked(GetRankedEarningsOptions options) {
        return core.get(
                "/api/v1/earnings/ranked",
                options == null ? null : options.toQueryParams(),
                Types.preview(RankedEarnings.class));
    }

    /**
     * Same as {@link #getRanked(GetRankedEarningsOptions)} with the server's defaults.
     *
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<RankedEarnings> getRanked() {
        return getRanked(null);
    }
}
