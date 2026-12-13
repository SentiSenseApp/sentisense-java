package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One institution's profile, summary stats and holdings: the payload of
 * <code>institutional().getInstitutionDetail()</code>, read from the envelope's
 * <code>getData()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionDetail extends ApiObject {
    @JsonProperty("filerCik")
    private String filerCik;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("urlSlug")
    private String urlSlug;
    @JsonProperty("filerCategory")
    private String filerCategory;
    @JsonProperty("totalValueUsd")
    private Double totalValueUsd;
    @JsonProperty("holdingsCount")
    private Integer holdingsCount;
    @JsonProperty("latestReportDate")
    private String latestReportDate;
    @JsonProperty("quartersTracked")
    private Integer quartersTracked;
    @JsonProperty("newPositions")
    private Integer newPositions;
    @JsonProperty("increasedPositions")
    private Integer increasedPositions;
    @JsonProperty("decreasedPositions")
    private Integer decreasedPositions;
    @JsonProperty("soldOutPositions")
    private Integer soldOutPositions;
    @JsonProperty("comparisonStatus")
    private String comparisonStatus;
    @JsonProperty("comparisonReportDate")
    private String comparisonReportDate;
    @JsonProperty("successor")
    private InstitutionFilerRef successor;
    @JsonProperty("predecessors")
    private List<InstitutionFilerRef> predecessors;
    @JsonProperty("multiCikRollup")
    private Boolean multiCikRollup;
    @JsonProperty("childCikCount")
    private Integer childCikCount;
    @JsonProperty("childCiks")
    private List<String> childCiks;
    @JsonProperty("holdings")
    private List<InstitutionHolding> holdings;
    @JsonProperty("optionPositions")
    private List<InstitutionOptionPosition> optionPositions;
    @JsonProperty("returnedCount")
    private Integer returnedCount;
    @JsonProperty("offset")
    private Integer offset;
    @JsonProperty("positionsHeld")
    private Integer positionsHeld;
    @JsonProperty("priorTotalValueUsd")
    private Double priorTotalValueUsd;
    @JsonProperty("priorPositionsHeld")
    private Integer priorPositionsHeld;
    @JsonProperty("matchTotals")
    private InstitutionMatchTotals matchTotals;

    /**
     * The <code>filerCik</code> field.
     */
    public String getFilerCik() {
        return filerCik;
    }

    /**
     * The <code>displayName</code> field.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * The <code>urlSlug</code> field.
     */
    public String getUrlSlug() {
        return urlSlug;
    }

    /**
     * The <code>filerCategory</code> field.
     */
    public String getFilerCategory() {
        return filerCategory;
    }

    /**
     * Equity portfolio value in USD.
     */
    public Double getTotalValueUsd() {
        return totalValueUsd;
    }

    /**
     * Full row count, including synthetic SOLD_OUT rows.
     */
    public Integer getHoldingsCount() {
        return holdingsCount;
    }

    /**
     * Latest report's ISO calendar day (YYYY-MM-DD).
     */
    public String getLatestReportDate() {
        return latestReportDate;
    }

    /**
     * The <code>quartersTracked</code> field.
     */
    public Integer getQuartersTracked() {
        return quartersTracked;
    }

    /**
     * The <code>newPositions</code> field.
     */
    public Integer getNewPositions() {
        return newPositions;
    }

    /**
     * The <code>increasedPositions</code> field.
     */
    public Integer getIncreasedPositions() {
        return increasedPositions;
    }

    /**
     * The <code>decreasedPositions</code> field.
     */
    public Integer getDecreasedPositions() {
        return decreasedPositions;
    }

    /**
     * The <code>soldOutPositions</code> field.
     */
    public Integer getSoldOutPositions() {
        return soldOutPositions;
    }

    /**
     * <code>AVAILABLE</code> when the position counts and each holding's change fields compare with
     * the immediately preceding quarter; other values mean they are not a quarter-over-quarter
     * comparison.
     */
    public String getComparisonStatus() {
        return comparisonStatus;
    }

    /**
     * The preceding quarter used for changes (ISO date); absent when none applies.
     */
    public String getComparisonReportDate() {
        return comparisonReportDate;
    }

    /**
     * The filer that now reports this filer's 13F book (named on a 13F-NT). Absent otherwise.
     */
    public InstitutionFilerRef getSuccessor() {
        return successor;
    }

    /**
     * The filers whose books this filer took over. Absent when there are none.
     */
    public List<InstitutionFilerRef> getPredecessors() {
        return predecessors;
    }

    /**
     * The <code>multiCikRollup</code> field.
     */
    public Boolean getMultiCikRollup() {
        return multiCikRollup;
    }

    /**
     * The <code>childCikCount</code> field.
     */
    public Integer getChildCikCount() {
        return childCikCount;
    }

    /**
     * The <code>childCiks</code> field.
     */
    public List<String> getChildCiks() {
        return childCiks;
    }

    /**
     * The <code>holdings</code> field.
     */
    public List<InstitutionHolding> getHoldings() {
        return holdings;
    }

    /**
     * Long put and call legs disclosed on the same 13F, largest notional first. PRO only, and
     * absent when the filer disclosed no option legs.
     */
    public List<InstitutionOptionPosition> getOptionPositions() {
        return optionPositions;
    }

    /**
     * The <code>returnedCount</code> field.
     */
    public Integer getReturnedCount() {
        return returnedCount;
    }

    /**
     * The <code>offset</code> field.
     */
    public Integer getOffset() {
        return offset;
    }

    /**
     * max(0, holdingsCount - soldOutPositions), for the full portfolio on every tier.
     */
    public Integer getPositionsHeld() {
        return positionsHeld;
    }

    /**
     * Equity value of the comparison filing. Present only when <code>comparisonStatus</code> is
     * <code>AVAILABLE</code>.
     */
    public Double getPriorTotalValueUsd() {
        return priorTotalValueUsd;
    }

    /**
     * Positions held in the comparison filing. Present only when <code>comparisonStatus</code> is
     * <code>AVAILABLE</code>.
     */
    public Integer getPriorPositionsHeld() {
        return priorPositionsHeld;
    }

    /**
     * Present only on a filtered page: totals over every matching holding, not just the page.
     */
    public InstitutionMatchTotals getMatchTotals() {
        return matchTotals;
    }
}
