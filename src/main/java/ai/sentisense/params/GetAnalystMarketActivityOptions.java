package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetAnalystMarketActivityOptions {
    private Integer lookbackDays;

    /** Creates empty options: every parameter is optional. */
    public GetAnalystMarketActivityOptions() {
    }

    /**
     * Days of history to return. Default 30.
     *
     * @param lookbackDays the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetAnalystMarketActivityOptions lookbackDays(Integer lookbackDays) {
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
