package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetRecentEarningsOptions {
    private Integer days;
    private Integer limit;

    /** Creates empty options: every parameter is optional. */
    public GetRecentEarningsOptions() {
    }

    /**
     * Look-back window in days, 1 to 31. Omitted, the API applies its own default of 7.
     *
     * @param days the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetRecentEarningsOptions days(Integer days) {
        this.days = days;
        return this;
    }

    /**
     * Max rows returned, 1 to 100. Omitted, the API applies its own default of 50.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetRecentEarningsOptions limit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "days", this.days);
        QueryMaps.put(result, "limit", this.limit);
        return result;
    }
}
