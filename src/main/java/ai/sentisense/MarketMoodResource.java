package ai.sentisense;

import ai.sentisense.models.MarketMood;
import ai.sentisense.models.SentimentBreadth;
import ai.sentisense.models.SentimentSectors;
import ai.sentisense.params.MarketMoodOptions;

/**
 * Market Mood and the market-wide sentiment rollups.
 *
 * <p>Market Mood is also reachable through {@code indexes()}, which serves it in the shared index
 * envelope. Use this resource for the phase band, weekly change, per-signal breakdown and
 * per-sector map; use {@code indexes()} when you want every index to answer the same shape. Both
 * report the same headline number.
 */
public final class MarketMoodResource {
    private final HttpCore core;

    MarketMoodResource(HttpCore core) {
        this.core = core;
    }

    /**
     * Get market mood data (scores, history, sectors).
     *
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public MarketMood get(MarketMoodOptions options) {
        return core.get(
                "/api/v2/market-mood",
                options == null ? null : options.toQueryParams(),
                MarketMood.class);
    }

    /**
     * Same as {@link #get(MarketMoodOptions)} with the server's defaults.
     *
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public MarketMood get() {
        return get(null);
    }

    /**
     * Get the per-sector sentiment rollup: the 11 GICS sectors, each measured against the market's own
     * news-and-social tone.
     *
     * <p>Compare sectors on <code>consensusVsMarket</code>, the gap between a sector's
     * bullish-versus-bearish mention balance and the market's. Available on every tier with the same
     * response; each call counts against the monthly quota. It is a daily precomputed snapshot, so
     * <code>generatedAt</code> (epoch seconds) is its freshness.
     *
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public SentimentSectors getSentimentSectors() {
        return core.get("/api/v1/sentiment/sectors", null, SentimentSectors.class);
    }

    /**
     * Get market-wide sentiment breadth: each day's share of the covered US stocks leaning bullish,
     * neutral or bearish, the tone analogue of an advance/decline line.
     *
     * <p><code>series</code> runs oldest to newest, and <code>latest</code> is the newest entry of
     * <code>series</code>. Available on every tier with the same response; each call counts against
     * the monthly quota. It is a daily precomputed snapshot, so <code>generatedAt</code> (epoch
     * seconds) is its freshness.
     *
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public SentimentBreadth getSentimentBreadth() {
        return core.get("/api/v1/sentiment/breadth", null, SentimentBreadth.class);
    }
}
