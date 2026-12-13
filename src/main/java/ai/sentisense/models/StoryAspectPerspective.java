package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One aspect of a story with its bull and bear views, in
 * <code>StoryDetail.getAspectPerspectives()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StoryAspectPerspective extends ApiObject {
    @JsonProperty("aspectName")
    private String aspectName;
    @JsonProperty("aspectType")
    private String aspectType;
    @JsonProperty("bullishView")
    private StoryPerspectiveView bullishView;
    @JsonProperty("bearishView")
    private StoryPerspectiveView bearishView;

    /**
     * The <code>aspectName</code> field.
     */
    public String getAspectName() {
        return aspectName;
    }

    /**
     * The <code>aspectType</code> field.
     */
    public String getAspectType() {
        return aspectType;
    }

    /**
     * The <code>bullishView</code> field.
     */
    public StoryPerspectiveView getBullishView() {
        return bullishView;
    }

    /**
     * The <code>bearishView</code> field.
     */
    public StoryPerspectiveView getBearishView() {
        return bearishView;
    }
}
