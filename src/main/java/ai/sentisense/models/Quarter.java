package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>Quarter</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Quarter extends ApiObject {
    @JsonProperty("value")
    private String value;
    @JsonProperty("label")
    private String label;
    @JsonProperty("reportDate")
    private String reportDate;
    @JsonProperty("pending")
    private Boolean pending;
    @JsonProperty("ownershipEligible")
    private Boolean ownershipEligible;
    @JsonProperty("ownershipEligibleAt")
    private String ownershipEligibleAt;

    /**
     * The <code>value</code> field.
     */
    public String getValue() {
        return value;
    }

    /**
     * The <code>label</code> field.
     */
    public String getLabel() {
        return label;
    }

    /**
     * The <code>reportDate</code> field.
     */
    public String getReportDate() {
        return reportDate;
    }

    /**
     * True while this quarter's 13F filing window is still open: through the effective SEC filing
     * deadline day in New York, which is 45 days after quarter end rolled past weekends and federal
     * holidays.
     *
     * <p>Read it before you pick a quarter to query. The list leads with the current quarter, so the
     * newest entry is pending for six weeks of every quarter, and a holders request against a pending
     * quarter answers <code>200</code> with few rows or none: correct server behaviour, and
     * indistinguishable from "this stock has no institutional owners" unless you checked here first.
     * For a complete picture take the newest quarter with <code>pending</code> false.
     *
     * <p>The API sends the key on every row.
     */
    public Boolean getPending() {
        return pending;
    }

    /**
     * True from the New York calendar day after the effective SEC filing deadline. It does not certify
     * that every institution filed.
     *
     * <p>The API sends the key on every row.
     */
    public Boolean getOwnershipEligible() {
        return ownershipEligible;
    }

    /**
     * ISO date (New York calendar day) on which the quarter becomes eligible: the day after the
     * effective filing deadline.
     */
    public String getOwnershipEligibleAt() {
        return ownershipEligibleAt;
    }
}
