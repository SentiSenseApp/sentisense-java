package ai.sentisense;

import static ai.sentisense.Query.seg;

import ai.sentisense.models.TrackerListResponse;
import ai.sentisense.models.TrackerSnapshotResponse;
import ai.sentisense.params.TrackerGetParams;

/**
 * Trackers: observational data products published as a standardized <code>TrackerSnapshot</code>
 * envelope. Every tracker (institution rankings, hedge-fund reported returns, social trackers,
 * market monitoring dashboards) returns the same shape, so consumers write one renderer per
 * <code>viewType</code> and get every current and future SentiSense tracker for free.
 *
 * <p>See also: TrackerSnapshot
 */
public final class TrackersResource {
    private final HttpCore core;

    TrackersResource(HttpCore core) {
        this.core = core;
    }

    /**
     * List every publicly-visible tracker: id, display name, category, one-line description, and the
     * methodology anchor to link out to.
     *
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public TrackerListResponse list() {
        return core.get("/api/v1/trackers", null, TrackerListResponse.class);
    }

    /**
     * Standardized snapshot envelope for one tracker.
     *
     * <p>Returns the envelope as-is: <code>{ isPreview, previewReason, totalCount?, data }</code>. When
     * <code>data.viewType === "table"</code> the rows live at <code>data.rows[]</code>; when
     * <code>"choropleth"</code> they live at <code>data.geo[]</code>; etc. Dispatch on
     * <code>viewType</code> in your renderer.
     *
     * @param trackerId the tracker id, as listed by {@link #list()}
     * @param params optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public TrackerSnapshotResponse get(String trackerId, TrackerGetParams params) {
        return core.get(
                "/api/v1/trackers/" + seg(trackerId),
                params == null ? null : params.toQueryParams(),
                TrackerSnapshotResponse.class);
    }

    /**
     * Same as {@link #get(String, TrackerGetParams)} with the server's defaults.
     *
     * @param trackerId the tracker id, as listed by {@link #list()}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public TrackerSnapshotResponse get(String trackerId) {
        return get(trackerId, null);
    }
}
