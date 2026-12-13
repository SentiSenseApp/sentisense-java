package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetStoriesOptions {
    private Integer limit;
    private Integer days;
    private Integer offset;
    private Integer filterHours;

    /** Creates empty options: every parameter is optional. */
    public GetStoriesOptions() {
    }

    /**
     * Sets the <code>limit</code> query parameter.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetStoriesOptions limit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * Accepted by the endpoint but ignored, so it does not narrow the window. Use
     * <code>filterHours</code> for the look-back, and pass <code>days * 24</code> if you are thinking
     * in days.
     *
     * @param days the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetStoriesOptions days(Integer days) {
        this.days = days;
        return this;
    }

    /**
     * Sets the <code>offset</code> query parameter.
     *
     * @param offset the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetStoriesOptions offset(Integer offset) {
        this.offset = offset;
        return this;
    }

    /**
     * Look-back window in hours, for example 48 for the last two days.
     *
     * @param filterHours the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetStoriesOptions filterHours(Integer filterHours) {
        this.filterHours = filterHours;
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
        QueryMaps.put(result, "days", this.days);
        QueryMaps.put(result, "offset", this.offset);
        QueryMaps.put(result, "filterHours", this.filterHours);
        return result;
    }
}
