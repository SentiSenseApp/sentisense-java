package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One filing of an institution's 13F book.
 *
 * <p>Fields marked "AVAILABLE only" are absent unless <code>comparisonStatus</code> is
 * <code>AVAILABLE</code>, meaning the filing compares with the immediately preceding quarter.
 * Absent, never zero: a zero would claim the institution did not trade. The flow figures are
 * estimates from two quarter-end snapshots, not reported cash flow.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionHistoryQuarter extends ApiObject {
    @JsonProperty("reportDate")
    private String reportDate;
    @JsonProperty("value")
    private String value;
    @JsonProperty("label")
    private String label;
    @JsonProperty("status")
    private String status;
    @JsonProperty("comparisonStatus")
    private String comparisonStatus;
    @JsonProperty("comparisonReportDate")
    private String comparisonReportDate;
    @JsonProperty("totalValueUsd")
    private Double totalValueUsd;
    @JsonProperty("positionsHeld")
    private Integer positionsHeld;
    @JsonProperty("top10Pct")
    private Double top10Pct;
    @JsonProperty("newPositions")
    private Integer newPositions;
    @JsonProperty("increasedPositions")
    private Integer increasedPositions;
    @JsonProperty("decreasedPositions")
    private Integer decreasedPositions;
    @JsonProperty("soldOutPositions")
    private Integer soldOutPositions;
    @JsonProperty("boughtUsd")
    private Double boughtUsd;
    @JsonProperty("trimmedUsd")
    private Double trimmedUsd;
    @JsonProperty("exitedUsd")
    private Double exitedUsd;
    @JsonProperty("netFlowUsd")
    private Double netFlowUsd;
    @JsonProperty("priceEffectUsd")
    private Double priceEffectUsd;

    /**
     * Quarter end, ISO date (<code>YYYY-MM-DD</code>).
     */
    public String getReportDate() {
        return reportDate;
    }

    /**
     * Quarter id in <code>YYYYQN</code> form, e.g. <code>"2026Q2"</code>.
     */
    public String getValue() {
        return value;
    }

    /**
     * Display label, e.g. <code>"Q2 2026"</code>.
     */
    public String getLabel() {
        return label;
    }

    /**
     * <code>settled</code> once the quarter's filing deadline has passed, <code>filing</code> before.
     */
    public String getStatus() {
        return status;
    }

    /**
     * <code>AVAILABLE</code>, or one of the other values documented for the institution detail.
     */
    public String getComparisonStatus() {
        return comparisonStatus;
    }

    /**
     * The preceding quarter used for the comparison; absent when none applies.
     */
    public String getComparisonReportDate() {
        return comparisonReportDate;
    }

    /**
     * Reported equity value of the filing, in US dollars.
     */
    public Double getTotalValueUsd() {
        return totalValueUsd;
    }

    /**
     * Equity positions held.
     */
    public Integer getPositionsHeld() {
        return positionsHeld;
    }

    /**
     * Share of <code>totalValueUsd</code> in the ten largest positions, in percent.
     */
    public Double getTop10Pct() {
        return top10Pct;
    }

    /**
     * AVAILABLE only. Positions opened.
     */
    public Integer getNewPositions() {
        return newPositions;
    }

    /**
     * AVAILABLE only. Positions added to.
     */
    public Integer getIncreasedPositions() {
        return increasedPositions;
    }

    /**
     * AVAILABLE only. Positions trimmed.
     */
    public Integer getDecreasedPositions() {
        return decreasedPositions;
    }

    /**
     * AVAILABLE only. Positions exited.
     */
    public Integer getSoldOutPositions() {
        return soldOutPositions;
    }

    /**
     * AVAILABLE only. Shares added (new and increased positions) valued at this filing's prices.
     */
    public Double getBoughtUsd() {
        return boughtUsd;
    }

    /**
     * AVAILABLE only. Shares sold from positions still held, valued at this filing's prices.
     */
    public Double getTrimmedUsd() {
        return trimmedUsd;
    }

    /**
     * AVAILABLE only. Positions exited, at the previous filing's value.
     */
    public Double getExitedUsd() {
        return exitedUsd;
    }

    /**
     * AVAILABLE only. <code>boughtUsd - trimmedUsd - exitedUsd</code>.
     */
    public Double getNetFlowUsd() {
        return netFlowUsd;
    }

    /**
     * AVAILABLE only. The change in <code>totalValueUsd</code> since the previous filing minus
     * <code>netFlowUsd</code>: the remainder after trading, mostly price moves. It also absorbs
     * rounding, the different price bases of exits (previous filing) and trades (this filing), and
     * positions whose change could not be restated.
     */
    public Double getPriceEffectUsd() {
        return priceEffectUsd;
    }
}
