package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Options for <code>stocks().getShortVolume()</code>.
 */
public final class GetShortVolumeOptions {
    private Integer limit;

    /** Creates empty options: every parameter is optional. */
    public GetShortVolumeOptions() {
    }

    /**
     * Trading days to return. Omitted, the API returns 90.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetShortVolumeOptions limit(Integer limit) {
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
