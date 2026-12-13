package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetPoliticianDirectoryOptions {
    private String q;
    private Integer limit;
    private Integer offset;

    /** Creates empty options: every parameter is optional. */
    public GetPoliticianDirectoryOptions() {
    }

    /**
     * Case-insensitive filter across display name, state and slug.
     *
     * @param q the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetPoliticianDirectoryOptions q(String q) {
        this.q = q;
        return this;
    }

    /**
     * Page size (default 50, max 200).
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetPoliticianDirectoryOptions limit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * Pagination offset (default 0).
     *
     * @param offset the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetPoliticianDirectoryOptions offset(Integer offset) {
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
        QueryMaps.put(result, "q", this.q);
        QueryMaps.put(result, "limit", this.limit);
        QueryMaps.put(result, "offset", this.offset);
        return result;
    }
}
