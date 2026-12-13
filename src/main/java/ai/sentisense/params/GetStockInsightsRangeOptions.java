package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Query parameters, set with the constructor and the chained setters below.
 */
public final class GetStockInsightsRangeOptions {
    private String startDate;
    private String endDate;
    private String urgency;
    private String insightType;

    /**
     * Creates the options with the parameters the endpoint requires.
     *
     * @param startDate the <code>startDate</code> parameter
     * @param endDate the <code>endDate</code> parameter
     */
    public GetStockInsightsRangeOptions(String startDate, String endDate) {
        this.startDate = Objects.requireNonNull(startDate, "startDate");
        this.endDate = Objects.requireNonNull(endDate, "endDate");
    }

    /**
     * Sets the <code>startDate</code> query parameter.
     *
     * @param startDate the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetStockInsightsRangeOptions startDate(String startDate) {
        this.startDate = startDate;
        return this;
    }

    /**
     * Sets the <code>endDate</code> query parameter.
     *
     * @param endDate the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetStockInsightsRangeOptions endDate(String endDate) {
        this.endDate = endDate;
        return this;
    }

    /**
     * Sets the <code>urgency</code> query parameter.
     *
     * @param urgency the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetStockInsightsRangeOptions urgency(String urgency) {
        this.urgency = urgency;
        return this;
    }

    /**
     * Sets the <code>insightType</code> query parameter.
     *
     * @param insightType the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetStockInsightsRangeOptions insightType(String insightType) {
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
        QueryMaps.put(result, "startDate", this.startDate);
        QueryMaps.put(result, "endDate", this.endDate);
        QueryMaps.put(result, "urgency", this.urgency);
        QueryMaps.put(result, "insightType", this.insightType);
        return result;
    }
}
