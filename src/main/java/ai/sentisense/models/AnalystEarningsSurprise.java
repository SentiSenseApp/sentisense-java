package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Reported EPS against the consensus estimate for one past report.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystEarningsSurprise extends ApiObject {
    @JsonProperty("periodLabel")
    private String periodLabel;
    @JsonProperty("reportDate")
    private String reportDate;
    @JsonProperty("estimateEps")
    private Double estimateEps;
    @JsonProperty("actualEps")
    private Double actualEps;
    @JsonProperty("surprisePercent")
    private Double surprisePercent;
    @JsonProperty("surprisePct")
    private Double surprisePct;

    /**
     * Period label as sent by the API, e.g. <code>"2026-07-30"</code>.
     */
    public String getPeriodLabel() {
        return periodLabel;
    }

    /**
     * ISO date <code>"YYYY-MM-DD"</code> the results were reported.
     */
    public String getReportDate() {
        return reportDate;
    }

    /**
     * Consensus EPS estimate going into the report.
     */
    public Double getEstimateEps() {
        return estimateEps;
    }

    /**
     * Reported EPS.
     */
    public Double getActualEps() {
        return actualEps;
    }

    /**
     * As sent by the API: a fraction rounded to 2 decimals (0.07 = 7%), despite the name.
     */
    public Double getSurprisePercent() {
        return surprisePercent;
    }

    /**
     * Signed true percent: (actualEps - estimateEps) * 100 / abs(estimateEps), rounded half-up to 2
     * decimals. Null when either EPS is missing or the estimate is zero. The legacy surprisePercent
     * fraction is unchanged.
     */
    public Double getSurprisePct() {
        return surprisePct;
    }
}
