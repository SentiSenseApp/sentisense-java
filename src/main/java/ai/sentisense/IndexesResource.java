package ai.sentisense;

import static ai.sentisense.Query.seg;

import ai.sentisense.models.IndexHistoryResponse;
import ai.sentisense.models.IndexListResponse;
import ai.sentisense.models.IndexSnapshot;

/**
 * Indexes: composite scalars tracked over time, each blending its own inputs into one number on a
 * stated scale. Every index answers on the same envelope, so you write one renderer and get every
 * current and future SentiSense index.
 *
 * <p>Two archetypes share that envelope. A <b>basket</b> index weight-averages tracked entities and
 * fills <code>constituents</code> / <code>basketSize</code> / <code>coverage</code> /
 * <code>totalMentions</code>; a <b>composite</b> index is built from signals instead and returns
 * <code>null</code> for all four by construction. See <code>IndexSnapshot</code>.
 *
 * <p>See also: IndexSnapshot
 */
public final class IndexesResource {
    private final HttpCore core;

    IndexesResource(HttpCore core) {
        this.core = core;
    }

    /**
     * List every index the platform publishes: id, display name, one-line description, the scale it
     * lives on, its access tier, and where its richest view lives.
     *
     * <p>Iterate this rather than hardcoding ids. Every <code>indexId</code> it advertises resolves on
     * <code>get</code> and <code>history</code>.
     *
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public IndexListResponse list() {
        return core.get("/api/v1/indexes", null, IndexListResponse.class);
    }

    /**
     * Latest reading for one index.
     *
     * <p>Check <code>constituents</code> for <code>null</code> before iterating: it is <code>null</code>
     * on a composite index like <code>market-mood</code>, which has no constituents by construction.
     * For Market Mood this is the narrowed view; the phase band, weekly change, per-signal breakdown
     * and per-sector map live on <code>client.marketMood().get()</code>, and both report the same
     * headline number.
     *
     * @param indexId the index id, as listed by {@link #list()}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public IndexSnapshot get(String indexId) {
        return core.get("/api/v1/indexes/" + seg(indexId), null, IndexSnapshot.class);
    }

    /**
     * Historical scalar series for one index, for charting.
     *
     * <p>Thin or low-coverage buckets are withheld, so the series can be shorter than <code>days</code>
     * and can contain gaps. Plot against each point's <code>date</code>.
     *
     * @param indexId the index id, as listed by {@link #list()}
     * @param days the history window in days, or {@code null} for the server default
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public IndexHistoryResponse history(String indexId, Integer days) {
        return core.get(
                "/api/v1/indexes/" + seg(indexId) + "/history",
                days == null ? null : Query.of("days", days),
                IndexHistoryResponse.class);
    }

    /**
     * Same as {@link #history(String, Integer)} with the server's default window.
     *
     * @param indexId the index id, as listed by {@link #list()}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public IndexHistoryResponse history(String indexId) {
        return history(indexId, null);
    }
}
