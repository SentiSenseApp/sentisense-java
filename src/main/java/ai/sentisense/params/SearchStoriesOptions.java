package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Query parameters, set with the constructor and the chained setters below.
 */
public final class SearchStoriesOptions {
    private String query;
    private Integer days;
    private Integer limit;

    /**
     * Creates the options with the parameters the endpoint requires.
     *
     * @param query free text, for example <code>fed decision</code> or <code>kb/company/1 guidance</code>. Explicit entity ids are read first, then entities recognised in the text, then the remaining words as keywords that must all appear in the story's own title or summary. A blank query is rejected with a 400.
     */
    public SearchStoriesOptions(String query) {
        this.query = Objects.requireNonNull(query, "query");
    }

    /**
     * Free text, for example <code>fed decision</code> or <code>kb/company/1 guidance</code>. Explicit
     * entity ids are read first, then entities recognised in the text, then the remaining words as
     * keywords that must all appear in the story's own title or summary. A blank query is rejected
     * with a 400.
     *
     * @param query the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public SearchStoriesOptions query(String query) {
        this.query = query;
        return this;
    }

    /**
     * Look-back window in days, 1 to 30, defaulting to 7. Stories older than 30 days are archived and
     * not searchable.
     *
     * @param days the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public SearchStoriesOptions days(Integer days) {
        this.days = days;
        return this;
    }

    /**
     * Maximum number of stories, defaulting to 20 and capped at 50.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public SearchStoriesOptions limit(Integer limit) {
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
        QueryMaps.put(result, "query", this.query);
        QueryMaps.put(result, "days", this.days);
        QueryMaps.put(result, "limit", this.limit);
        return result;
    }
}
