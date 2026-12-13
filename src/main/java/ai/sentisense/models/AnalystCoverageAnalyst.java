package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A named analyst on a firm's desk, as it appears on a coverage row.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystCoverageAnalyst extends ApiObject {
    @JsonProperty("slug")
    private String slug;
    @JsonProperty("name")
    private String name;
    @JsonProperty("noteCount")
    private Integer noteCount;
    @JsonProperty("firstNote")
    private String firstNote;
    @JsonProperty("lastNote")
    private String lastNote;
    @JsonProperty("latestPriceTarget")
    private Double latestPriceTarget;

    /**
     * Addresses <code>analyst().profile(slug)</code> and <code>analyst().calls(slug)</code>.
     * <code>null</code> for a named analyst we hold no profile for; the row keeps the
     * <code>name</code> rather than being dropped.
     */
    public String getSlug() {
        return slug;
    }

    /**
     * The <code>name</code> field.
     */
    public String getName() {
        return name;
    }

    /**
     * The <code>noteCount</code> field.
     */
    public Integer getNoteCount() {
        return noteCount;
    }

    /**
     * The <code>firstNote</code> field.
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
     * The <code>latestPriceTarget</code> field.
     */
    public Double getLatestPriceTarget() {
        return latestPriceTarget;
    }
}
