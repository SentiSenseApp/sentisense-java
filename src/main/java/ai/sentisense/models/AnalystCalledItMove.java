package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Factual call history as recorded when a stock moved 20% or more over five sessions.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystCalledItMove extends ApiObject {
    @JsonProperty("insightId")
    private String insightId;
    @JsonProperty("generatedAt")
    private Long generatedAt;
    @JsonProperty("moveStartDate")
    private String moveStartDate;
    @JsonProperty("moveEndDate")
    private String moveEndDate;
    @JsonProperty("movePct")
    private Double movePct;
    @JsonProperty("moveWindowSessions")
    private Integer moveWindowSessions;
    @JsonProperty("lookbackDays")
    private Integer lookbackDays;
    @JsonProperty("coveringFirms")
    private Integer coveringFirms;
    @JsonProperty("revisedWithMove")
    private Integer revisedWithMove;
    @JsonProperty("revisedAgainstMove")
    private Integer revisedAgainstMove;
    @JsonProperty("leftUnchanged")
    private Integer leftUnchanged;
    @JsonProperty("calls")
    private List<AnalystCalledItCall> calls;

    /**
     * The <code>insightId</code> field.
     */
    public String getInsightId() {
        return insightId;
    }

    /**
     * When the observation was generated, in epoch seconds.
     */
    public Long getGeneratedAt() {
        return generatedAt;
    }

    /**
     * First session date, <code>"YYYY-MM-DD"</code>.
     */
    public String getMoveStartDate() {
        return moveStartDate;
    }

    /**
     * Last session date, <code>"YYYY-MM-DD"</code>.
     */
    public String getMoveEndDate() {
        return moveEndDate;
    }

    /**
     * The <code>movePct</code> field.
     */
    public Double getMovePct() {
        return movePct;
    }

    /**
     * The <code>moveWindowSessions</code> field.
     */
    public Integer getMoveWindowSessions() {
        return moveWindowSessions;
    }

    /**
     * The <code>lookbackDays</code> field.
     */
    public Integer getLookbackDays() {
        return lookbackDays;
    }

    /**
     * Move-level counts remain intact in a free preview.
     */
    public Integer getCoveringFirms() {
        return coveringFirms;
    }

    /**
     * The <code>revisedWithMove</code> field.
     */
    public Integer getRevisedWithMove() {
        return revisedWithMove;
    }

    /**
     * The <code>revisedAgainstMove</code> field.
     */
    public Integer getRevisedAgainstMove() {
        return revisedAgainstMove;
    }

    /**
     * The <code>leftUnchanged</code> field.
     */
    public Integer getLeftUnchanged() {
        return leftUnchanged;
    }

    /**
     * PRO: all recorded calls. FREE: up to five on the newest move.
     */
    public List<AnalystCalledItCall> getCalls() {
        return calls;
    }
}
