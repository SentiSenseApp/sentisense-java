package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response model <code>EarningsCalendarResponse</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarningsCalendarResponse extends ApiObject {
    @JsonProperty("earnings")
    private List<EarningsEvent> earnings;
    @JsonProperty("metadata")
    private CalendarMeta metadata;
    @JsonProperty("latestReported")
    private EarningsEvent latestReported;

    /**
     * The <code>earnings</code> field.
     */
    public List<EarningsEvent> getEarnings() {
        return earnings;
    }

    /**
     * The <code>metadata</code> field.
     */
    public CalendarMeta getMetadata() {
        return metadata;
    }

    /**
     * On a request with <code>ticker</code> only: the most recent qualifying report for that ticker on
     * or before today (US Eastern business date), independent of <code>earnings</code> and of the
     * <code>week</code>, <code>from</code>, <code>to</code>, <code>confirmed</code> and
     * <code>time</code> filters. A row dated today qualifies only once <code>actualEps</code> or
     * <code>actualRevenue</code> is in. Free and PRO get the same row. Absent when no row qualifies,
     * when the lookup is briefly unavailable, and on market-wide requests. Reports stay available
     * while they remain in the calendar snapshot, about 90 days.
     */
    public EarningsEvent getLatestReported() {
        return latestReported;
    }
}
