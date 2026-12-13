package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One dated update on a live story, as served inside the story detail response's
 * <code>timeline</code> array (newest first, empty when a story has none).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StoryTimelineEntry extends ApiObject {
    @JsonProperty("publishedAt")
    private Long publishedAt;
    @JsonProperty("updateType")
    private String updateType;
    @JsonProperty("content")
    private String content;

    /**
     * Publication time of this update, Unix milliseconds.
     */
    public Long getPublishedAt() {
        return publishedAt;
    }

    /**
     * <code>"INITIAL"</code>, <code>"UPDATE"</code> or <code>"CORRECTION"</code>. Left open: an
     * unrecognised label is served through rather than rejected, so branch on the three known values
     * and let anything else fall through to a neutral rendering.
     */
    public String getUpdateType() {
        return updateType;
    }

    /**
     * The update text, markdown.
     */
    public String getContent() {
        return content;
    }
}
