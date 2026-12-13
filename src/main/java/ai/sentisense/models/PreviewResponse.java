package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>PreviewResponse</code>.
 *
 * @param <T> the payload type
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PreviewResponse<T> extends ApiObject {
    @JsonProperty("isPreview")
    private Boolean isPreview;
    @JsonProperty("previewReason")
    private String previewReason;
    @JsonProperty("upgrade")
    private UpgradeHint upgrade;
    @JsonProperty("sampleCompany")
    private Boolean sampleCompany;
    @JsonProperty("totalCount")
    private Integer totalCount;
    @JsonProperty("dossierAllowance")
    private DossierAllowance dossierAllowance;
    @JsonProperty("data")
    private T data;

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
     * How to lift the gate. Present only on a preview; absent from full responses. Surface
     * <code>message</code> and <code>url</code> to your user rather than hard-coding a price.
     */
    public UpgradeHint getUpgrade() {
        return upgrade;
    }

    /**
     * <code>true</code> only when a FREE caller received real, full data because the ticker is one of
     * the sample companies. It never marks placeholder data. Absent otherwise.
     */
    public Boolean getSampleCompany() {
        return sampleCompany;
    }

    /**
     * Size of the full result set, before any truncation your response went through.
     *
     * <p>Sent whenever the server knows that number and the response might not hold all of it: on a
     * preview (<code>isPreview: true</code>), so you can render "showing N of totalCount", and on a
     * paged endpoint such as <code>politicians.getActivity</code>, where it is the full match count
     * for your filters on every tier, including a PRO response with <code>isPreview: false</code>.
     *
     * <p>Absent on the endpoints that simply return everything, so a missing <code>totalCount</code>
     * means "ask <code>data</code> for the count", never "zero results".
     */
    public Integer getTotalCount() {
        return totalCount;
    }

    /**
     * Sent, when available, only on options summary responses
     * (<code>stocks().getOptionsSummary()</code>) for a free key: how many full dossiers the account
     * has left this calendar month, and when that count resets. It can ride full dossiers, headline
     * previews and sample-company dossiers alike, but a dossier can also arrive without it, so treat
     * it as optional on every response. Absent on a PRO key, on a delisted ticker and on a summary
     * with no snapshot (<code>data: null</code>).
     */
    public DossierAllowance getDossierAllowance() {
        return dossierAllowance;
    }

    /**
     * The <code>data</code> field.
     */
    public T getData() {
        return data;
    }
}
