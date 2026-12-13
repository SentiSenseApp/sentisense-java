package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetEarningsSummariesOptions {
    private Integer limit;

    /** Creates empty options: every parameter is optional. */
    public GetEarningsSummariesOptions() {
    }

    /**
     * Max quarters returned, 1 to 40. Omitted, the API applies its own default of 12. A FREE key
     * receives one quarter whatever you pass.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetEarningsSummariesOptions limit(Integer limit) {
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
        QueryMaps.put(result, "limit", this.limit);
        return result;
    }
}
