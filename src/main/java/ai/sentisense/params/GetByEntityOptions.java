package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetByEntityOptions {
    private String source;
    private Integer days;
    private Integer hours;
    private Integer limit;

    /** Creates empty options: every parameter is optional. */
    public GetByEntityOptions() {
    }

    /**
     * Sets the <code>source</code> query parameter.
     *
     * @param source the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetByEntityOptions source(String source) {
        this.source = source;
        return this;
    }

    /**
     * Sets the <code>days</code> query parameter.
     *
     * @param days the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetByEntityOptions days(Integer days) {
        this.days = days;
        return this;
    }

    /**
     * Sets the <code>hours</code> query parameter.
     *
     * @param hours the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetByEntityOptions hours(Integer hours) {
        this.hours = hours;
        return this;
    }

    /**
     * Sets the <code>limit</code> query parameter.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetByEntityOptions limit(Integer limit) {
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
        QueryMaps.put(result, "source", this.source);
        QueryMaps.put(result, "days", this.days);
        QueryMaps.put(result, "hours", this.hours);
        QueryMaps.put(result, "limit", this.limit);
        return result;
    }
}
