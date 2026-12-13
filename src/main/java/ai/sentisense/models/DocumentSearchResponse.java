package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * What the document-metrics endpoints return: <code>documents().getByTicker()</code>,
 * <code>getByTickerRange()</code>, <code>getByEntity()</code>, <code>search()</code> and
 * <code>getBySource()</code> all resolve to this. The rows are in <code>documents</code>, and this
 * is NOT the <code>PreviewResponse</code> envelope: there is no <code>isPreview</code> or
 * <code>data</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class DocumentSearchResponse extends ApiObject {
    @JsonProperty("documents")
    private List<Document> documents;
    @JsonProperty("totalCount")
    private Integer totalCount;
    @JsonProperty("searchTicker")
    private String searchTicker;
    @JsonProperty("source")
    private String source;
    @JsonProperty("startDate")
    private String startDate;
    @JsonProperty("endDate")
    private String endDate;

    /**
     * The <code>documents</code> field.
     */
    public List<Document> getDocuments() {
        return documents;
    }

    /**
     * Total matching documents before any limit was applied.
     */
    public Integer getTotalCount() {
        return totalCount;
    }

    /**
     * Ticker the query resolved to, or <code>null</code> when the query was not ticker-scoped.
     */
    public String getSearchTicker() {
        return searchTicker;
    }

    /**
     * Source filter applied, or <code>"ALL"</code> when unfiltered.
     */
    public String getSource() {
        return source;
    }

    /**
     * The <code>startDate</code> field.
     */
    public String getStartDate() {
        return startDate;
    }

    /**
     * The <code>endDate</code> field.
     */
    public String getEndDate() {
        return endDate;
    }
}
