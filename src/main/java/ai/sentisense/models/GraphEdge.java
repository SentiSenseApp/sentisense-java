package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/**
 * One typed relationship in a <code>StockGraph</code>, between two node slugs.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class GraphEdge extends ApiObject {
    @JsonProperty("source")
    private String source;
    @JsonProperty("target")
    private String target;
    @JsonProperty("type")
    private String type;
    @JsonProperty("direction")
    private String direction;
    @JsonProperty("properties")
    private Map<String, String> properties;

    /**
     * Slug of the node the relationship starts from.
     */
    public String getSource() {
        return source;
    }

    /**
     * Slug of the node the relationship points to.
     */
    public String getTarget() {
        return target;
    }

    /**
     * Relationship type, e.g. <code>"LEADS"</code>, <code>"FOUNDED"</code>, <code>"PRODUCT_OF"</code>,
     * <code>"VARIANT_OF"</code>, <code>"PEER"</code>.
     */
    public String getType() {
        return type;
    }

    /**
     * <code>"DIRECTED"</code> (source to target) or <code>"BIDIRECTIONAL"</code> (for example peers).
     */
    public String getDirection() {
        return direction;
    }

    /**
     * Extra facts about the relationship, all values as strings. Keys depend on the edge type, for
     * example <code>role</code> and <code>since</code> on <code>LEADS</code>, <code>year</code> on
     * <code>FOUNDED</code>. Empty when the edge carries none.
     */
    public Map<String, String> getProperties() {
        return properties;
    }
}
