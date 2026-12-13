package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Query parameters for {@code trackers().get(...)}. Each is optional and provider-specific;
 * other keys set with {@link #param(String, Object)} are passed through as query parameters.
 */
public final class TrackerGetParams {
    private final Map<String, Object> params = new LinkedHashMap<>();

    /** Creates empty parameters. */
    public TrackerGetParams() {
    }

    /**
     * Which universe a scoped tracker returns, e.g. {@code "nasdaq100"} for
     * {@code market-heatmap}. A value the tracker does not serve throws an {@code ApiException}
     * with code {@code "invalid_scope"}.
     *
     * @param scope the value to send, or {@code null} to leave it out
     * @return these parameters, for chaining
     */
    public TrackerGetParams scope(String scope) {
        return param("scope", scope);
    }

    /**
     * For the institution rankings: overrides the default filer-category filter. Pass
     * {@code ""} to open the universe across all categories.
     *
     * @param category the value to send, or {@code null} to leave it out
     * @return these parameters, for chaining
     */
    public TrackerGetParams category(String category) {
        return param("category", category);
    }

    /**
     * Narrows a tracker that declares {@code filters}, in the wire form
     * {@code "state:TX,category:local"}. An unknown key or value, or a filter on a tracker with
     * none, throws an {@code ApiException} with status 400 and code {@code "invalid_filter"}.
     *
     * @param filter the value to send, or {@code null} to leave it out
     * @return these parameters, for chaining
     */
    public TrackerGetParams filter(String filter) {
        return param("filter", filter);
    }

    /**
     * Same as {@link #filter(String)}, built from a map such as
     * {@code {state=TX, category=local}}, serialized as {@code key:value} pairs joined by commas
     * in the map's iteration order.
     *
     * @param filter the filter, or {@code null} to leave it out
     * @return these parameters, for chaining
     */
    public TrackerGetParams filter(Map<String, String> filter) {
        return param("filter", serializeFilter(filter));
    }

    /**
     * Any other query parameter the tracker accepts.
     *
     * @param key the parameter name
     * @param value a string, number or boolean; {@code null} removes the parameter
     * @return these parameters, for chaining
     */
    public TrackerGetParams param(String key, Object value) {
        if (value == null) {
            params.remove(key);
        } else {
            params.put(key, value);
        }
        return this;
    }

    /**
     * Serializes a tracker filter map to the wire form {@code key:value,key:value}.
     *
     * @param filter the filter
     * @return the wire string, or {@code null} for a null map
     */
    public static String serializeFilter(Map<String, String> filter) {
        if (filter == null) {
            return null;
        }
        StringBuilder out = new StringBuilder();
        for (Map.Entry<String, String> e : filter.entrySet()) {
            if (out.length() > 0) {
                out.append(',');
            }
            out.append(e.getKey()).append(':').append(e.getValue());
        }
        return out.toString();
    }

    /**
     * The query parameters these options send, in the order they were set.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        return new LinkedHashMap<>(params);
    }
}
