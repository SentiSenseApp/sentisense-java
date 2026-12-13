package ai.sentisense;

import ai.sentisense.models.PreviewResponse;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.util.List;
import java.util.Map;

/** Jackson types for decoding responses. */
final class Types {
    private Types() {}

    private static TypeFactory factory() {
        return HttpCore.types();
    }

    static JavaType of(Class<?> type) {
        return factory().constructType(type);
    }

    static JavaType list(Class<?> element) {
        return factory().constructCollectionType(List.class, element);
    }

    static JavaType map(Class<?> value) {
        return factory().constructMapType(Map.class, String.class, value);
    }

    static JavaType preview(Class<?> payload) {
        return preview(of(payload));
    }

    static JavaType preview(JavaType payload) {
        return factory().constructParametricType(PreviewResponse.class, payload);
    }

    static JavaType previewList(Class<?> element) {
        return preview(list(element));
    }

    static JavaType generic(Class<?> raw, Class<?>... args) {
        return factory().constructParametricType(raw, args);
    }
}
