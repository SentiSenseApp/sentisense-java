package ai.sentisense;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

import ai.sentisense.models.AnalystEarningsSurprise;
import ai.sentisense.models.AnalystEstimate;
import ai.sentisense.models.AnalystEstimatesResponse;
import ai.sentisense.models.EventCategory;
import ai.sentisense.models.EventCounts;
import ai.sentisense.models.EventCountsDay;
import ai.sentisense.models.HeadlineScore;
import ai.sentisense.models.HeadlineScoreCounts;
import ai.sentisense.models.HeadlineScoreLevel;
import ai.sentisense.models.HeadlineScores;
import ai.sentisense.models.HeadlineScoresDay;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

/**
 * Every field the API docs list is declared on the matching model, and every declared field is
 * documented. {@code fixtures/documented_fields.json} holds a copy of the field names in the docs'
 * response tables. When the docs gain a field, update the fixture, then declare it.
 */
class DocumentedFieldsTest {
    /** The model each documented table is declared by. */
    private static final Map<String, Map<String, Class<?>>> TYPE_FOR_TABLE = Map.of(
            "GET /api/v1/analyst/{ticker}/estimates", Map.of(
                    "data", AnalystEstimatesResponse.class,
                    "estimates[]", AnalystEstimate.class,
                    "surprises[]", AnalystEarningsSurprise.class),
            "GET /api/v2/metrics/entity/{entityId}/event-counts", Map.of(
                    "data", EventCounts.class,
                    "categories[]", EventCategory.class,
                    "days[]", EventCountsDay.class),
            "GET /api/v2/metrics/entity/{entityId}/headline-scores", Map.of(
                    "data", HeadlineScores.class,
                    "scores[]", HeadlineScore.class,
                    "levels[]", HeadlineScoreLevel.class,
                    "days[]", HeadlineScoresDay.class,
                    "days[].scores.<key>", HeadlineScoreCounts.class));

    /**
     * Documented fields not declared yet. Callers can still read them through
     * getAdditionalProperties(). Remove a name here when you declare it; the test fails until you do.
     */
    private static final Map<String, Map<String, List<String>>> NOT_YET_DECLARED = Map.of(
            "GET /api/v1/analyst/{ticker}/estimates", Map.of("surprises[]", List.of("surpriseFlag")));

    /** Wire names of the fields a model declares, its superclasses included. */
    static Set<String> declaredFields(Class<?> type) {
        Set<String> names = new TreeSet<>();
        for (Class<?> c = type; c != null && c != Object.class; c = c.getSuperclass()) {
            for (Field f : c.getDeclaredFields()) {
                JsonProperty p = f.getAnnotation(JsonProperty.class);
                if (p != null) {
                    names.add(p.value());
                }
            }
        }
        return names;
    }

    private static final class TableCase {
        final String endpoint;
        final String table;
        final List<String> documented;

        TableCase(String endpoint, String table, List<String> documented) {
            this.endpoint = endpoint;
            this.table = table;
            this.documented = documented;
        }
    }

    private static List<TableCase> cases() {
        JsonNode fixture = FixturesDecodeTest.fixture("documented_fields.json");
        List<TableCase> out = new ArrayList<>();
        for (JsonNode e : fixture.get("endpoints")) {
            Iterator<Map.Entry<String, JsonNode>> tables = e.get("tables").fields();
            while (tables.hasNext()) {
                Map.Entry<String, JsonNode> t = tables.next();
                List<String> fields = new ArrayList<>();
                t.getValue().forEach(n -> fields.add(n.asText()));
                out.add(new TableCase(e.get("endpoint").asText(), t.getKey(), fields));
            }
        }
        return out;
    }

    @Test
    void theFixtureListsAtLeastOneTable() {
        assertFalse(cases().isEmpty());
    }

    @TestFactory
    Stream<DynamicTest> documentedFieldsAreDeclared() {
        return cases().stream().map(tc -> dynamicTest(tc.endpoint + " " + tc.table, () -> {
            Class<?> type = TYPE_FOR_TABLE.getOrDefault(tc.endpoint, Map.of()).get(tc.table);
            assertNotNull(type, "map " + tc.endpoint + " " + tc.table + " to its model in TYPE_FOR_TABLE");
            Set<String> declared = declaredFields(type);
            List<String> gaps = NOT_YET_DECLARED.getOrDefault(tc.endpoint, Map.of())
                    .getOrDefault(tc.table, List.of());

            List<String> missing = tc.documented.stream()
                    .filter(f -> !declared.contains(f) && !gaps.contains(f)).collect(Collectors.toList());
            assertEquals(List.of(), missing, "documented but not declared on " + type.getSimpleName());

            List<String> undocumented = declared.stream()
                    .filter(f -> !tc.documented.contains(f)).collect(Collectors.toList());
            assertEquals(List.of(), undocumented, "declared on " + type.getSimpleName() + " but not in the docs table");

            List<String> nowDeclared = gaps.stream().filter(declared::contains).collect(Collectors.toList());
            assertEquals(List.of(), nowDeclared, "declared on " + type.getSimpleName() + ": remove from NOT_YET_DECLARED");

            List<String> notDocumented = gaps.stream()
                    .filter(f -> !tc.documented.contains(f)).collect(Collectors.toList());
            assertEquals(List.of(), notDocumented, "NOT_YET_DECLARED lists fields the docs do not");
        }));
    }

    @Test
    void everyKnownGapNamesATableInTheFixture() {
        List<TableCase> all = cases();
        NOT_YET_DECLARED.forEach((endpoint, tables) -> tables.keySet().forEach(table -> assertTrue(
                all.stream().anyMatch(c -> c.endpoint.equals(endpoint) && c.table.equals(table)),
                endpoint + " " + table)));
    }
}
