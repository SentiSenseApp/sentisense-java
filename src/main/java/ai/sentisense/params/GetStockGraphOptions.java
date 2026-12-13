package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Options for <code>stocks().getGraph()</code>.
 */
public final class GetStockGraphOptions {
    private Integer depth;
    private Integer cap;

    /** Creates empty options: every parameter is optional. */
    public GetStockGraphOptions() {
    }

    /**
     * Hops from the stock's own company node: <code>1</code> (default) or <code>2</code>.
     *
     * @param depth the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetStockGraphOptions depth(Integer depth) {
        this.depth = depth;
        return this;
    }

    /**
     * Maximum non-root nodes, 1 to 200 (default 75). The root is always included in addition.
     *
     * @param cap the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetStockGraphOptions cap(Integer cap) {
        this.cap = cap;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "depth", this.depth);
        QueryMaps.put(result, "cap", this.cap);
        return result;
    }
}
