package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One ranked match from <code>ontology().searchEntities</code>.
 *
 * <p><code>urlSlug</code> is the handle the metric endpoints address an entity by, which is the
 * reason this endpoint exists: it answers "what is the handle for the thing I typed".
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EntitySearchResult extends ApiObject {
    @JsonProperty("name")
    private String name;
    @JsonProperty("urlSlug")
    private String urlSlug;
    @JsonProperty("type")
    private String type;
    @JsonProperty("ticker")
    private String ticker;

    /**
     * The <code>name</code> field.
     */
    public String getName() {
        return name;
    }

    /**
     * Stable handle for this entity, or <code>null</code> when it has none.
     */
    public String getUrlSlug() {
        return urlSlug;
    }

    /**
     * <code>"person"</code>, <code>"company"</code>, <code>"product"</code>,
     * <code>"organization"</code>, <code>"etf"</code>, <code>"topic"</code>, <code>"country"</code>.
     */
    public String getType() {
        return type;
    }

    /**
     * The listed symbol for a tradeable entity, <code>null</code> for everything else.
     */
    public String getTicker() {
        return ticker;
    }
}
