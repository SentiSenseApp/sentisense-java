package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire envelope for the discovery list (always full, never a preview).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionListResponse extends ApiObject {
    @JsonProperty("isPreview")
    private Boolean isPreview;
    @JsonProperty("previewReason")
    private String previewReason;
    @JsonProperty("data")
    private InstitutionList data;

    /**
     * The <code>isPreview</code> field.
     */
    public Boolean getIsPreview() {
        return isPreview;
    }

    /**
     * The <code>previewReason</code> field.
     */
    public String getPreviewReason() {
        return previewReason;
    }

    /**
     * The <code>data</code> field.
     */
    public InstitutionList getData() {
        return data;
    }
}
