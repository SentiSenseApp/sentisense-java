package ai.sentisense;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ai.sentisense.models.ApiObject;
import ai.sentisense.models.PreviewResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Conventions every response model keeps, checked over every class in the models package. */
class ModelConventionsTest {
    static List<Class<?>> modelClasses() throws URISyntaxException, ClassNotFoundException {
        URL dir = ApiObject.class.getResource("");
        File[] files = new File(dir.toURI()).listFiles((d, name) -> name.endsWith(".class"));
        List<Class<?>> out = new ArrayList<>();
        for (File f : files) {
            String name = f.getName().substring(0, f.getName().length() - ".class".length());
            out.add(Class.forName("ai.sentisense.models." + name.replace('/', '.')));
        }
        return out;
    }

    @Test
    void everyModelIsForwardCompatibleAndNullable() throws Exception {
        List<String> problems = new ArrayList<>();
        int models = 0;
        for (Class<?> c : modelClasses()) {
            if (!ApiObject.class.isAssignableFrom(c) || c == ApiObject.class) {
                continue;
            }
            models++;
            JsonIgnoreProperties ignore = c.getAnnotation(JsonIgnoreProperties.class);
            if (ignore == null || !ignore.ignoreUnknown()) {
                problems.add(c.getName() + " lacks @JsonIgnoreProperties(ignoreUnknown = true)");
            }
            for (Field f : c.getDeclaredFields()) {
                if (Modifier.isStatic(f.getModifiers())) {
                    continue;
                }
                if (f.getAnnotation(JsonProperty.class) == null) {
                    problems.add(c.getName() + "." + f.getName() + " has no @JsonProperty");
                }
                if (f.getType().isPrimitive()) {
                    problems.add(c.getName() + "." + f.getName() + " is primitive, so it cannot be absent");
                }
                if (f.getName().equals("data") && !PreviewResponse.class.isAssignableFrom(c)
                        && !c.getSimpleName().endsWith("Response") && !c.getSimpleName().equals("ChartData")) {
                    problems.add(c.getName() + ".data shadows the preview envelope's payload name");
                }
            }
        }
        assertTrue(models > 200, "found " + models + " models");
        assertEquals(List.of(), problems);
    }

    @Test
    void wireNamesAreCamelCase() throws Exception {
        List<String> problems = new ArrayList<>();
        for (Class<?> c : modelClasses()) {
            for (Field f : c.getDeclaredFields()) {
                JsonProperty p = f.getAnnotation(JsonProperty.class);
                if (p != null && (p.value().contains("_") || !Character.isLowerCase(p.value().charAt(0)))) {
                    problems.add(c.getName() + "." + p.value());
                }
            }
        }
        assertEquals(List.of(), problems);
    }
}
