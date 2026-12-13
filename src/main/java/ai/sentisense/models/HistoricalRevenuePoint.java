package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One fiscal period in <code>HistoricalRevenue.getDataPoints()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class HistoricalRevenuePoint extends ApiObject {
    @JsonProperty("fiscalPeriod")
    private String fiscalPeriod;
    @JsonProperty("fiscalYear")
    private String fiscalYear;
    @JsonProperty("endDate")
    private String endDate;
    @JsonProperty("filingDate")
    private String filingDate;
    @JsonProperty("revenue")
    private Double revenue;
    @JsonProperty("grossProfit")
    private Double grossProfit;
    @JsonProperty("operatingIncome")
    private Double operatingIncome;
    @JsonProperty("netIncome")
    private Double netIncome;
    @JsonProperty("eps")
    private Double eps;
    @JsonProperty("reportedCurrency")
    private String reportedCurrency;

    /**
     * The <code>fiscalPeriod</code> field.
     */
    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    /**
     * The <code>fiscalYear</code> field.
     */
    public String getFiscalYear() {
        return fiscalYear;
    }

    /**
     * Last day of the period, ISO date <code>"YYYY-MM-DD"</code>.
     */
    public String getEndDate() {
        return endDate;
    }

    /**
     * ISO date <code>"YYYY-MM-DD"</code> the period was filed.
     */
    public String getFilingDate() {
        return filingDate;
    }

    /**
     * The <code>revenue</code> field.
     */
    public Double getRevenue() {
        return revenue;
    }

    /**
     * <code>null</code> for a period whose cost of revenue fails the consistency check.
     */
    public Double getGrossProfit() {
        return grossProfit;
    }

    /**
     * The <code>operatingIncome</code> field.
     */
    public Double getOperatingIncome() {
        return operatingIncome;
    }

    /**
     * The <code>netIncome</code> field.
     */
    public Double getNetIncome() {
        return netIncome;
    }

    /**
     * The <code>eps</code> field.
     */
    public Double getEps() {
        return eps;
    }

    /**
     * The filer's reporting currency for the amounts. Absent when unknown, not implicitly USD.
     */
    public String getReportedCurrency() {
        return reportedCurrency;
    }
}
