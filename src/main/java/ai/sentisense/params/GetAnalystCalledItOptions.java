package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetAnalystCalledItOptions {
    private Integer limit;

    /** Creates empty options: every parameter is optional. */
    public GetAnalystCalledItOptions() {
    }

    /**
     * Maximum moves, newest first. Default 10; minimum 1, maximum 50. The API rejects values below 1
     * and clamps values above 50.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetAnalystCalledItOptions limit(Integer limit) {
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
