package ai.sentisense;

import static ai.sentisense.Query.seg;

import ai.sentisense.models.DocumentSearchResponse;
import ai.sentisense.models.Story;
import ai.sentisense.models.StoryDetail;
import ai.sentisense.params.GetByEntityOptions;
import ai.sentisense.params.GetBySourceOptions;
import ai.sentisense.params.GetByTickerOptions;
import ai.sentisense.params.GetByTickerRangeOptions;
import ai.sentisense.params.GetStoriesByTickerOptions;
import ai.sentisense.params.GetStoriesOptions;
import ai.sentisense.params.SearchDocumentsOptions;
import ai.sentisense.params.SearchStoriesOptions;
import java.util.List;
import java.util.Objects;

/** Documents (news, social posts, videos) and AI-curated news stories. */
public final class DocumentsResource {
    private final HttpCore core;

    DocumentsResource(HttpCore core) {
        this.core = core;
    }

    /**
     * Get document metrics for a stock. The rows are in <code>documents</code>.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public DocumentSearchResponse getByTicker(String ticker, GetByTickerOptions options) {
        return core.get(
                "/api/v1/documents/ticker/" + seg(ticker),
                options == null ? null : options.toQueryParams(),
                DocumentSearchResponse.class);
    }

    /**
     * Same as {@link #getByTicker(String, GetByTickerOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public DocumentSearchResponse getByTicker(String ticker) {
        return getByTicker(ticker, null);
    }

    /**
     * Get document metrics for a stock within a date range. The rows are in <code>documents</code>.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options the request parameters
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public DocumentSearchResponse getByTickerRange(String ticker, GetByTickerRangeOptions options) {
        Objects.requireNonNull(options, "options");
        return core.get(
                "/api/v1/documents/ticker/" + seg(ticker) + "/range",
                options.toQueryParams(),
                DocumentSearchResponse.class);
    }

    /**
     * Get document metrics for a entity. The rows are in <code>documents</code>.
     *
     * @param entityId the entity id
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public DocumentSearchResponse getByEntity(String entityId, GetByEntityOptions options) {
        return core.get(
                "/api/v1/documents/entity/" + seg(entityId),
                options == null ? null : options.toQueryParams(),
                DocumentSearchResponse.class);
    }

    /**
     * Same as {@link #getByEntity(String, GetByEntityOptions)} with the server's defaults.
     *
     * @param entityId the entity id
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public DocumentSearchResponse getByEntity(String entityId) {
        return getByEntity(entityId, null);
    }

    /**
     * Smart search with natural language query parsing. The rows are in <code>documents</code>.
     *
     * @param query the search text
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public DocumentSearchResponse search(String query, SearchDocumentsOptions options) {
        Objects.requireNonNull(query, "query");
        return core.get(
                "/api/v1/documents/search",
                Query.with(Query.of("query", query), options == null ? null : options.toQueryParams()),
                DocumentSearchResponse.class);
    }

    /**
     * Same as {@link #search(String, SearchDocumentsOptions)} with the server's defaults.
     *
     * @param query the search text
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public DocumentSearchResponse search(String query) {
        return search(query, null);
    }

    /**
     * Get latest document metrics from a source type. The rows are in <code>documents</code>.
     *
     * @param source the source type: {@code "news"}, {@code "reddit"}, {@code "x"}, {@code "substack"} or {@code "youtube"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public DocumentSearchResponse getBySource(String source, GetBySourceOptions options) {
        return core.get(
                "/api/v1/documents/source/" + seg(source),
                options == null ? null : options.toQueryParams(),
                DocumentSearchResponse.class);
    }

    /**
     * Same as {@link #getBySource(String, GetBySourceOptions)} with the server's defaults.
     *
     * @param source the source type: {@code "news"}, {@code "reddit"}, {@code "x"}, {@code "substack"} or {@code "youtube"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public DocumentSearchResponse getBySource(String source) {
        return getBySource(source, null);
    }

    /**
     * Get AI-curated news story clusters.
     *
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<Story> getStories(GetStoriesOptions options) {
        return core.get(
                "/api/v1/documents/stories",
                options == null ? null : options.toQueryParams(),
                Types.list(Story.class));
    }

    /**
     * Same as {@link #getStories(GetStoriesOptions)} with the server's defaults.
     *
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<Story> getStories() {
        return getStories(null);
    }

    /**
     * Get one story in full by its cluster id: a flat object, not a preview envelope.
     *
     * <p>The text fields are AI-written markdown. <code>narrativeBody</code> cites its sources as
     * <code>[docN]</code>, which <code>citationLinks</code> maps to article URLs. The
     * <code>timeline</code> holds dated updates, newest first and empty when the story has none.
     *
     * @param clusterId the story's cluster id
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public StoryDetail getStoryDetail(String clusterId) {
        return core.get("/api/v1/documents/stories/" + seg(clusterId), null, StoryDetail.class);
    }

    /**
     * Free-text search across the AI-curated stories, newest first.
     *
     * <p>The query is parsed like <code>Documents.search</code>: explicit entity ids first, then entities
     * recognised in the text, then the remaining words as keywords that must all appear in the story's
     * own title or summary. The rows are the same <code>Story</code> shape
     * <code>Documents.getStories</code> returns, so an <code>id</code> can go straight to
     * <code>Documents.getStoryDetail</code>.
     *
     * @param options the request parameters
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<Story> searchStories(SearchStoriesOptions options) {
        Objects.requireNonNull(options, "options");
        return core.get(
                "/api/v1/documents/stories/search", options.toQueryParams(), Types.list(Story.class));
    }

    /**
     * Get stories for a specific stock.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<Story> getStoriesByTicker(String ticker, GetStoriesByTickerOptions options) {
        return core.get(
                "/api/v1/documents/stories/ticker/" + seg(ticker),
                options == null ? null : options.toQueryParams(),
                Types.list(Story.class));
    }

    /**
     * Same as {@link #getStoriesByTicker(String, GetStoriesByTickerOptions)} with the server's defaults.
     *
     * @param ticker the symbol, such as {@code "AAPL"}
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<Story> getStoriesByTicker(String ticker) {
        return getStoriesByTicker(ticker, null);
    }
}
