package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetDescriptionsOptions {
    private Boolean forced;

    /** Creates empty options: every parameter is optional. */
    public GetDescriptionsOptions() {
    }

    /**
     * Sets the <code>forced</code> query parameter.
     *
     * @param forced the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetDescriptionsOptions forced(Boolean forced) {
        this.forced = forced;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "forced", this.forced);
        return result;
    }
}
