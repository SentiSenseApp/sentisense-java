package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * An ontology entity related to a stock (a person, product, partner and so on), as returned
 * by <code>stocks().getEntities()</code>.
 *
 * <p>Address the entity by <code>urlSlug</code> (the handle the metric and document endpoints take)
 * and label it with <code>displayName</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StockEntity extends ApiObject {
    @JsonProperty("id")
    private String id;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("type")
    private String type;
    @JsonProperty("relatedStock")
    private String relatedStock;
    @JsonProperty("urlSlug")
    private String urlSlug;
    @JsonProperty("title")
    private String title;
    @JsonProperty("category")
    private String category;
    @JsonProperty("iconUrl")
    private String iconUrl;
    @JsonProperty("appId")
    private String appId;

    /**
     * Entity id as sent by the API.
     * @deprecated Not a stable public identifier. Use <code>urlSlug</code> to refer to an entity.
     */
    @Deprecated
    public String getId() {
        return id;
    }

    /**
     * Human-readable name, e.g. <code>"Tim Cook"</code>.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Entity type, e.g. <code>"PERSON"</code>, <code>"COMPANY"</code>,
     * <code>"PRODUCT_OR_SERVICE"</code>.
     */
    public String getType() {
        return type;
    }

    /**
     * Ticker of the stock this entity is related to.
     */
    public String getRelatedStock() {
        return relatedStock;
    }

    /**
     * Handle the metric and document endpoints address this entity by. <code>null</code> when it has
     * none.
     */
    public String getUrlSlug() {
        return urlSlug;
    }

    /**
     * A person's title, e.g. <code>"Executive Chairman"</code>. <code>null</code> for non-people.
     */
    public String getTitle() {
        return title;
    }

    /**
     * A product's category. <code>null</code> for non-products.
     */
    public String getCategory() {
        return category;
    }

    /**
     * Icon image URL, or <code>null</code> when none is assigned.
     */
    public String getIconUrl() {
        return iconUrl;
    }

    /**
     * App Store id when the product has a tracked companion app. Omitted otherwise.
     */
    public String getAppId() {
        return appId;
    }
}
