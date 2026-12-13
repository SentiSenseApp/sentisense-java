package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetUserInsightsOptions {
    private Integer limit;
    private String category;

    /** Creates empty options: every parameter is optional. */
    public GetUserInsightsOptions() {
    }

    /**
     * Sets the <code>limit</code> query parameter.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetUserInsightsOptions limit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * Sets the <code>category</code> query parameter.
     *
     * @param category the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetUserInsightsOptions category(String category) {
        this.category = category;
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
        QueryMaps.put(result, "category", this.category);
        return result;
    }
}
