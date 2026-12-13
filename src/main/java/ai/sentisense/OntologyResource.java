package ai.sentisense;

import ai.sentisense.models.Entity;
import ai.sentisense.models.EntitySearchResult;
import ai.sentisense.params.SearchEntitiesOptions;
import java.util.List;
import java.util.Objects;

/**
 * The ontology: the people, companies, products, organizations and topics SentiSense tracks.
 * Resolve a name to its entity here, then pass the entity's slug to the metric and document
 * endpoints.
 */
public final class OntologyResource {
    private final HttpCore core;

    OntologyResource(HttpCore core) {
        this.core = core;
    }

    /**
     * Get popular ontology entities for search suggestions.
     *
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<Entity> getPopularEntities() {
        return core.get("/api/v1/ontology/entities/popular", null, Types.list(Entity.class));
    }

    /**
     * Resolve a name, alias, ticker or slug to the entities we track, best match first.
     *
     * <p>This is resolution, not enumeration: the query must be at least 2 characters and the result
     * count is capped, so it answers "which handle did the user mean" rather than dumping the graph.
     * Use it when someone typed "Tesla" and the rest of your code needs <code>TSLA</code>, or when you
     * need the <code>urlSlug</code> an entity's metric series is addressed by.
     *
     * <p>Returns a bare list, not a <code>PreviewResponse</code> envelope, and an empty array is the
     * normal answer for a query that matches nothing.
     *
     * @param q a name, alias, ticker or slug
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<EntitySearchResult> searchEntities(String q, SearchEntitiesOptions options) {
        Objects.requireNonNull(q, "q");
        return core.get(
                "/api/v1/ontology/entities/search",
                Query.with(Query.of("q", q), options == null ? null : options.toQueryParams()),
                Types.list(EntitySearchResult.class));
    }

    /**
     * Same as {@link #searchEntities(String, SearchEntitiesOptions)} with the server's defaults.
     *
     * @param q a name, alias, ticker or slug
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<EntitySearchResult> searchEntities(String q) {
        return searchEntities(q, null);
    }
}
