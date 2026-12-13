package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A well-known institution matched against the selected quarter's full roster. Free keys receive
 * identifiers only; PRO also receives the position and change fields.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class NotableHolder extends ApiObject {
    @JsonProperty("filerCik")
    private String filerCik;
    @JsonProperty("filerName")
    private String filerName;
    @JsonProperty("entitySlug")
    private String entitySlug;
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
     * URL slug for <code>institutional().getInstitutionDetail()</code>, or null when unmapped.
     */
    public String getEntitySlug() {
        return entitySlug;
    }

    /**
     * PRO only.
     */
    public Double getShares() {
        return shares;
    }

    /**
     * PRO only.
     */
    public Double getValueUsd() {
        return valueUsd;
    }

    /**
     * PRO only.
     */
    public String getChangeType() {
        return changeType;
    }

    /**
     * PRO only.
     */
    public Double getSharesChange() {
        return sharesChange;
    }

    /**
     * PRO only. Omitted on a <code>NEW</code> position, which has no prior-position baseline.
     */
    public Double getSharesChangePct() {
        return sharesChangePct;
    }

    /**
     * PRO only. Only <code>AVAILABLE</code> supports a quarter-change claim for this holder.
     */
    public String getComparisonStatus() {
        return comparisonStatus;
    }
}
