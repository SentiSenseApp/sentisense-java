package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class SearchEntitiesOptions {
    private String type;
    private Integer limit;

    /** Creates empty options: every parameter is optional. */
    public SearchEntitiesOptions() {
    }

    /**
     * Narrow to one entity type. An unrecognised value is rejected with a 400.
     *
     * @param type the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public SearchEntitiesOptions type(String type) {
        this.type = type;
        return this;
    }

    /**
     * Matches to return, 1 to 25. Omitted, the API applies its own default of 10.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public SearchEntitiesOptions limit(Integer limit) {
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
        QueryMaps.put(result, "type", this.type);
        QueryMaps.put(result, "limit", this.limit);
        return result;
    }
}
