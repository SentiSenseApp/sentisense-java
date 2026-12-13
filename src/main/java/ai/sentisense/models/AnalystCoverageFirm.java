package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One firm covering the ticker.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystCoverageFirm extends ApiObject {
    @JsonProperty("firm")
    private String firm;
    @JsonProperty("analysts")
    private List<AnalystCoverageAnalyst> analysts;
    @JsonProperty("noteCount")
    private Integer noteCount;
    @JsonProperty("attributedNoteCount")
    private Integer attributedNoteCount;
    @JsonProperty("unattributedNoteCount")
    private Integer unattributedNoteCount;
    @JsonProperty("firstNote")
    private String firstNote;
    @JsonProperty("lastNote")
    private String lastNote;
    @JsonProperty("latestNote")
    private AnalystNote latestNote;
    @JsonProperty("firmRating")
    private AnalystFirmRating firmRating;

    /**
     * The <code>firm</code> field.
     */
    public String getFirm() {
        return firm;
    }

    /**
     * Individuals we can name on this desk. Possibly empty: not every note names one.
     */
    public List<AnalystCoverageAnalyst> getAnalysts() {
        return analysts;
    }

    /**
     * This firm's price target notes in the window. <code>0</code> on a rating-only firm.
     */
    public Integer getNoteCount() {
        return noteCount;
    }

    /**
     * The <code>attributedNoteCount</code> field.
     */
    public Integer getAttributedNoteCount() {
        return attributedNoteCount;
    }

    /**
     * The <code>unattributedNoteCount</code> field.
     */
    public Integer getUnattributedNoteCount() {
        return unattributedNoteCount;
    }

    /**
     * ISO dates bounding this firm's notes. <code>null</code> on a rating-only firm.
     */
    public String getFirstNote() {
        return firstNote;
    }

    /**
     * The <code>lastNote</code> field.
     */
    public String getLastNote() {
        return lastNote;
    }

    /**
     * The firm's most recent note. <code>null</code> on a rating-only firm, so read
     * <code>noteCount</code> first.
     */
    public AnalystNote getLatestNote() {
        return latestNote;
    }

    /**
     * The <code>firmRating</code> field.
     */
    public AnalystFirmRating getFirmRating() {
        return firmRating;
    }
}
