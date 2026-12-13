package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The trailing P/E at the latest price, in <code>FundamentalsPe.getTrailing()</code>: the price
 * over diluted GAAP EPS for the last twelve months.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FundamentalsPeTrailing extends ApiObject {
    @JsonProperty("basis")
    private String basis;
    @JsonProperty("method")
    private String method;
    @JsonProperty("priceAsOf")
    private Long priceAsOf;
    @JsonProperty("epsTTM")
    private Double epsTTM;
    @JsonProperty("peRatio")
    private Double peRatio;
    @JsonProperty("notMeaningful")
    private Boolean notMeaningful;
    @JsonProperty("periodEndDate")
    private String periodEndDate;
    @JsonProperty("q4Derived")
    private Boolean q4Derived;
    @JsonProperty("statementsOverdue")
    private Boolean statementsOverdue;
    @JsonProperty("unavailableReason")
    private String unavailableReason;

    /**
     * <code>"GAAP_DILUTED"</code>.
     */
    public String getBasis() {
        return basis;
    }

    /**
     * <code>"TTM_QUARTERS_Q4_FROM_10K"</code>.
     */
    public String getMethod() {
        return method;
    }

    /**
     * When the price is from, Unix milliseconds; <code>null</code> when the price is undated, as
     * outside regular hours.
     */
    public Long getPriceAsOf() {
        return priceAsOf;
    }

    /**
     * Trailing twelve-month diluted EPS on today's share basis; <code>null</code> without a twelve-
     * month window.
     */
    public Double getEpsTTM() {
        return epsTTM;
    }

    /**
     * <code>null</code> when <code>notMeaningful</code> is true or <code>unavailableReason</code>
     * is set.
     */
    public Double getPeRatio() {
        return peRatio;
    }

    /**
     * True when <code>epsTTM</code> is at or below zero, or the ratio would be above 1,000.
     */
    public Boolean getNotMeaningful() {
        return notMeaningful;
    }

    /**
     * Last day of the newest period in the window, <code>"YYYY-MM-DD"</code>.
     */
    public String getPeriodEndDate() {
        return periodEndDate;
    }

    /**
     * True when the window's fourth quarter is the annual report's EPS minus the first three
     * quarters.
     */
    public Boolean getQ4Derived() {
        return q4Derived;
    }

    /**
     * True when the company's next report after <code>periodEndDate</code> is past its filing
     * deadline.
     */
    public Boolean getStatementsOverdue() {
        return statementsOverdue;
    }

    /**
     * Why there is no figure, e.g. <code>"NO_STATEMENTS"</code> or
     * <code>"NON_USD_STATEMENTS"</code>; <code>null</code> when there is one.
     */
    public String getUnavailableReason() {
        return unavailableReason;
    }
}
