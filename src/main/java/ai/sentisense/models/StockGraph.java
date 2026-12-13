package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * The company knowledge graph around one stock, from <code>GET
 * /api/v1/stocks/{ticker}/graph</code>: the people, products, peers and other entities linked to
 * the company, and the typed relationships between them. Every identifier is a slug.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StockGraph extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("root")
    private String root;
    @JsonProperty("depth")
    private Integer depth;
    @JsonProperty("cap")
    private Integer cap;
    @JsonProperty("truncated")
    private Boolean truncated;
    @JsonProperty("omitted")
    private Integer omitted;
    @JsonProperty("counts")
    private GraphCounts counts;
    @JsonProperty("groups")
    private GraphGroups groups;
    @JsonProperty("nodes")
    private List<GraphNode> nodes;
    @JsonProperty("edges")
    private List<GraphEdge> edges;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Slug of the stock's own company node, the graph's starting point.
     */
    public String getRoot() {
        return root;
    }

    /**
     * Depth the graph was walked to (1 or 2).
     */
    public Integer getDepth() {
        return depth;
    }

    /**
     * Node cap applied to this response.
     */
    public Integer getCap() {
        return cap;
    }

    /**
     * True when the cap cut the graph short.
     */
    public Boolean getTruncated() {
        return truncated;
    }

    /**
     * Nodes left out because they carry no slug.
     */
    public Integer getOmitted() {
        return omitted;
    }

    /**
     * The <code>counts</code> field.
     */
    public GraphCounts getCounts() {
        return counts;
    }

    /**
     * The <code>groups</code> field.
     */
    public GraphGroups getGroups() {
        return groups;
    }

    /**
     * The <code>nodes</code> field.
     */
    public List<GraphNode> getNodes() {
        return nodes;
    }

    /**
     * The <code>edges</code> field.
     */
    public List<GraphEdge> getEdges() {
        return edges;
    }
}
