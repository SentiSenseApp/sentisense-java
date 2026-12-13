package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * A single AI-generated trading insight.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Insight extends ApiObject {
    @JsonProperty("insightType")
    private String insightType;
    @JsonProperty("insightText")
    private String insightText;
    @JsonProperty("confidence")
    private Double confidence;
    @JsonProperty("urgency")
    private String urgency;
    @JsonProperty("generatedAt")
    private Long generatedAt;
    @JsonProperty("docRefs")
    private List<Map<String, Object>> docRefs;
    @JsonProperty("metadata")
    private String metadata;

    /**
     * Category of the signal (e.g., <code>"insider_buy_signal"</code>,
     * <code>"institutional_position_change"</code>, <code>"volume_anomaly_high"</code>).
     */
    public String getInsightType() {
        return insightType;
    }

    /**
     * Full AI-generated description of the signal.
     */
    public String getInsightText() {
        return insightText;
    }

    /**
     * Model confidence score (0.0–1.0).
     */
    public Double getConfidence() {
        return confidence;
    }

    /**
     * Signal priority: <code>"low"</code>, <code>"medium"</code>, or <code>"high"</code>.
     */
    public String getUrgency() {
        return urgency;
    }

    /**
     * When this insight was generated (epoch seconds).
     */
    public Long getGeneratedAt() {
        return generatedAt;
    }

    /**
     * Source document references (may be null).
     */
    public List<Map<String, Object>> getDocRefs() {
        return docRefs;
    }

    /**
     * JSON string with additional signal metadata (may be null).
     */
    public String getMetadata() {
        return metadata;
    }
}
