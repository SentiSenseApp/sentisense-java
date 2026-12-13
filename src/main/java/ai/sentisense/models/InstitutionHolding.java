package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One row of an institution detail's <code>holdings</code>.
 *
 * <p><code>priorValueUsd</code>, <code>priorPortfolioWeight</code> and <code>estimatedFlowUsd</code>
 * are present only when the detail's <code>comparisonStatus</code> is <code>AVAILABLE</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionHolding extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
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
    @JsonProperty("portfolioWeight")
    private Double portfolioWeight;
    @JsonProperty("priorValueUsd")
    private Double priorValueUsd;
    @JsonProperty("priorPortfolioWeight")
    private Double priorPortfolioWeight;
    @JsonProperty("estimatedFlowUsd")
    private Double estimatedFlowUsd;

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
     * The <code>shares</code> field.
     */
    public Double getShares() {
        return shares;
    }

    /**
     * Position value in USD.
     */
    public Double getValueUsd() {
        return valueUsd;
    }

    /**
     * <code>NEW</code>, <code>INCREASED</code>, <code>DECREASED</code>, <code>SOLD_OUT</code> or
     * <code>UNCHANGED</code>.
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
     * Weight in the filer's portfolio, in percent.
     */
    public Double getPortfolioWeight() {
        return portfolioWeight;
    }

    /**
     * This ticker's value in the comparison filing; <code>0</code> for a <code>NEW</code> position.
     */
    public Double getPriorValueUsd() {
        return priorValueUsd;
    }

    /**
     * This ticker's weight in the comparison filing, in percent.
     */
    public Double getPriorPortfolioWeight() {
        return priorPortfolioWeight;
    }

    /**
     * Estimated dollars bought (positive) or sold (negative): an estimate from two quarter-end
     * snapshots, not a reported trade. Absent when the holding has no <code>changeType</code>.
     */
    public Double getEstimatedFlowUsd() {
        return estimatedFlowUsd;
    }
}
