package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response model <code>AnalystProfile</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystProfile extends ApiObject {
    @JsonProperty("slug")
    private String slug;
    @JsonProperty("name")
    private String name;
    @JsonProperty("role")
    private String role;
    @JsonProperty("mostRecentFirm")
    private String mostRecentFirm;
    @JsonProperty("firms")
    private List<AnalystFirmTenure> firms;
    @JsonProperty("firstSeen")
    private String firstSeen;
    @JsonProperty("lastSeen")
    private String lastSeen;
    @JsonProperty("noteCount")
    private Integer noteCount;
    @JsonProperty("tickerCount")
    private Integer tickerCount;
    @JsonProperty("coverage")
    private List<AnalystCoverageBookEntry> coverage;

    /**
     * The <code>slug</code> field.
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
     * <code>"sell_side_equity"</code>
     */
    public String getRole() {
        return role;
    }

    /**
     * Where this analyst last published, which is not necessarily where they work today.
     */
    public String getMostRecentFirm() {
        return mostRecentFirm;
    }

    /**
     * The <code>firms</code> field.
     */
    public List<AnalystFirmTenure> getFirms() {
        return firms;
    }

    /**
     * The <code>firstSeen</code> field.
     */
    public String getFirstSeen() {
        return firstSeen;
    }

    /**
     * The <code>lastSeen</code> field.
     */
    public String getLastSeen() {
        return lastSeen;
    }

    /**
     * Price target notes attributed to this analyst.
     */
    public Integer getNoteCount() {
        return noteCount;
    }

    /**
     * Distinct tickers covered.
     */
    public Integer getTickerCount() {
        return tickerCount;
    }

    /**
     * PRO: the full book. FREE: the 5 most recently covered tickers.
     */
    public List<AnalystCoverageBookEntry> getCoverage() {
        return coverage;
    }
}
