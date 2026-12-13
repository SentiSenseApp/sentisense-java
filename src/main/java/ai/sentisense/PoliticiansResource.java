package ai.sentisense;

import static ai.sentisense.Query.seg;
import static ai.sentisense.StocksResource.upper;

import ai.sentisense.models.CongressTrade;
import ai.sentisense.models.PoliticianDetail;
import ai.sentisense.models.PoliticianDirectory;
import ai.sentisense.models.PoliticianDirectoryResponse;
import ai.sentisense.models.PoliticianSummary;
import ai.sentisense.models.PreviewResponse;
import ai.sentisense.params.GetPoliticianActivityOptions;
import ai.sentisense.params.GetPoliticianDirectoryOptions;
import ai.sentisense.params.GetPoliticianMemberOptions;
import ai.sentisense.params.GetPoliticiansOptions;
import java.util.List;

/** Congressional STOCK Act trades, the member directory and member profiles. */
public final class PoliticiansResource {
    private final HttpCore core;

    PoliticiansResource(HttpCore core) {
        this.core = core;
    }

    /**
     * Get recent congressional STOCK Act trading activity across all politicians.
     *
     * <p>PRO-gated. Free-tier users receive a preview (top 5 trades) with <code>isPreview: true</code> in
     * the response.
     *
     * <p>The feed is longer than one response: a default 90-day window is routinely well over a thousand
     * disclosures, and without <code>limit</code> the server sends the first 200 with no marker that
     * it stopped. <code>totalCount</code> on the envelope is the real size on every tier, so page with
     * <code>limit</code> and <code>offset</code> rather than reading <code>data.length</code> as the
     * total.
     *
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<CongressTrade>> getActivity(GetPoliticianActivityOptions options) {
        return core.get(
                "/api/v1/politicians/activity",
                options == null ? null : options.toQueryParams(),
                Types.previewList(CongressTrade.class));
    }

    /**
     * Same as {@link #getActivity(GetPoliticianActivityOptions)} with the server's defaults.
     *
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<CongressTrade>> getActivity() {
        return getActivity(null);
    }

    /**
     * Get congressional trades for a specific stock.
     *
     * <p>PRO-gated. Free users receive a preview of the top 3 trades.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<CongressTrade>> getFilings(String ticker, GetPoliticiansOptions options) {
        return core.get(
                "/api/v1/politicians/filings/" + seg(upper(ticker)),
                options == null ? null : options.toQueryParams(),
                Types.previewList(CongressTrade.class));
    }

    /**
     * Same as {@link #getFilings(String, GetPoliticiansOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<CongressTrade>> getFilings(String ticker) {
        return getFilings(ticker, null);
    }

    /**
     * Discover tracked members of Congress and the page slug identifying each, so you can find who to
     * query without knowing slugs upfront.
     *
     * <p>Summary only, no trade data; use <code>getMember</code> for a member's filings.
     *
     * <p>Unlike <code>getMembers</code>, this includes members who have <b>left Congress</b>, carrying
     * <code>former</code> and <code>servedUntil</code>. That roster lists who currently holds office,
     * so a former member is otherwise reachable only if you already know their slug.
     *
     * <p>Requires an API key but does not consume monthly quota (per-minute rate limits still apply), and
     * is not tier-gated. Returns the unwrapped list payload.
     *
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PoliticianDirectory getDirectory(GetPoliticianDirectoryOptions options) {
        PoliticianDirectoryResponse response = core.get(
                "/api/v1/politicians/directory",
                options == null ? null : options.toQueryParams(),
                PoliticianDirectoryResponse.class);
        return response.getData();
    }

    /**
     * Same as {@link #getDirectory(GetPoliticianDirectoryOptions)} with the server's defaults.
     *
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PoliticianDirectory getDirectory() {
        return getDirectory(null);
    }

    /**
     * Get all tracked politicians with trading summary statistics.
     *
     * <p>PRO-gated. Free users receive a preview of the top 5 members.
     *
     * <p>Serves only members currently in office. Use <code>getDirectory</code> to enumerate everyone
     * tracked, former members included.
     *
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<PoliticianSummary>> getMembers() {
        return core.get(
                "/api/v1/politicians/members", null, Types.previewList(PoliticianSummary.class));
    }

    /**
     * Get detailed profile for a single politician: summary, recent trades, top tickers.
     *
     * <p>PRO-gated. Free users receive a preview-wrapped response.
     *
     * <p><code>data.recentTrades</code> is one page of the member's history, not all of it. Most members
     * have a few dozen disclosures and arrive complete in the default page; a handful have thousands.
     * <code>totalCount</code> on the envelope is the size of the whole history on every tier, so page
     * with <code>limit</code> and <code>offset</code> rather than reading
     * <code>recentTrades.length</code> as the total. <code>data.profile</code> and
     * <code>data.topTickers</code> describe the whole history whatever page you ask for, so
     * <code>profile.totalTrades</code> does not shrink with a small <code>limit</code>.
     *
     * @param slug the slug that identifies the analyst or member
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<PoliticianDetail> getMember(String slug, GetPoliticianMemberOptions options) {
        return core.get(
                "/api/v1/politicians/member/" + seg(slug),
                options == null ? null : options.toQueryParams(),
                Types.preview(PoliticianDetail.class));
    }

    /**
     * Same as {@link #getMember(String, GetPoliticianMemberOptions)} with the server's defaults.
     *
     * @param slug the slug that identifies the analyst or member
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<PoliticianDetail> getMember(String slug) {
        return getMember(slug, null);
    }
}
