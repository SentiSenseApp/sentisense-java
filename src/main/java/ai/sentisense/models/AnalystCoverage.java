package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response model <code>AnalystCoverage</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystCoverage extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("windowDays")
    private Integer windowDays;
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("firmCount")
    private Integer firmCount;
    @JsonProperty("ratingOnlyFirmCount")
    private Integer ratingOnlyFirmCount;
    @JsonProperty("ratingBuckets")
    private AnalystRatingBuckets ratingBuckets;
    @JsonProperty("namedAnalystCount")
    private Integer namedAnalystCount;
    @JsonProperty("noteCount")
    private Integer noteCount;
    @JsonProperty("attributedNoteCount")
    private Integer attributedNoteCount;
    @JsonProperty("unattributedNoteCount")
    private Integer unattributedNoteCount;
    @JsonProperty("attributionNote")
    private String attributionNote;
    @JsonProperty("coverage")
    private List<AnalystCoverageFirm> coverage;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Window actually applied after clamping, in days.
     */
    public Integer getWindowDays() {
        return windowDays;
    }

    /**
     * ISO date the response was built.
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * Firms with at least one note <b>or</b> one rating action in the window.
     */
    public Integer getFirmCount() {
        return firmCount;
    }

    /**
     * How many of <code>firmCount</code> appear on a rating action alone. Firms that published a
     * target are <code>firmCount - ratingOnlyFirmCount</code>.
     */
    public Integer getRatingOnlyFirmCount() {
        return ratingOnlyFirmCount;
    }

    /**
     * The same firms split by the tier of their current rating. A different population from
     * <code>strongBuy</code>..<code>strongSell</code> on the consensus endpoint, which report the
     * provider's analyst survey rather than the firms in this book, so do not reconcile the two.
     */
    public AnalystRatingBuckets getRatingBuckets() {
        return ratingBuckets;
    }

    /**
     * The <code>namedAnalystCount</code> field.
     */
    public Integer getNamedAnalystCount() {
        return namedAnalystCount;
    }

    /**
     * The <code>noteCount</code> field.
     */
    public Integer getNoteCount() {
        return noteCount;
    }

    /**
     * Notes that name an individual.
     */
    public Integer getAttributedNoteCount() {
        return attributedNoteCount;
    }

    /**
     * Notes that name no individual.
     */
    public Integer getUnattributedNoteCount() {
        return unattributedNoteCount;
    }

    /**
     * Plain-language statement of what an absent name means.
     */
    public String getAttributionNote() {
        return attributionNote;
    }

    /**
     * Firm rows, most recently active first. PRO: all. FREE: 5.
     */
    public List<AnalystCoverageFirm> getCoverage() {
        return coverage;
    }
}
