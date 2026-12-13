package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>Holder</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Holder extends ApiObject {
    @JsonProperty("filerCik")
    private String filerCik;
    @JsonProperty("filerName")
    private String filerName;
    @JsonProperty("filerCategory")
    private String filerCategory;
    @JsonProperty("shares")
    private Double shares;
    @JsonProperty("valueUsd")
    private Double valueUsd;
    @JsonProperty("changeType")
    private String changeType;
    @JsonProperty("sharesChange")
    private Double sharesChange;
    @JsonProperty("sharesChangePct")
    private Double sharesChangePct;
    @JsonProperty("entitySlug")
    private String entitySlug;
    @JsonProperty("cikCount")
    private Integer cikCount;
    @JsonProperty("comparisonStatus")
    private String comparisonStatus;

    /**
     * The <code>filerCik</code> field.
     */
    public String getFilerCik() {
        return filerCik;
    }

    /**
     * The <code>filerName</code> field.
     */
    public String getFilerName() {
        return filerName;
    }

    /**
     * The <code>filerCategory</code> field.
     */
    public String getFilerCategory() {
        return filerCategory;
    }

    /**
     * The <code>shares</code> field.
     */
    public Double getShares() {
        return shares;
    }

    /**
     * The <code>valueUsd</code> field.
     */
    public Double getValueUsd() {
        return valueUsd;
    }

    /**
     * The <code>changeType</code> field.
     */
    public String getChangeType() {
        return changeType;
    }

    /**
     * The <code>sharesChange</code> field.
     */
    public Double getSharesChange() {
        return sharesChange;
    }

    /**
     * The <code>sharesChangePct</code> field.
     */
    public Double getSharesChangePct() {
        return sharesChangePct;
    }

    /**
     * URL slug for this filer, to pass straight to
     * <code>institutional().getInstitutionDetail()</code>. Null when the filer has no curated
     * institution page, so check it before building a link.
     *
     * <p>The API sends the key on every holder row.
     */
    public String getEntitySlug() {
        return entitySlug;
    }

    /**
     * Number of SEC filer CIKs rolled up into this row, when the row aggregates a multi-filer manager.
     * Null for a single-CIK filer, which is the common case, so read it as "1 or unknown" rather than
     * zero.
     */
    public Integer getCikCount() {
        return cikCount;
    }

    /**
     * Whether this row's quarter-over-quarter change is backed by a complete comparison. Only
     * <code>AVAILABLE</code> supports a change claim for this holder; the legacy change fields
     * (<code>changeType</code>, <code>sharesChange</code>, <code>sharesChangePct</code>) can still be
     * present under the other statuses. Check it per row: a holder can be <code>AVAILABLE</code> while
     * the response-level <code>TickerHolders.comparisonStatus</code> summary reads incomplete.
     */
    public String getComparisonStatus() {
        return comparisonStatus;
    }
}
