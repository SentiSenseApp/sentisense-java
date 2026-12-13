package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One measured session move following an earnings announcement.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarningsReaction extends ApiObject {
    @JsonProperty("reportDate")
    private String reportDate;
    @JsonProperty("timing")
    private String timing;
    @JsonProperty("priorClose")
    private Double priorClose;
    @JsonProperty("nextClose")
    private Double nextClose;
    @JsonProperty("movePct")
    private Double movePct;

    /**
     * Date the results were announced, ISO calendar day <code>"YYYY-MM-DD"</code>.
     */
    public String getReportDate() {
        return reportDate;
    }

    /**
     * Always present. <code>null</code> means the reacting session was inferred.
     */
    public String getTiming() {
        return timing;
    }

    /**
     * Close immediately before the reaction session.
     */
    public Double getPriorClose() {
        return priorClose;
    }

    /**
     * Close of the reaction session.
     */
    public Double getNextClose() {
        return nextClose;
    }

    /**
     * Signed percent change from <code>priorClose</code> to <code>nextClose</code>.
     */
    public Double getMovePct() {
        return movePct;
    }
}
