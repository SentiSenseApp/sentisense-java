package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One company that reported inside the recent window.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class RecentEarningsEntry extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("fiscalPeriod")
    private String fiscalPeriod;
    @JsonProperty("reportDate")
    private String reportDate;
    @JsonProperty("headline")
    private String headline;
    @JsonProperty("hasTranscriptSummary")
    private Boolean hasTranscriptSummary;
    @JsonProperty("generatedAt")
    private Long generatedAt;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Display fiscal period, e.g. <code>"Q2 FY2026"</code>.
     */
    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    /**
     * Date the results were reported, ISO calendar day <code>"YYYY-MM-DD"</code>.
     */
    public String getReportDate() {
        return reportDate;
    }

    /**
     * The <code>headline</code> field.
     */
    public String getHeadline() {
        return headline;
    }

    /**
     * True when a summary of the earnings call exists for this quarter.
     */
    public Boolean getHasTranscriptSummary() {
        return hasTranscriptSummary;
    }

    /**
     * Latest content written for this quarter, epoch seconds.
     */
    public Long getGeneratedAt() {
        return generatedAt;
    }
}
