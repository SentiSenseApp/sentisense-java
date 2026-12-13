package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One side of a story aspect's perspective. An empty side has empty text and
 * <code>confidence</code> 0.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StoryPerspectiveView extends ApiObject {
    @JsonProperty("hook")
    private String hook;
    @JsonProperty("risksOrCatalysts")
    private List<String> risksOrCatalysts;
    @JsonProperty("conclusion")
    private String conclusion;
    @JsonProperty("confidence")
    private Double confidence;

    /**
     * The <code>hook</code> field.
     */
    public String getHook() {
        return hook;
    }

    /**
     * The <code>risksOrCatalysts</code> field.
     */
    public List<String> getRisksOrCatalysts() {
        return risksOrCatalysts;
    }

    /**
     * The <code>conclusion</code> field.
     */
    public String getConclusion() {
        return conclusion;
    }

    /**
     * The <code>confidence</code> field.
     */
    public Double getConfidence() {
        return confidence;
    }
}
