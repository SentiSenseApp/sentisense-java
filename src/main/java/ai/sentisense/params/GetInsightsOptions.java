package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Options for <code>Insights.stock()</code>.
 */
public final class GetInsightsOptions {
    private String urgency;
    private String insightType;

    /** Creates empty options: every parameter is optional. */
    public GetInsightsOptions() {
    }

    /**
     * Filter by urgency level: <code>"low"</code>, <code>"medium"</code>, or <code>"high"</code>.
     *
     * @param urgency the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetInsightsOptions urgency(String urgency) {
        this.urgency = urgency;
        return this;
    }

    /**
     * Filter by insight type (e.g., <code>"insider_buy_signal"</code>).
     *
     * @param insightType the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetInsightsOptions insightType(String insightType) {
        this.insightType = insightType;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "urgency", this.urgency);
        QueryMaps.put(result, "insightType", this.insightType);
        return result;
    }
}
