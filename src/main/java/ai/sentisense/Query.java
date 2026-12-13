package ai.sentisense;

import java.util.LinkedHashMap;
import java.util.Map;

/** Builds query maps; null values are dropped when the URL is built. */
final class Query {
    private Query() {}

    static Map<String, Object> of(Object... keyValues) {
        Map<String, Object> out = new LinkedHashMap<>();
        for (int i = 0; i + 1 < keyValues.length; i += 2) {
            out.put((String) keyValues[i], keyValues[i + 1]);
        }
        return out;
    }

    static Map<String, Object> with(Map<String, Object> base, Map<String, Object> more) {
        if (more != null) {
            base.putAll(more);
        }
        return base;
    }

    static String seg(String value) {
        return HttpCore.encodeSegment(value);
    }
}
