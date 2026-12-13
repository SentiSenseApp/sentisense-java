package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>InstitutionalFlow</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionalFlow extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("totalSharesBought")
    private Double totalSharesBought;
    @JsonProperty("totalSharesSold")
    private Double totalSharesSold;
    @JsonProperty("netSharesChange")
    private Double netSharesChange;
    @JsonProperty("newPositions")
    private Integer newPositions;
    @JsonProperty("increasedPositions")
    private Integer increasedPositions;
    @JsonProperty("decreasedPositions")
    private Integer decreasedPositions;
    @JsonProperty("soldOutPositions")
    private Integer soldOutPositions;
    @JsonProperty("indexFundNetChange")
    private Double indexFundNetChange;
    @JsonProperty("hedgeFundNetChange")
    private Double hedgeFundNetChange;
    @JsonProperty("activistNetChange")
    private Double activistNetChange;
    @JsonProperty("pensionNetChange")
    private Double pensionNetChange;
    @JsonProperty("bankNetChange")
    private Double bankNetChange;
    @JsonProperty("insuranceNetChange")
    private Double insuranceNetChange;
    @JsonProperty("mutualFundNetChange")
    private Double mutualFundNetChange;
    @JsonProperty("sovereignWealthNetChange")
    private Double sovereignWealthNetChange;
    @JsonProperty("endowmentNetChange")
    private Double endowmentNetChange;
    @JsonProperty("conglomerateNetChange")
    private Double conglomerateNetChange;
    @JsonProperty("activistActivity")
    private Boolean activistActivity;
    @JsonProperty("reportDate")
    private String reportDate;
    @JsonProperty("avgClosePrice")
    private Double avgClosePrice;
    @JsonProperty("dollarFlowUsd")
    private Double dollarFlowUsd;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>companyName</code> field.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * The <code>totalSharesBought</code> field.
     */
    public Double getTotalSharesBought() {
        return totalSharesBought;
    }

    /**
     * The <code>totalSharesSold</code> field.
     */
    public Double getTotalSharesSold() {
        return totalSharesSold;
    }

    /**
     * The <code>netSharesChange</code> field.
     */
    public Double getNetSharesChange() {
        return netSharesChange;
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
     * The <code>indexFundNetChange</code> field.
     */
    public Double getIndexFundNetChange() {
        return indexFundNetChange;
    }

    /**
     * The <code>hedgeFundNetChange</code> field.
     */
    public Double getHedgeFundNetChange() {
        return hedgeFundNetChange;
    }

    /**
     * Net share change contributed by each remaining filer category this quarter.
     */
    public Double getActivistNetChange() {
        return activistNetChange;
    }

    /**
     * The <code>pensionNetChange</code> field.
     */
    public Double getPensionNetChange() {
        return pensionNetChange;
    }

    /**
     * The <code>bankNetChange</code> field.
     */
    public Double getBankNetChange() {
        return bankNetChange;
    }

    /**
     * The <code>insuranceNetChange</code> field.
     */
    public Double getInsuranceNetChange() {
        return insuranceNetChange;
    }

    /**
     * The <code>mutualFundNetChange</code> field.
     */
    public Double getMutualFundNetChange() {
        return mutualFundNetChange;
    }

    /**
     * The <code>sovereignWealthNetChange</code> field.
     */
    public Double getSovereignWealthNetChange() {
        return sovereignWealthNetChange;
    }

    /**
     * The <code>endowmentNetChange</code> field.
     */
    public Double getEndowmentNetChange() {
        return endowmentNetChange;
    }

    /**
     * The <code>conglomerateNetChange</code> field.
     */
    public Double getConglomerateNetChange() {
        return conglomerateNetChange;
    }

    /**
     * The <code>activistActivity</code> field.
     */
    public Boolean getActivistActivity() {
        return activistActivity;
    }

    /**
     * The <code>reportDate</code> field.
     */
    public String getReportDate() {
        return reportDate;
    }

    /**
     * Quarterly average closing price used to weight the dollar flow. Null when no price is cached for
     * this (quarter, ticker) yet.
     */
    public Double getAvgClosePrice() {
        return avgClosePrice;
    }

    /**
     * Dollar-weighted net flow: <code>netSharesChange × avgClosePrice</code>. 0 when
     * <code>avgClosePrice</code> is missing, so fall back to displaying <code>netSharesChange</code>.
     */
    public Double getDollarFlowUsd() {
        return dollarFlowUsd;
    }
}
