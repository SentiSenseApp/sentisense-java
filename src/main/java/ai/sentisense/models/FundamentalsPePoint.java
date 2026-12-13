package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One point of a trailing P/E history, oldest first. The period fields are on quarterly and annual
 * points only, and <code>filingDate</code> is absent when the filing date is unknown.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FundamentalsPePoint extends ApiObject {
    @JsonProperty("date")
    private String date;
    @JsonProperty("epsTTM")
    private Double epsTTM;
    @JsonProperty("peRatio")
    private Double peRatio;
    @JsonProperty("notMeaningful")
    private Boolean notMeaningful;
    @JsonProperty("fiscalYear")
    private String fiscalYear;
    @JsonProperty("fiscalPeriod")
    private String fiscalPeriod;
    @JsonProperty("periodEndDate")
    private String periodEndDate;
    @JsonProperty("filingDate")
    private String filingDate;
    @JsonProperty("q4Derived")
    private Boolean q4Derived;

    /**
     * The session, <code>"YYYY-MM-DD"</code>.
     */
    public String getDate() {
        return date;
    }

    /**
     * Trailing EPS from the filings public before that session.
     */
    public Double getEpsTTM() {
        return epsTTM;
    }

    /**
     * That session's split-adjusted close over <code>epsTTM</code>.
     */
    public Double getPeRatio() {
        return peRatio;
    }

    /**
     * The <code>notMeaningful</code> field.
     */
    public Boolean getNotMeaningful() {
        return notMeaningful;
    }

    /**
     * The period whose filing the point marks, in the labels of
     * <code>getFundamentalsHistory()</code>. Quarterly and annual points only.
     */
    public String getFiscalYear() {
        return fiscalYear;
    }

    /**
     * The fiscal period label, such as <code>"Q3"</code>. Quarterly and annual points only.
     */
    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    /**
     * That period's last day; joins <code>periodEndDate</code> in
     * <code>getFundamentalsHistory()</code>.
     */
    public String getPeriodEndDate() {
        return periodEndDate;
    }

    /**
     * The filing date, <code>"YYYY-MM-DD"</code>; absent when unknown.
     */
    public String getFilingDate() {
        return filingDate;
    }

    /**
     * True when the period's fourth quarter is the annual report's EPS minus the first three
     * quarters.
     */
    public Boolean getQ4Derived() {
        return q4Derived;
    }
}
