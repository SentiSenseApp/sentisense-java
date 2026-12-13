package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Consensus EPS estimate for one forward period.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystEstimate extends ApiObject {
    @JsonProperty("periodLabel")
    private String periodLabel;
    @JsonProperty("periodType")
    private String periodType;
    @JsonProperty("fiscalPeriodEnd")
    private String fiscalPeriodEnd;
    @JsonProperty("fiscalQuarter")
    private String fiscalQuarter;
    @JsonProperty("calendarPeriod")
    private String calendarPeriod;
    @JsonProperty("estimateLow")
    private Double estimateLow;
    @JsonProperty("estimateMean")
    private Double estimateMean;
    @JsonProperty("estimateHigh")
    private Double estimateHigh;
    @JsonProperty("numberOfAnalysts")
    private Integer numberOfAnalysts;
    @JsonProperty("revenueLow")
    private Double revenueLow;
    @JsonProperty("revenueMean")
    private Double revenueMean;
    @JsonProperty("revenueHigh")
    private Double revenueHigh;
    @JsonProperty("numberOfAnalystsRevenue")
    private Integer numberOfAnalystsRevenue;

    /**
     * Period label as sent by the API: usually a date such as <code>"2026-10-29"</code> for the
     * current quarter (a relative code such as <code>"0q"</code> when no date is known yet), a
     * relative code such as <code>"+1q"</code>, <code>"0y"</code> or <code>"+1y"</code> otherwise. Use
     * <code>periodType</code> to tell periods apart.
     */
    public String getPeriodLabel() {
        return periodLabel;
    }

    /**
     * The <code>periodType</code> field.
     */
    public String getPeriodType() {
        return periodType;
    }

    /**
     * Last day of the fiscal period the row estimates, ISO <code>"YYYY-MM-DD"</code>, in the company's
     * own fiscal calendar. <code>null</code> when not known. Absent on older responses.
     */
    public String getFiscalPeriodEnd() {
        return fiscalPeriodEnd;
    }

    /**
     * Fiscal quarter the row estimates, in the company's own fiscal calendar, such as <code>"Q3
     * 2026"</code>: the same label as <code>fiscalQuarter</code> on the earnings calendar. Quarter
     * rows only: <code>null</code> on the year rows, and <code>null</code> when the quarter is not
     * established. Absent on older responses.
     */
    public String getFiscalQuarter() {
        return fiscalQuarter;
    }

    /**
     * Month and year in which the estimated quarter ends, such as <code>"Jan 2027"</code>, read from
     * the row's fiscal period end. A quarter that closes in the first days of a month (a 52/53-week
     * year) names that month. Quarter rows only: <code>null</code> on the year rows, and
     * <code>null</code> when not established. Absent on older responses.
     */
    public String getCalendarPeriod() {
        return calendarPeriod;
    }

    /**
     * Lowest analyst EPS estimate for the period.
     */
    public Double getEstimateLow() {
        return estimateLow;
    }

    /**
     * Mean analyst EPS estimate for the period.
     */
    public Double getEstimateMean() {
        return estimateMean;
    }

    /**
     * Highest analyst EPS estimate for the period.
     */
    public Double getEstimateHigh() {
        return estimateHigh;
    }

    /**
     * Analysts contributing to the estimate.
     */
    public Integer getNumberOfAnalysts() {
        return numberOfAnalysts;
    }

    /**
     * Lowest analyst revenue estimate for the period, in US dollars (absolute, not millions).
     * <code>null</code> when the row carries no revenue estimate, which includes every company that
     * does not report in US dollars. Absent on older responses.
     */
    public Double getRevenueLow() {
        return revenueLow;
    }

    /**
     * Mean analyst revenue estimate, in US dollars. Same <code>null</code> rule as
     * <code>revenueLow</code>.
     */
    public Double getRevenueMean() {
        return revenueMean;
    }

    /**
     * Highest analyst revenue estimate, in US dollars. Same <code>null</code> rule as
     * <code>revenueLow</code>.
     */
    public Double getRevenueHigh() {
        return revenueHigh;
    }

    /**
     * Analysts contributing a revenue estimate, counted separately from <code>numberOfAnalysts</code>.
     * Same <code>null</code> rule as <code>revenueLow</code>.
     */
    public Integer getNumberOfAnalystsRevenue() {
        return numberOfAnalystsRevenue;
    }
}
