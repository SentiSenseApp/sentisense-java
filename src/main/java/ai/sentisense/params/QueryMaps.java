package ai.sentisense.params;

import java.util.Map;

/** Small helpers for building query maps. */
final class QueryMaps {
    private QueryMaps() {}

    /** Puts {@code value} under {@code key} unless it is {@code null}. */
    static void put(Map<String, Object> query, String key, Object value) {
        if (value != null) {
            query.put(key, value);
        }
    }

    /** Joins a list with commas, or returns {@code null} for a null or empty list. */
    static String join(Iterable<String> values) {
        if (values == null) {
            return null;
        }
        StringBuilder out = new StringBuilder();
        for (String v : values) {
            if (out.length() > 0) {
                out.append(',');
            }
            out.append(v);
        }
        return out.length() == 0 ? null : out.toString();
    }
}
