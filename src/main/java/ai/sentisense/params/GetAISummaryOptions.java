package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters for {@code stocks().getAISummary(...)}.
 */
public final class GetAISummaryOptions {
    private String depth;

    /** Creates empty options: every parameter is optional. */
    public GetAISummaryOptions() {
    }

    /**
     * Report depth: {@code "basic"} (the default, a one-paragraph summary) or {@code "deep"} (the
     * full curated report, which consumes one report view on metered tiers).
     *
     * @param depth the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetAISummaryOptions depth(String depth) {
        this.depth = depth;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> query = new LinkedHashMap<>();
        QueryMaps.put(query, "depth", depth);
        return query;
    }
}
