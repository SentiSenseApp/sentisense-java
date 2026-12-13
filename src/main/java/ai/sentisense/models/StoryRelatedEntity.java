package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * An entity related to a story, in <code>StoryDetail.getRelatedEntities()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StoryRelatedEntity extends ApiObject {
    @JsonProperty("entityId")
    private String entityId;
    @JsonProperty("name")
    private String name;
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("type")
    private String type;
    @JsonProperty("isPrimary")
    private Boolean isPrimary;
    @JsonProperty("frequency")
    private Integer frequency;

    /**
     * The <code>entityId</code> field.
     */
    public String getEntityId() {
        return entityId;
    }

    /**
     * The <code>name</code> field.
     */
    public String getName() {
        return name;
    }

    /**
     * <code>null</code> for an entity with no ticker.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>type</code> field.
     */
    public String getType() {
        return type;
    }

    /**
     * The <code>isPrimary</code> field.
     */
    public Boolean getIsPrimary() {
        return isPrimary;
    }

    /**
     * <code>null</code> when the story holds no count for the entity.
     */
    public Integer getFrequency() {
        return frequency;
    }
}
