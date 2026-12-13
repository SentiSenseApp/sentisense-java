package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Options for <code>institutional.getHoldersHistory</code>.
 */
public final class GetHoldersHistoryOptions {
    private Integer quarters;

    /** Creates empty options: every parameter is optional. */
    public GetHoldersHistoryOptions() {
    }

    /**
     * How many of the newest quarters to cover. Server default is 12; values above 20 are capped
     * server-side, and values below 1 are rejected with a 400.
     *
     * @param quarters the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetHoldersHistoryOptions quarters(Integer quarters) {
        this.quarters = quarters;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "quarters", this.quarters);
        return result;
    }
}
