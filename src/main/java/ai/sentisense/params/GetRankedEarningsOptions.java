package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetRankedEarningsOptions {
    private Integer reportedDays;
    private Integer reportedLimit;
    private Integer upcomingDays;
    private Integer upcomingLimit;

    /** Creates empty options: every parameter is optional. */
    public GetRankedEarningsOptions() {
    }

    /**
     * Reported look-back window, 1 to 31. Omitted, the API uses 14.
     *
     * @param reportedDays the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetRankedEarningsOptions reportedDays(Integer reportedDays) {
        this.reportedDays = reportedDays;
        return this;
    }

    /**
     * Maximum reported rows, 1 to 50. Omitted, the API uses 12.
     *
     * @param reportedLimit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetRankedEarningsOptions reportedLimit(Integer reportedLimit) {
        this.reportedLimit = reportedLimit;
        return this;
    }

    /**
     * Upcoming window, 1 to 31. Omitted, the API uses 7.
     *
     * @param upcomingDays the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetRankedEarningsOptions upcomingDays(Integer upcomingDays) {
        this.upcomingDays = upcomingDays;
        return this;
    }

    /**
     * Maximum upcoming rows, 1 to 50. Omitted, the API uses 12.
     *
     * @param upcomingLimit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetRankedEarningsOptions upcomingLimit(Integer upcomingLimit) {
        this.upcomingLimit = upcomingLimit;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "reportedDays", this.reportedDays);
        QueryMaps.put(result, "reportedLimit", this.reportedLimit);
        QueryMaps.put(result, "upcomingDays", this.upcomingDays);
        QueryMaps.put(result, "upcomingLimit", this.upcomingLimit);
        return result;
    }
}
