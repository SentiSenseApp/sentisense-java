package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Node slugs in a <code>StockGraph</code>, grouped by role relative to the stock.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class GraphGroups extends ApiObject {
    @JsonProperty("people")
    private List<String> people;
    @JsonProperty("products")
    private List<String> products;
    @JsonProperty("productFamilies")
    private List<GraphProductFamily> productFamilies;
    @JsonProperty("peers")
    private List<String> peers;
    @JsonProperty("organizations")
    private List<String> organizations;
    @JsonProperty("publishers")
    private List<String> publishers;
    @JsonProperty("topics")
    private List<String> topics;

    /**
     * The <code>people</code> field.
     */
    public List<String> getPeople() {
        return people;
    }

    /**
     * The <code>products</code> field.
     */
    public List<String> getProducts() {
        return products;
    }

    /**
     * The <code>productFamilies</code> field.
     */
    public List<GraphProductFamily> getProductFamilies() {
        return productFamilies;
    }

    /**
     * Peer companies.
     */
    public List<String> getPeers() {
        return peers;
    }

    /**
     * The <code>organizations</code> field.
     */
    public List<String> getOrganizations() {
        return organizations;
    }

    /**
     * The <code>publishers</code> field.
     */
    public List<String> getPublishers() {
        return publishers;
    }

    /**
     * The <code>topics</code> field.
     */
    public List<String> getTopics() {
        return topics;
    }
}
