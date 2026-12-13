package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetAnalystCallsOptions {
    private Integer limit;
    private Integer offset;

    /** Creates empty options: every parameter is optional. */
    public GetAnalystCallsOptions() {
    }

    /**
     * Page size, 1 to 200. Omitted, the API applies its own default of 25.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetAnalystCallsOptions limit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * Rows to skip. Omitted, the API starts at 0.
     *
     * @param offset the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetAnalystCallsOptions offset(Integer offset) {
        this.offset = offset;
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
        QueryMaps.put(result, "offset", this.offset);
        return result;
    }
}
