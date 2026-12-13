package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/**
 * Size of a <code>StockGraph</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class GraphCounts extends ApiObject {
    @JsonProperty("nodes")
    private Integer nodes;
    @JsonProperty("edges")
    private Integer edges;
    @JsonProperty("byType")
    private Map<String, Double> byType;

    /**
     * The <code>nodes</code> field.
     */
    public Integer getNodes() {
        return nodes;
    }

    /**
     * The <code>edges</code> field.
     */
    public Integer getEdges() {
        return edges;
    }

    /**
     * Node count per node <code>type</code>, e.g. <code>{ PERSON: 6, PRODUCT_OR_SERVICE: 23 }</code>.
     */
    public Map<String, Double> getByType() {
        return byType;
    }
}
