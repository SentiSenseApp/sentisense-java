package ai.sentisense;

import ai.sentisense.models.CalendarListResponse;
import ai.sentisense.models.EarningsCalendarResponse;
import ai.sentisense.models.PreviewResponse;
import ai.sentisense.params.GetEarningsCalendarOptions;

/** Calendars: the list of calendars the API serves, and upcoming earnings. */
public final class CalendarResource {
    private final HttpCore core;

    CalendarResource(HttpCore core) {
        this.core = core;
    }

    /**
     * List the calendars the API serves, with the path of each, so a client can find them without
     * hardcoding paths.
     *
     * <p>Every tier receives the same list, and the call does not count against the monthly quota; the
     * per-minute rate limit still applies.
     *
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public CalendarListResponse list() {
        return core.get("/api/v1/calendar", null, CalendarListResponse.class);
    }

    /**
     * Upcoming company earnings, sorted by date.
     *
     * <p>Key-required. A FREE key returns the current week (<code>isPreview: true</code>); a PRO key
     * returns the full forward window (about 60 days). Field richness is identical across tiers: the
     * gate is how far ahead you can see, not which columns you get. On a preview,
     * <code>totalCount</code> is the full-window event count.
     *
     * @param options optional parameters, or {@code null} for the defaults
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<EarningsCalendarResponse> getEarnings(GetEarningsCalendarOptions options) {
        return core.get(
                "/api/v1/calendar/earnings",
                options == null ? null : options.toQueryParams(),
                Types.preview(EarningsCalendarResponse.class));
    }

    /**
     * Same as {@link #getEarnings(GetEarningsCalendarOptions)} with the server's defaults.
     *
     * @return the response envelope; read the payload from {@code getData()}
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public PreviewResponse<EarningsCalendarResponse> getEarnings() {
        return getEarnings(null);
    }
}
