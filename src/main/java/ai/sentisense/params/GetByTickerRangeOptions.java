package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Query parameters, set with the constructor and the chained setters below.
 */
public final class GetByTickerRangeOptions {
    private String startDate;
    private String endDate;
    private String source;
    private Integer limit;

    /**
     * Creates the options with the parameters the endpoint requires.
     *
     * @param startDate the <code>startDate</code> parameter
     * @param endDate the <code>endDate</code> parameter
     */
    public GetByTickerRangeOptions(String startDate, String endDate) {
        this.startDate = Objects.requireNonNull(startDate, "startDate");
        this.endDate = Objects.requireNonNull(endDate, "endDate");
    }

    /**
     * Sets the <code>startDate</code> query parameter.
     *
     * @param startDate the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetByTickerRangeOptions startDate(String startDate) {
        this.startDate = startDate;
        return this;
    }

    /**
     * Sets the <code>endDate</code> query parameter.
     *
     * @param endDate the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetByTickerRangeOptions endDate(String endDate) {
        this.endDate = endDate;
        return this;
    }

    /**
     * Sets the <code>source</code> query parameter.
     *
     * @param source the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetByTickerRangeOptions source(String source) {
        this.source = source;
        return this;
    }

    /**
     * Sets the <code>limit</code> query parameter.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetByTickerRangeOptions limit(Integer limit) {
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
        QueryMaps.put(result, "startDate", this.startDate);
        QueryMaps.put(result, "endDate", this.endDate);
        QueryMaps.put(result, "source", this.source);
        QueryMaps.put(result, "limit", this.limit);
        return result;
    }
}
