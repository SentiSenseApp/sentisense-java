package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One node in a <code>StockGraph</code>. Every identifier in the graph is a <code>slug</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class GraphNode extends ApiObject {
    @JsonProperty("slug")
    private String slug;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("type")
    private String type;
    @JsonProperty("category")
    private String category;

    /**
     * Handle for this entity, the same one the metric and document endpoints take.
     */
    public String getSlug() {
        return slug;
    }

    /**
     * The <code>displayName</code> field.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * <code>"COMPANY"</code>, <code>"PERSON"</code>, <code>"PRODUCT_OR_SERVICE"</code>,
     * <code>"ORGANIZATION"</code>, <code>"PUBLISHER"</code>, <code>"TOPIC"</code>, ...
     */
    public String getType() {
        return type;
    }

    /**
     * Product category, present only on PRODUCT_OR_SERVICE nodes when known.
     */
    public String getCategory() {
        return category;
    }
}
