package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One quarter of a stock's 13F ownership history.
 *
 * <p><code>holderCount</code> and the share and value totals roll multi-filer managers up into one
 * holder the same way <code>institutional().getHolders()</code> does, so a settled quarter here
 * agrees with that quarter's holders response. The flow fields repeat the
 * <code>institutional().getFlows()</code> arithmetic for this one ticker.
 *
 * <p>A quarter with <code>status</code> <code>"filing"</code> holds only the institutions that have
 * filed so far, so its counts and totals are partial.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class HoldersHistoryQuarter extends ApiObject {
    @JsonProperty("reportDate")
    private String reportDate;
    @JsonProperty("value")
    private String value;
    @JsonProperty("label")
    private String label;
    @JsonProperty("status")
    private String status;
    @JsonProperty("pending")
    private Boolean pending;
    @JsonProperty("holderCount")
    private Integer holderCount;
    @JsonProperty("totalInstitutionalShares")
    private Double totalInstitutionalShares;
    @JsonProperty("totalInstitutionalValue")
    private Double totalInstitutionalValue;
    @JsonProperty("sharesOutstanding")
    private Double sharesOutstanding;
    @JsonProperty("institutionalOwnershipPct")
    private Double institutionalOwnershipPct;
    @JsonProperty("netSharesChange")
    private Double netSharesChange;
    @JsonProperty("totalSharesBought")
    private Double totalSharesBought;
    @JsonProperty("totalSharesSold")
    private Double totalSharesSold;
    @JsonProperty("newPositions")
    private Integer newPositions;
    @JsonProperty("increasedPositions")
    private Integer increasedPositions;
    @JsonProperty("decreasedPositions")
    private Integer decreasedPositions;
    @JsonProperty("soldOutPositions")
    private Integer soldOutPositions;
    @JsonProperty("avgClosePrice")
    private Double avgClosePrice;
    @JsonProperty("dollarFlowUsd")
    private Double dollarFlowUsd;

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
     * True while <code>status</code> is <code>filing</code>; same rule as
     * <code>Quarter.pending</code>.
     */
    public Boolean getPending() {
        return pending;
    }

    /**
     * Institutional holders, with multi-filer managers counted once.
     */
    public Integer getHolderCount() {
        return holderCount;
    }

    /**
     * Shares held by all reporting institutions.
     */
    public Double getTotalInstitutionalShares() {
        return totalInstitutionalShares;
    }

    /**
     * Reported value of those shares, in US dollars.
     */
    public Double getTotalInstitutionalValue() {
        return totalInstitutionalValue;
    }

    /**
     * The share class's shares outstanding as last filed on the day the quarter settles (today, while
     * it is still filing). Absent for ADRs and other unsupported security types, when no dated
     * per-class count exists, or when institutions report more than 150% of it, which signals a unit
     * mismatch.
     */
    public Double getSharesOutstanding() {
        return sharesOutstanding;
    }

    /**
     * <code>totalInstitutionalShares</code> as a percent of <code>sharesOutstanding</code>
     * (<code>84.94</code> means 84.94%). Can pass 100 because lent shares are reported by both lender
     * and buyer. Absent whenever <code>sharesOutstanding</code> is.
     */
    public Double getInstitutionalOwnershipPct() {
        return institutionalOwnershipPct;
    }

    /**
     * Shares bought minus shares sold over the quarter, summed across filers.
     */
    public Double getNetSharesChange() {
        return netSharesChange;
    }

    /**
     * Sum of share increases across filers that added or opened a position.
     */
    public Double getTotalSharesBought() {
        return totalSharesBought;
    }

    /**
     * Sum of share decreases across filers that trimmed or reported a zero position, as a positive
     * number.
     */
    public Double getTotalSharesSold() {
        return totalSharesSold;
    }

    /**
     * Filer positions opened this quarter.
     */
    public Integer getNewPositions() {
        return newPositions;
    }

    /**
     * Filer positions added to.
     */
    public Integer getIncreasedPositions() {
        return increasedPositions;
    }

    /**
     * Filer positions trimmed.
     */
    public Integer getDecreasedPositions() {
        return decreasedPositions;
    }

    /**
     * Filers that reported this position at zero shares. A filer that leaves the position out of its
     * filing entirely is not counted here.
     */
    public Integer getSoldOutPositions() {
        return soldOutPositions;
    }

    /**
     * The quarter's average closing price, in US dollars. Absent when the quarter is unpriced.
     */
    public Double getAvgClosePrice() {
        return avgClosePrice;
    }

    /**
     * <code>netSharesChange * avgClosePrice</code>, in US dollars. Absent when
     * <code>avgClosePrice</code> is, never a stand-in zero.
     */
    public Double getDollarFlowUsd() {
        return dollarFlowUsd;
    }
}
