package ai.sentisense;

import static ai.sentisense.Query.seg;

import ai.sentisense.models.Holder;
import ai.sentisense.models.HoldersHistory;
import ai.sentisense.models.HoldersResponse;
import ai.sentisense.models.InstitutionDetail;
import ai.sentisense.models.InstitutionHistory;
import ai.sentisense.models.InstitutionList;
import ai.sentisense.models.InstitutionListResponse;
import ai.sentisense.models.InstitutionalBondFlow;
import ai.sentisense.models.InstitutionalFlows;
import ai.sentisense.models.InstitutionalOptionFlow;
import ai.sentisense.models.PreviewResponse;
import ai.sentisense.models.Quarter;
import ai.sentisense.params.GetFlowsOptions;
import ai.sentisense.params.GetHoldersHistoryOptions;
import ai.sentisense.params.GetHoldersOptions;
import ai.sentisense.params.GetInstitutionDetailOptions;
import ai.sentisense.params.GetInstitutionHistoryOptions;
import ai.sentisense.params.ListInstitutionsOptions;
import java.util.List;
import java.util.Objects;

/** Institutional 13F holdings: quarters, flows, holders, activists, bonds, options and filers. */
public final class InstitutionalResource {
    private final HttpCore core;

    InstitutionalResource(HttpCore core) {
        this.core = core;
    }

