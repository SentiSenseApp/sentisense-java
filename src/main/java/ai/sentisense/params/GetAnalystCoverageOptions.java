package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetAnalystCoverageOptions {
    private Integer lookbackDays;

    /** Creates empty options: every parameter is optional. */
    public GetAnalystCoverageOptions() {
    }

    /**
     * Coverage window in days, 1 to 1825. Omitted, the API applies its own default of 365. Values
     * above the cap are clamped rather than rejected, and <code>data.windowDays</code> reports the
     * window actually applied.
     *
     * @param lookbackDays the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetAnalystCoverageOptions lookbackDays(Integer lookbackDays) {
        this.lookbackDays = lookbackDays;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "lookbackDays", this.lookbackDays);
        return result;
    }
}
