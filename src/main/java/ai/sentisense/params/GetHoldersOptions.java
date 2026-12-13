package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Paging and sort options for <code>institutional.getHolders</code>.
 *
 * <p><code>limit</code> is the switch for the whole set: sent on its own it pages, and it is also
 * what turns on <code>offset</code>, <code>sortBy</code>, <code>sortDir</code>, and the
 * <code>returnedCount</code> / <code>offset</code> / <code>notableChanges</code> fields on the
 * response. Send any of the others without <code>limit</code> and the server ignores them and
 * returns the full unsorted list, silently, with a 200.
 */
public final class GetHoldersOptions {
    private Integer limit;
    private Integer offset;
    private String sortBy;
    private String sortDir;

    /** Creates empty options: every parameter is optional. */
    public GetHoldersOptions() {
    }

    /**
     * Maximum holder rows to return. Must be &gt;= 1; values above 1000 are capped server-side. Omit
     * to get the full, unbounded holder list.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetHoldersOptions limit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * Row offset to start from. Server default is 0. Requires <code>limit</code>.
     *
     * @param offset the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetHoldersOptions offset(Integer offset) {
        this.offset = offset;
        return this;
    }

    /**
     * Sort field. Server default is <code>"shares"</code>. Requires <code>limit</code>.
     *
     * @param sortBy the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetHoldersOptions sortBy(String sortBy) {
        this.sortBy = sortBy;
        return this;
    }

    /**
     * Sort direction. Server default is <code>"desc"</code>. Requires <code>limit</code>.
     *
     * @param sortDir the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetHoldersOptions sortDir(String sortDir) {
        this.sortDir = sortDir;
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
        QueryMaps.put(result, "sortBy", this.sortBy);
        QueryMaps.put(result, "sortDir", this.sortDir);
        return result;
    }
}