    /**
     * Get available 13F reporting quarters, newest first.
     *
     * <p>The first entry is usually the quarter that is still filing, so pick by the flag rather than by
     * position: the <code>reportDate</code> of the first quarter whose <code>pending</code> is false.
     * Each row also carries <code>ownershipEligible</code> and <code>ownershipEligibleAt</code>.
     *
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<Quarter> getQuarters() {
        return core.get("/api/v1/institutional/quarters", null, Types.list(Quarter.class));
    }

    /**
     * Get aggregate institutional activity per ticker for a quarter.
     *
     * <p><code>reportDate</code> is optional: omit it to get the latest available quarter, which may be a
     * still-open one holding only early filers. The response then carries <code>reportDate</code> plus
     * <code>isPending</code> and filer coverage counts so a partial quarter is clearly labeled.
     *
     * @param reportDate the 13F quarter-end date, {@code "YYYY-MM-DD"}, or {@code null} for the latest quarter
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<InstitutionalFlows> getFlows(String reportDate, GetFlowsOptions options) {
        return core.get(
                "/api/v1/institutional/flows",
                Query.with(Query.of("reportDate", reportDate), options == null ? null : options.toQueryParams()),
                Types.preview(InstitutionalFlows.class));
    }

    /**
     * Same as {@link #getFlows(String, GetFlowsOptions)} with the server's defaults.
     *
     * @param reportDate the 13F quarter-end date, {@code "YYYY-MM-DD"}, or {@code null} for the latest quarter
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<InstitutionalFlows> getFlows(String reportDate) {
        return getFlows(reportDate, null);
    }

    /**
     * Same as {@link #getFlows(String, GetFlowsOptions)} for the latest quarter, with the server's defaults.
     *
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<InstitutionalFlows> getFlows() {
        return getFlows(null, null);
    }

    /**
     * Get institutional holders for a specific stock.
     *
     * <p><code>reportDate</code> is optional: omit it (or pass <code>null</code> ahead of
     * <code>options</code>) and the request carries no date, so the server serves this ticker's latest
     * settled quarter, echoes it in <code>data.reportDate</code> with <code>data.selection.mode</code>
     * set to <code>DEFAULT</code>, and reports any newer still-filing quarter separately in
     * <code>data.earlyFilers</code>.
     *
     * <p>Returns the preview envelope wrapping a <code>TickerHolders</code> object, so the rows are two
     * levels down: <code>getData().getHolders()</code>, alongside ticker-level totals like
     * <code>holderCount</code>. Free callers get a truncated <code>holders</code> array with
     * <code>isPreview: true</code>.
     *
     * <p>A widely held ticker returns thousands of rows: a megacap quarter is about 6,000 holders and 1.5
     * MB. Pass <code>limit</code> unless you really want all of them. Omitting <code>options</code>
     * sends the original unbounded request.
     *
     * <p><code>limit</code> is the switch for the whole option set. With it, the response also carries
     * <code>returnedCount</code>, <code>offset</code>, and a <code>notableChanges</code> summary, so
     * you can walk the list without re-counting it. Without it, <code>offset</code> /
     * <code>sortBy</code> / <code>sortDir</code> are ignored by the server and you get the full
     * unsorted list back with a 200.
     *
     * <p>The payload also says how its quarter was chosen (<code>selection</code>), reports a newer
     * still-filing quarter separately (<code>earlyFilersStatus</code>, <code>earlyFilers</code>),
     * lists well-known institutions matched against the full roster (<code>notableHolders</code>), and
     * summarizes the quarter-over-quarter comparison (<code>comparisonReportDate</code>,
     * <code>comparisonStatus</code>). Each holder row has its own <code>comparisonStatus</code>; only
     * <code>AVAILABLE</code> on that row supports its change figures.
     *
     * <p>Beside <code>data</code>, the envelope says how your ticker was resolved:
     * <code>requestedTicker</code>, <code>resolution</code> (<code>share_class</code> when, for
     * example, <code>GOOG</code> is answered with Alphabet's Class C roster rather than
     * <code>GOOGL</code>'s) and <code>storedTicker</code>. See <code>HoldersResponse</code>.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param reportDate the 13F quarter-end date, {@code "YYYY-MM-DD"}, or {@code null} for the latest quarter
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public HoldersResponse getHolders(String ticker, String reportDate, GetHoldersOptions options) {
        return core.get(
                "/api/v1/institutional/holders/" + seg(ticker),
                Query.with(Query.of("reportDate", reportDate), options == null ? null : options.toQueryParams()),
                HoldersResponse.class);
    }

    /**
     * Same as {@link #getHolders(String, String, GetHoldersOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param reportDate the 13F quarter-end date, {@code "YYYY-MM-DD"}, or {@code null} for the latest quarter
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public HoldersResponse getHolders(String ticker, String reportDate) {
        return getHolders(ticker, reportDate, null);
    }

    /**
     * Same as {@link #getHolders(String, String, GetHoldersOptions)} for the latest quarter, with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public HoldersResponse getHolders(String ticker) {
        return getHolders(ticker, null, null);
    }

    /**
     * Get a stock's institutional ownership quarter by quarter, newest first.
     *
     * <p>Returns the preview envelope wrapping a <code>HoldersHistory</code> object, so the rows are two
     * levels down: <code>getData().getQuarters()</code>. Each row carries the holder count, the share
     * of the class institutions held (<code>institutionalOwnershipPct</code>), and the quarter's net
     * shares bought or sold, dollar flow and position counts.
     *
     * <p>The newest quarter can still be filing (<code>status: "filing"</code>), in which case its
     * figures cover only the institutions that have filed so far. Quarters in which the security had
     * no holdings are omitted.
     *
     * <p>Free keys receive the newest four quarters with <code>isPreview: true</code> and
     * <code>totalCount</code> holding the number of quarters in the full window. PRO receives the
     * whole window without <code>totalCount</code>.
     *
     * <p>Share classes are answered separately (<code>GOOG</code> and <code>GOOGL</code>,
     * <code>BRK.A</code> and <code>BRK.B</code>).
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<HoldersHistory> getHoldersHistory(
            String ticker, GetHoldersHistoryOptions options) {
        return core.get(
                "/api/v1/institutional/holders/" + seg(ticker) + "/history",
                options == null ? null : options.toQueryParams(),
                Types.preview(HoldersHistory.class));
    }

    /**
     * Same as {@link #getHoldersHistory(String, GetHoldersHistoryOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<HoldersHistory> getHoldersHistory(String ticker) {
        return getHoldersHistory(ticker, null);
    }

    /**
     * Get activist investor positions (NEW or INCREASED).
     *
     * <p>Returns the preview envelope, so read the rows as <code>.data</code>.
     *
     * @param reportDate the 13F quarter-end date, {@code "YYYY-MM-DD"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<Holder>> getActivists(String reportDate) {
        Objects.requireNonNull(reportDate, "reportDate");
        return core.get(
                "/api/v1/institutional/activist",
                Query.of("reportDate", reportDate),
                Types.previewList(Holder.class));
    }

    /**
     * Get convertible bond positions from 13F filings for one quarter, one row per issuer, grouped by
     * the issuer's equity ticker.
     *
     * <p><code>reportDate</code> is the quarter end as an ISO date (e.g. <code>"2026-06-30"</code>); the
     * API requires it, so take one from <code>getQuarters()</code>. Returns the preview envelope, so
     * the rows are <code>.data</code>.
     *
     * <p>The list holds at most 50 rows: the issuers with the largest <code>totalValue</code>, largest
     * first, with no paging, so a quarter with more issuers stops at 50 and one with fewer returns
     * fewer. A PRO key receives the whole list, up to 50 rows. A FREE key receives the top three with
     * <code>isPreview: true</code> and <code>totalCount</code> holding the length of that capped list,
     * so <code>totalCount</code> never exceeds 50.
     *
     * <p>Each row's <code>bondTickers</code> is one comma-separated string, not an array.
     *
     * @param reportDate the 13F quarter-end date, {@code "YYYY-MM-DD"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<InstitutionalBondFlow>> getBondFlows(String reportDate) {
        Objects.requireNonNull(reportDate, "reportDate");
        return core.get(
                "/api/v1/institutional/bonds",
                Query.of("reportDate", reportDate),
                Types.previewList(InstitutionalBondFlow.class));
    }

    /**
     * Get the call and put positions institutions reported on Form 13F for one quarter, one row per
     * stock.
     *
     * <p>These are quarter-end 13F holdings, not options market activity: for options volume, open
     * interest and implied volatility, use <code>client.options</code> and
     * <code>stocks().getOptionsSummary()</code>.
     *
     * <p><code>reportDate</code> is the quarter end as an ISO date (e.g. <code>"2026-06-30"</code>); the
     * API requires it, so take one from <code>getQuarters()</code>. Returns the preview envelope, so
     * the rows are <code>.data</code>.
     *
     * <p>The list holds at most 50 rows: the stocks with the largest combined call and put value
     * (<code>callValue</code> plus <code>putValue</code>), largest first, with no paging, so a quarter
     * with more stocks stops at 50 and one with fewer returns fewer. A PRO key receives the whole
     * list, up to 50 rows. A FREE key receives the top three with <code>isPreview: true</code> and
     * <code>totalCount</code> holding the length of that capped list, so <code>totalCount</code> never
     * exceeds 50.
     *
     * @param reportDate the 13F quarter-end date, {@code "YYYY-MM-DD"}
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<List<InstitutionalOptionFlow>> getOptionFlows(String reportDate) {
        Objects.requireNonNull(reportDate, "reportDate");
        return core.get(
                "/api/v1/institutional/options",
                Query.of("reportDate", reportDate),
                Types.previewList(InstitutionalOptionFlow.class));
    }

    /**
     * Discover institutions: a paginated, AUM-ranked list of filers (slug + metadata) so you can find
     * what to query without knowing slugs upfront.
     *
     * <p>Each institution is rolled up by parent filer, so a multi-filer manager (e.g. Vanguard) appears
     * once with combined AUM. Summary only; use <code>getInstitutionDetail</code> for a filer's full
     * holdings.
     *
     * <p>Requires an API key but does not consume monthly quota (per-minute rate limits still apply).
     * Returns the unwrapped list payload.
     *
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public InstitutionList listInstitutions(ListInstitutionsOptions options) {
        InstitutionListResponse response = core.get(
                "/api/v1/institutional/institutions",
                options == null ? null : options.toQueryParams(),
                InstitutionListResponse.class);
        return response.getData();
    }

    /**
     * Same as {@link #listInstitutions(ListInstitutionsOptions)} with the server's defaults.
     *
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public InstitutionList listInstitutions() {
        return listInstitutions(null);
    }

    /**
     * Get the full profile, summary stats, and current-quarter holdings for a specific institutional
     * filer.
     *
     * <p>Resolved by URL slug (e.g. <code>Berkshire-Hathaway</code>) or numeric SEC CIK. Free users
     * receive the profile and top 10 holdings; PRO users receive the full holdings array. Returns 404
     * if the slug or CIK is unknown.
     *
     * <p>Returns the preview envelope wrapping an <code>InstitutionDetail</code>.
     * <code>getData().getPositionsHeld()</code> is the full portfolio count excluding SOLD_OUT
     * rows, even on a truncated holdings list.
     *
     * <p>When the filing compares with the preceding quarter (<code>comparisonStatus</code> is
     * <code>AVAILABLE</code>), the payload also carries <code>priorTotalValueUsd</code> and
     * <code>priorPositionsHeld</code>, and each holding carries <code>priorValueUsd</code>,
     * <code>priorPortfolioWeight</code> and <code>estimatedFlowUsd</code> (an estimate from two
     * quarter-end snapshots, not a reported trade). Each is absent when it does not apply.
     *
     * <p><code>options.limit</code> returns a sorted page of holdings and adds <code>returnedCount</code>
     * and <code>offset</code> to <code>data</code> and <code>totalCount</code> to the envelope;
     * <code>sortBy</code>, <code>sortDir</code>, <code>changeType</code>, <code>q</code> and
     * <code>minWeight</code> only take effect together with it (PRO only). <code>changeType</code>
     * also accepts <code>"HELD"</code>, every position still held whatever its change; values combine
     * as a union. With a filter set, <code>data.matchTotals</code> sums every matching holding, not
     * just the page. Calling without <code>options</code> is unchanged.
     *
     * @param slugOrCik the institution's slug or SEC CIK
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<InstitutionDetail> getInstitutionDetail(
            String slugOrCik, GetInstitutionDetailOptions options) {
        return core.get(
                "/api/v1/institutional/institution/" + seg(slugOrCik),
                options == null ? null : options.toQueryParams(),
                Types.preview(InstitutionDetail.class));
    }

    /**
     * Same as {@link #getInstitutionDetail(String, GetInstitutionDetailOptions)} with the server's defaults.
     *
     * @param slugOrCik the institution's slug or SEC CIK
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<InstitutionDetail> getInstitutionDetail(String slugOrCik) {
        return getInstitutionDetail(slugOrCik, null);
    }

    /**
     * Get an institution's 13F book filing by filing, newest first.
     *
     * <p>Returns the preview envelope wrapping an <code>InstitutionHistory</code>, so the rows are two
     * levels down: <code>getData().getQuarters()</code>. Each row carries the filing's reported value,
     * positions held and top-10 concentration, and, when it compares with the quarter before
     * (<code>comparisonStatus: "AVAILABLE"</code>), the position counts and the estimated dollars
     * bought, trimmed and exited. Those comparison fields are absent otherwise, never zero. The flows
     * are estimates from two quarter-end snapshots, not reported cash flow. A 13F covers long
     * US-listed equity only.
     *
     * <p>Pass <code>tickers</code> to also get <code>data.positions</code>: each ticker maps to its
     * shares and value per filing, newest first. A filing in which the institution did not hold the
     * ticker is absent from its list. Free keys receive positions only for the institution's ten
     * largest holdings; other tickers are left out.
     *
     * <p>Free keys receive the newest four filings with <code>isPreview: true</code> and
     * <code>totalCount</code> holding the number of filings in the requested window. The first request
     * for a large multi-filer institution can take a few seconds; when too many such computations run
     * at once the API answers 503 with a <code>Retry-After</code> header.
     *
     * @param slugOrCik the institution's slug or SEC CIK
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<InstitutionHistory> getInstitutionHistory(
            String slugOrCik, GetInstitutionHistoryOptions options) {
        return core.get(
                "/api/v1/institutional/institution/" + seg(slugOrCik) + "/history",
                options == null ? null : options.toQueryParams(),
                Types.preview(InstitutionHistory.class));
    }

    /**
     * Same as {@link #getInstitutionHistory(String, GetInstitutionHistoryOptions)} with the server's defaults.
     *
     * @param slugOrCik the institution's slug or SEC CIK
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<InstitutionHistory> getInstitutionHistory(String slugOrCik) {
        return getInstitutionHistory(slugOrCik, null);
    }
}
