package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Per-entity sentiment classification with resolved entity details.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SentimentEntry extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("name")
    private String name;
    @JsonProperty("entityId")
    private String entityId;
    @JsonProperty("entityType")
    private String entityType;
    @JsonProperty("sentiment")
    private String sentiment;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>name</code> field.
     */
    public String getName() {
        return name;
    }

    /**
     * The <code>entityId</code> field.
     */
    public String getEntityId() {
        return entityId;
    }

    /**
     * The <code>entityType</code> field.
     */
    public String getEntityType() {
        return entityType;
    }

    /**
     * The <code>sentiment</code> field.
     */
    public String getSentiment() {
        return sentiment;
    }
}
