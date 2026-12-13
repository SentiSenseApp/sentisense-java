package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetBySourceOptions {
    private Integer days;
    private Integer hours;
    private Integer limit;
    private String sort;

    /** Creates empty options: every parameter is optional. */
    public GetBySourceOptions() {
    }

    /**
     * Sets the <code>days</code> query parameter.
     *
     * @param days the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetBySourceOptions days(Integer days) {
        this.days = days;
        return this;
    }

    /**
     * Sets the <code>hours</code> query parameter.
     *
     * @param hours the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetBySourceOptions hours(Integer hours) {
        this.hours = hours;
        return this;
    }

    /**
     * Sets the <code>limit</code> query parameter.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetBySourceOptions limit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * Result ordering. <code>latest</code> (default) returns newest first. <code>top</code> returns a
     * reliability-first ranking that surfaces recent content from high-authority publishers ahead of
     * low-authority floods.
     *
     * @param sort the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetBySourceOptions sort(String sort) {
        this.sort = sort;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "days", this.days);
        QueryMaps.put(result, "hours", this.hours);
        QueryMaps.put(result, "limit", this.limit);
        QueryMaps.put(result, "sort", this.sort);
        return result;
    }
}
