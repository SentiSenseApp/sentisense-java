package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire response from <code>client.trackers().get()</code>. The snapshot is at <code>.data</code>;
 * for FREE callers on a PRO-gated tracker, <code>isPreview</code> is <code>true</code>,
 * <code>data</code> carries a truncated row set, and <code>totalCount</code> reports the full set
 * size.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackerSnapshotResponse extends ApiObject {
    @JsonProperty("isPreview")
    private Boolean isPreview;
    @JsonProperty("previewReason")
    private String previewReason;
    @JsonProperty("totalCount")
    private Integer totalCount;
    @JsonProperty("upgrade")
    private UpgradeHint upgrade;
    @JsonProperty("data")
    private TrackerSnapshot data;

    /**
     * The <code>isPreview</code> field.
     */
    public Boolean getIsPreview() {
        return isPreview;
    }

    /**
     * <code>"PRO_REQUIRED"</code> for FREE callers on a gated tracker; otherwise <code>null</code>.
     */
    public String getPreviewReason() {
        return previewReason;
    }

    /**
     * Full row count before truncation. Only set on preview responses.
     */
    public Integer getTotalCount() {
        return totalCount;
    }

    /**
     * How to lift the gate. Only set on preview responses.
     */
    public UpgradeHint getUpgrade() {
        return upgrade;
    }

    /**
     * The <code>data</code> field.
     */
    public TrackerSnapshot getData() {
        return data;
    }
}
