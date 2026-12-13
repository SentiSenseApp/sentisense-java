package ai.sentisense;

import static ai.sentisense.Query.seg;
import static ai.sentisense.StocksResource.upper;

import ai.sentisense.models.AnalystAction;
import ai.sentisense.models.AnalystCall;
import ai.sentisense.models.AnalystCalledIt;
import ai.sentisense.models.AnalystConsensus;
import ai.sentisense.models.AnalystConsensusHistory;
import ai.sentisense.models.AnalystCoverage;
import ai.sentisense.models.AnalystEstimatesResponse;
import ai.sentisense.models.AnalystProfile;
import ai.sentisense.models.PreviewResponse;
import ai.sentisense.params.GetAnalystActionsOptions;
import ai.sentisense.params.GetAnalystCalledItOptions;
import ai.sentisense.params.GetAnalystCallsOptions;
import ai.sentisense.params.GetAnalystConsensusHistoryOptions;
import ai.sentisense.params.GetAnalystCoverageOptions;
import ai.sentisense.params.GetAnalystMarketActivityOptions;
import java.util.List;

/**
 * Wall Street analyst coverage: aggregate price targets, recommendation distribution, recent
 * upgrade/downgrade actions, and forward EPS estimates with earnings surprise history.
 *
 * <p>Free users receive the price target band (low/mean/high + analyst count + consensus label) in
 * full, it powers the public projection cone. The buy/hold/sell distribution counts and full
 * action/estimate history are PRO-only.
 */
public final class AnalystResource {
    private final HttpCore core;

    AnalystResource(HttpCore core) {
        this.core = core;
    }

