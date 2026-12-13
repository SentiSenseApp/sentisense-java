package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetLatestInsightsOptions {
    private Integer limit;
    private String urgency;

    /** Creates empty options: every parameter is optional. */
    public GetLatestInsightsOptions() {
    }

    /**
     * Sets the <code>limit</code> query parameter.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetLatestInsightsOptions limit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * Sets the <code>urgency</code> query parameter.
     *
     * @param urgency the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetLatestInsightsOptions urgency(String urgency) {
        this.urgency = urgency;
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
        QueryMaps.put(result, "urgency", this.urgency);
        return result;
    }
}
