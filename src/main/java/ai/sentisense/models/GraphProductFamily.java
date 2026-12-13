package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * A product family and the slugs of its member products.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class GraphProductFamily extends ApiObject {
    @JsonProperty("family")
    private String family;
    @JsonProperty("members")
    private List<String> members;

    /**
     * Parent product's slug, e.g. <code>"iPhone"</code>. Join to nodes[].slug for its displayName
     * label.
     */
    public String getFamily() {
        return family;
    }

    /**
     * Slugs of the products in the family.
     */
    public List<String> getMembers() {
        return members;
    }
}