    /**
     * Get the aggregate Wall Street consensus for a ticker. Returns 404 if no coverage exists.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<AnalystConsensus> consensus(String ticker) {
        return core.get(
                "/api/v1/analyst/" + seg(upper(ticker)) + "/consensus", null,
                Types.preview(AnalystConsensus.class));
    }

    /**
     * Get daily consensus observations, ordered by <code>snapshotDate</code> ascending. Each row
     * describes the target fields as observed on that date. When <code>countsObserved</code> is
     * <code>false</code>, the vendor panel did not come back that day and the distribution counts are
     * carried forward.
     *
     * <p>A PRO key receives the requested window. A FREE key receives the last 30 days;
     * <code>targetMedian</code>, <code>recommendationMean</code>, and the five distribution fields are
     * <code>null</code>. The envelope's <code>totalCount</code> still sizes the full requested window.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<AnalystConsensusHistory> consensusHistory(
            String ticker, GetAnalystConsensusHistoryOptions options) {
        return core.get(
                "/api/v1/analyst/" + seg(upper(ticker)) + "/consensus/history",
                options == null ? null : options.toQueryParams(),
                Types.preview(AnalystConsensusHistory.class));
    }

    /**
     * Same as {@link #consensusHistory(String, GetAnalystConsensusHistoryOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<AnalystConsensusHistory> consensusHistory(String ticker) {
        return consensusHistory(ticker, null);
    }

    /**
     * Get factual call history as recorded when a stock moved 20% or more over five sessions, newest
     * move first by <code>moveEndDate</code>.
     *
     * <p>PRO receives full moves and calls. FREE receives the newest move with up to five calls and all
     * move-level counts intact. The envelope's <code>totalCount</code> counts all available moves
     * before the limit. A known stock with no qualifying move returns an empty <code>moves</code>
     * array. Each call includes <code>analystName</code>: it is <code>null</code>, never absent, when
     * the publisher named nobody.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<AnalystCalledIt> calledIt(String ticker, GetAnalystCalledItOptions options) {
        return core.get(
                "/api/v1/analyst/" + seg(upper(ticker)) + "/called-it",
                options == null ? null : options.toQueryParams(),
                Types.preview(AnalystCalledIt.class));
    }

    /**
     * Same as {@link #calledIt(String, GetAnalystCalledItOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<AnalystCalledIt> calledIt(String ticker) {
        return calledIt(ticker, null);
    }

    /**
     * Get recent analyst upgrade/downgrade actions for a ticker, newest first. Free users receive the
     * 3 most recent.
     *
     * <p>Each row carries <code>priceTarget</code>, the target the firm stated with the action, and
     * <code>priorPriceTarget</code>, the target it moved from (PRO; <code>null</code> on free preview
     * rows, <code>null</code> when the firm stated none or kept its target unchanged).
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<AnalystAction>> actions(String ticker, GetAnalystActionsOptions options) {
        return core.get(
                "/api/v1/analyst/" + seg(upper(ticker)) + "/actions",
                options == null ? null : options.toQueryParams(),
                Types.previewList(AnalystAction.class));
    }

    /**
     * Same as {@link #actions(String, GetAnalystActionsOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<AnalystAction>> actions(String ticker) {
        return actions(ticker, null);
    }

    /**
     * Get forward EPS estimates and earnings surprise history for a ticker. Free users receive 1
     * estimate (current quarter) plus the 2 most recent surprises.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<AnalystEstimatesResponse> estimates(String ticker) {
        return core.get(
                "/api/v1/analyst/" + seg(upper(ticker)) + "/estimates", null,
                Types.preview(AnalystEstimatesResponse.class));
    }

    /**
     * Get market-wide recent analyst actions across all covered tickers, newest first. Free users
     * receive the 5 most recent.
     *
     * <p>Rows carry the same <code>priceTarget</code> and <code>priorPriceTarget</code> as
     * <code>actions</code> (PRO; <code>null</code> on free preview rows). This feed does not check for
     * stock splits, so for a stock that split inside the window, read its targets from
     * <code>actions</code>.
     *
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<AnalystAction>> marketActivity(GetAnalystMarketActivityOptions options) {
        return core.get(
                "/api/v1/analyst/activity",
                options == null ? null : options.toQueryParams(),
                Types.previewList(AnalystAction.class));
    }

    /**
     * Same as {@link #marketActivity(GetAnalystMarketActivityOptions)} with the server's defaults.
     *
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<AnalystAction>> marketActivity() {
        return marketActivity(null);
    }

    /**
     * Get who covers a ticker and what they most recently said, grouped by firm, most recently active
     * firm first.
     *
     * <p>This is the one-call answer to "who covers AMD and what do they say". Each row in
     * <code>data.coverage</code> is a firm, the individual analysts we can name on that firm's desk,
     * that firm's most recent price target note, and that firm's most recent rating action.
     *
     * <p>A PRO key receives every firm. A FREE key receives the 5 most recently active firms with every
     * response-level count intact, so the counts describe the full window even when the rows do not.
     *
     * <p>Two shapes to read rather than assume. <b>A firm can cover a stock without publishing a price
     * target</b>, because coverage means a note or a rating action in the window: that row carries
     * <code>noteCount: 0</code>, a <code>null</code> <code>latestNote</code> and a populated
     * <code>firmRating</code>, so read <code>noteCount</code> on the row instead of expecting a note.
     * And <b>not every note names its analyst</b>, at a rate that is a property of the publisher and
     * varies enormously by ticker, so a firm can appear with an empty <code>analysts</code> array and
     * a non-zero <code>noteCount</code>, and <code>latestNote.analyst</code> can be <code>null</code>.
     * Read <code>attributedNoteCount</code> and <code>unattributedNoteCount</code> off the response
     * you received rather than hardcoding a rate.
     *
     * <p><code>firmRating</code> belongs to the firm, not to a person: rating actions are published at
     * firm level with no individual attached.
     *
     * <p>Each named analyst carries the <code>slug</code> that addresses <code>profile</code> and
     * <code>calls</code>, so a coverage response is the natural entry point into a person.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<AnalystCoverage> coverage(String ticker, GetAnalystCoverageOptions options) {
        return core.get(
                "/api/v1/analyst/" + seg(upper(ticker)) + "/coverage",
                options == null ? null : options.toQueryParams(),
                Types.preview(AnalystCoverage.class));
    }

    /**
     * Same as {@link #coverage(String, GetAnalystCoverageOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<AnalystCoverage> coverage(String ticker) {
        return coverage(ticker, null);
    }

    /**
     * Get one analyst: the firms they have published under, the window of notes we hold at each, and
     * the tickers they cover. Throws <code>NotFoundException</code> when the slug matches no analyst.
     *
     * <p>A PRO key receives the full book. A FREE key receives the profile with
     * <code>data.coverage</code> truncated to the 5 most recently covered tickers, and the envelope's
     * <code>totalCount</code> reporting how many there are in full.
     *
     * <p><code>firstSeen</code> and <code>lastSeen</code> are observation windows, not employment dates:
     * they bound the notes we hold from that analyst at that firm. <code>mostRecentFirm</code> says
     * where they last published, not where they work today. Do not render either as a hire or
     * departure date.
     *
     * <p>This is call history, not a scorecard. There is no accuracy score, hit rate or ranking here, and
     * nothing in the response should be read as a rating of the person.
     *
     * @param slug the slug that identifies the analyst or member
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<AnalystProfile> profile(String slug) {
        return core.get(
                "/api/v1/analyst/people/" + seg(slug), null, Types.preview(AnalystProfile.class));
    }

    /**
     * Get one analyst's price target notes, newest first, paged. Throws <code>NotFoundException</code>
     * when the slug matches no analyst, which keeps "this analyst has published nothing we hold" (an
     * empty page) distinguishable from "this analyst does not exist".
     *
     * <p>Ordered by published date descending with the row id as the final tie-break, a total order, so
     * walking the history with <code>offset</code> never drops or repeats a row. That matters more
     * than it looks: a single roundup article carries several of one analyst's notes at an identical
     * timestamp.
     *
     * <p>A FREE key receives the first 25 rows as a complete response (<code>isPreview: false</code>);
     * asking for a larger <code>limit</code> or an <code>offset</code> past row 25 returns the free
     * in-allowance slice with <code>previewReason: "PRO_REQUIRED"</code>. A PRO key pages the whole
     * history. The envelope's <code>totalCount</code> is the analyst's whole attributed history rather
     * than the page size, so <code>offset + data.length &lt; totalCount</code> tells you another page
     * is available.
     *
     * <p>Dates are day granularity on purpose. Publisher timestamps are not comparable across sources, so
     * a time of day would advertise precision the data does not have.
     *
     * @param slug the slug that identifies the analyst or member
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<AnalystCall>> calls(String slug, GetAnalystCallsOptions options) {
        return core.get(
                "/api/v1/analyst/people/" + seg(slug) + "/calls",
                options == null ? null : options.toQueryParams(),
                Types.previewList(AnalystCall.class));
    }

    /**
     * Same as {@link #calls(String, GetAnalystCallsOptions)} with the server's defaults.
     *
     * @param slug the slug that identifies the analyst or member
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<AnalystCall>> calls(String slug) {
        return calls(slug, null);
    }
}
