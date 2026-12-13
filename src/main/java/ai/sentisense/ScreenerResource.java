package ai.sentisense;

import ai.sentisense.models.EtfScreenerExecuteResponse;
import ai.sentisense.models.ScreenerExecuteResponse;
import ai.sentisense.models.ScreenerFieldCatalog;
import ai.sentisense.models.ScreenerScreensResponse;
import ai.sentisense.params.ScreenerExecuteOptions;
import java.util.Objects;

/**
 * Screener: filter the tracked universe on the SentiSense Score, attention, analyst consensus,
 * technicals, price and end-of-day options readings in a single query. It is the one surface where
 * our own signals sit in the same <code>WHERE</code> clause as the market data, which is the
 * point: screening on analyst ratings alone is something a dozen free tools do, screening on
 * analyst ratings *where the Score disagrees* is not.
 *
 * <p>Every screen is a <code>ScreenerPlan</code>. Take one from <code>screens</code> or build your
 * own, then hand it to <code>run</code> or <code>runEtfs</code>.
 *
 * <p>Three field semantics are worth knowing before you write a filter, because guessing them wrong
 * produces a screen that looks fine and means nothing:
 *
 * <ul>
 * <li><b><code>ANALYST_RATING_MEAN</code> is inverted.</b> It is the vendor's 1-to-5 scale where
 * <code>1.0</code> is strong buy, so bullish is <code>LTE 2.5</code>, not <code>GTE</code>. Prefer
 * <code>ANALYST_BUY_RATIO_PCT</code>, which runs the intuitive direction.</li>
 * <li><b><code>MA_CROSS_STATE</code> is ordinal</b>, not a percentage: <code>1</code> golden cross
 * (50-day above 200-day), <code>-1</code> death cross, <code>0</code> neither. Use
 * <code>EQ</code>.</li>
 * <li><b><code>SENTIMENT_DIRECTION</code> is the sign of the 7-day SentiSense Score</b>
 * (<code>1</code> / <code>0</code> / <code>-1</code>) with a neutral band of plus-or-minus 5.
 * Despite the name it is not sentiment polarity, and <code>0</code> matches only an exact zero, so
 * it returns almost nothing.</li>
 * </ul>
 *
 * <p>The Score fields (<code>SENTI_SCORE_7D</code>, <code>SENTI_SCORE_1M</code>,
 * <code>SCORE_CHANGE_7D</code>) are the SentiSense Score, not polarity: unbounded, banded at 5 /
 * 13 / 23 either side of zero. Filter on those band edges, not on values like <code>0.5</code>,
 * which behave as "any positive score".
 *
 * <p>Nulls never match, in either direction: <code>RETURN_1Y &gt;= 0</code> and <code>RETURN_1Y &lt;
 * 0</code> do not partition the universe, because a stock listed four months ago is in neither
 * result. If a screen returns fewer rows than you expect, check coverage before you check your
 * thresholds.
 *
 * <p>Prices are 15-minute delayed quotes, refreshed at request time during the regular session from a
 * cache at most 5 minutes old; each stock row's <code>priceAsOf</code> (epoch milliseconds,
 * <code>null</code> when unknown) says when its price is from. Everything else on a row comes from
 * a snapshot rebuilt about every 20 minutes during the session, so this is not a quote feed. Use
 * <code>client.stocks().getQuote()</code> for one ticker's current quote.
 */
public final class ScreenerResource {
    private final HttpCore core;

    ScreenerResource(HttpCore core) {
        this.core = core;
    }

    /**
     * Every filterable field, with its unit, operators and description, for both universes.
     *
     * <p>Build a filter UI from this rather than hardcoding the list and you inherit new fields as they
     * ship. The ETF <code>STRING</code> fields (<code>ISSUER</code>, <code>ASSET_CLASS</code>,
     * <code>TRACKED_INDEX</code>) come back with their <code>values</code> populated from the live
     * universe, so pickers stay current without a redeploy.
     *
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public ScreenerFieldCatalog fields() {
        return core.get("/api/v1/screener/fields", null, ScreenerFieldCatalog.class);
    }

    /**
     * The curated screens shipped in the product, each with a runnable plan.
     *
     * <p>Each <code>plan</code> round-trips straight into <code>run</code> (or <code>runEtfs</code> when
     * <code>plan.universe === "ETF"</code>) with nothing to rebuild.
     *
     * <p>Their filters identify the field with <code>field</code> rather than <code>fieldName</code>.
     * Both keys are accepted on the way in, so read either when inspecting a plan you did not build
     * yourself.
     *
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public ScreenerScreensResponse screens() {
        return core.get("/api/v1/screener/screens", null, ScreenerScreensResponse.class);
    }

    /**
     * Run a screen against the stock universe.
     *
     * <p><code>tickers</code> is optional: omit it to screen the whole tracked universe, pass a list to
     * screen a watchlist. <code>limit</code> sits next to the plan rather than inside it, because a
     * plan is a stored object and paging is a transport concern; it defaults to 100 and caps at 500.
     *
     * <p>Read <code>matched</code> before you read <code>results</code>: it is the count before
     * <code>limit</code> was applied, so a <code>matched</code> above your <code>limit</code> means
     * you are holding the top slice under the plan's sort, not the whole answer.
     *
     * @param options the request parameters
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public ScreenerExecuteResponse run(ScreenerExecuteOptions options) {
        Objects.requireNonNull(options, "options");
        return core.post("/api/v1/screener/execute", options, ScreenerExecuteResponse.class);
    }

    /**
     * Run a screen against the ETF universe.
     *
     * <p>Same request shape as <code>run</code>, against a different field vocabulary: take the ETF names
     * from <code>fields().etf</code>. <code>IN</code> / <code>NOT_IN</code> take a <code>values</code>
     * array instead of <code>value</code> and are the operators for the string fields
     * (<code>ISSUER</code>, <code>ASSET_CLASS</code>, <code>TRACKED_INDEX</code>).
     *
     * <p><code>CONSTITUENTS_WEIGHTED_SENTISENSE</code> is the holdings-weighted SentiSense Score across
     * what the fund owns and is usually the one you want; <code>DIRECT_SENTISENSE</code> is the Score
     * from chatter about the fund ticker itself, which on a broad index fund is mostly macro noise.
     * <code>WEIGHT_COVERED_PCT</code> tells you how much of the fund's weight had constituent data
     * behind the weighted number.
     *
     * @param options the request parameters
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public EtfScreenerExecuteResponse runEtfs(ScreenerExecuteOptions options) {
        Objects.requireNonNull(options, "options");
        return core.post("/api/v1/screener/etfs/execute", options, EtfScreenerExecuteResponse.class);
    }
}
