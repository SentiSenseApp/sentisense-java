package ai.sentisense;

import static ai.sentisense.Query.seg;

import ai.sentisense.models.EventCounts;
import ai.sentisense.models.HeadlineScores;
import ai.sentisense.models.PreviewResponse;
import ai.sentisense.params.NewsSignalsOptions;
import java.util.Map;

/**
 * News signals: daily counts of what our models read in news headlines, per stock or entity and
 * market-wide.
 *
 * <p>Event counts say what the day's headlines were about: our events model gives each headline
 * one event type, and seven categories group those types. Headline scores count the headlines our
 * decision models scored strongly for expressed uncertainty, promotional framing and resolution
 * stage. Both are counts per closed US Eastern day: no single headline's event type or score is
 * returned, and a headline score is not the SentiSense Score.
 *
 * <p>A PRO key receives the window asked for. A free key receives the last 7 closed days whatever
 * it asks for, with {@code getIsPreview()} true. Each call counts against the monthly quota.
 * API docs: <a href="https://sentisense.ai/docs/api/news-signals/">News Signals API</a>.
 */
public final class NewsSignalsResource {
    private final HttpCore core;

    NewsSignalsResource(HttpCore core) {
        this.core = core;
    }

    /**
     * Get daily news event counts for a stock or entity.
     *
     * <p>Per closed US Eastern day: the news headlines tagged to the entity, how many our events
     * model classified, how many report no event, and how many fall in each category (results,
     * product news, analyst actions, deals, legal, people, macro). <code>getCategories()</code>
     * lists each category with the story event types it groups. Today is never served, and a day
     * not counted yet is absent (<code>getAsOf()</code> is the newest day served).
     *
     * @param symbol a ticker (e.g. {@code "AAPL"}) or an entity slug
     * @param options the window, or {@code null} for the API's default of the last 30 closed days
     * @return the preview envelope over the counts
     * @throws SentiSenseException before any request when {@code symbol} is empty, whitespace only,
     *     {@code "."} or {@code ".."}; on an API error, a timeout or a network failure
     */
    public PreviewResponse<EventCounts> getEventCounts(String symbol, NewsSignalsOptions options) {
        return core.get(
                "/api/v2/metrics/entity/" + seg(symbol) + "/event-counts",
                window(options),
                Types.preview(EventCounts.class));
    }

    /**
     * Same as {@link #getEventCounts(String, NewsSignalsOptions)} with the API's default window.
     *
     * @param symbol a ticker (e.g. {@code "AAPL"}) or an entity slug
     * @return the preview envelope over the counts
     * @throws SentiSenseException on an invalid {@code symbol}, an API error, a timeout or a
     *     network failure
     */
    public PreviewResponse<EventCounts> getEventCounts(String symbol) {
        return getEventCounts(symbol, null);
    }

    /**
     * Get daily news event counts for the whole market: every news headline of the day, each
     * counted once, with <code>getEntity()</code> set to <code>"market"</code>. Same window,
     * response and free preview as {@link #getEventCounts(String, NewsSignalsOptions)}.
     *
     * @param options the window, or {@code null} for the API's default of the last 30 closed days
     * @return the preview envelope over the counts
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<EventCounts> getMarketEventCounts(NewsSignalsOptions options) {
        return core.get(
                "/api/v2/metrics/market/event-counts",
                window(options),
                Types.preview(EventCounts.class));
    }

    /**
     * Same as {@link #getMarketEventCounts(NewsSignalsOptions)} with the API's default window.
     *
     * @return the preview envelope over the counts
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<EventCounts> getMarketEventCounts() {
        return getMarketEventCounts(null);
    }

    /**
     * Get daily headline score counts for a stock or entity.
     *
     * <p>Per closed US Eastern day: how many of the entity's news headlines our decision models
     * scored, how many scored strongly on each score (<code>UNCERTAINTY</code>,
     * <code>PROMOTION</code>, <code>RESOLUTION</code>), and the count at each level.
     * <code>getScores()</code> defines each score: <code>strongFrom</code> on the 0 to 100 scale and
     * its levels. <code>strongHeadlines</code> counts a headline once however many of its scores
     * were strong.
     *
     * @param symbol a ticker (e.g. {@code "AAPL"}) or an entity slug
     * @param options the window, or {@code null} for the API's default of the last 30 closed days
     * @return the preview envelope over the counts
     * @throws SentiSenseException before any request when {@code symbol} is empty, whitespace only,
     *     {@code "."} or {@code ".."}; on an API error, a timeout or a network failure
     */
    public PreviewResponse<HeadlineScores> getHeadlineScores(String symbol, NewsSignalsOptions options) {
        return core.get(
                "/api/v2/metrics/entity/" + seg(symbol) + "/headline-scores",
                window(options),
                Types.preview(HeadlineScores.class));
    }

    /**
     * Same as {@link #getHeadlineScores(String, NewsSignalsOptions)} with the API's default window.
     *
     * @param symbol a ticker (e.g. {@code "AAPL"}) or an entity slug
     * @return the preview envelope over the counts
     * @throws SentiSenseException on an invalid {@code symbol}, an API error, a timeout or a
     *     network failure
     */
    public PreviewResponse<HeadlineScores> getHeadlineScores(String symbol) {
        return getHeadlineScores(symbol, null);
    }

    /**
     * Get daily headline score counts for the whole market: every news headline of the day, each
     * counted once, with <code>getEntity()</code> set to <code>"market"</code>. Same window,
     * response and free preview as {@link #getHeadlineScores(String, NewsSignalsOptions)}.
     *
     * @param options the window, or {@code null} for the API's default of the last 30 closed days
     * @return the preview envelope over the counts
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<HeadlineScores> getMarketHeadlineScores(NewsSignalsOptions options) {
        return core.get(
                "/api/v2/metrics/market/headline-scores",
                window(options),
                Types.preview(HeadlineScores.class));
    }

    /**
     * Same as {@link #getMarketHeadlineScores(NewsSignalsOptions)} with the API's default window.
     *
     * @return the preview envelope over the counts
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<HeadlineScores> getMarketHeadlineScores() {
        return getMarketHeadlineScores(null);
    }

    private static Map<String, Object> window(NewsSignalsOptions options) {
        return options == null ? null : options.toQueryParams();
    }
}
