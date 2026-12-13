package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One recently reported company in the earnings ranking.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class RankedReportedEarnings extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("reportDate")
    private String reportDate;
    @JsonProperty("fiscalPeriod")
    private String fiscalPeriod;
    @JsonProperty("headline")
    private String headline;
    @JsonProperty("hasTranscriptSummary")
    private Boolean hasTranscriptSummary;
    @JsonProperty("estimateEps")
    private Double estimateEps;
    @JsonProperty("actualEps")
    private Double actualEps;
    @JsonProperty("surprisePct")
    private Double surprisePct;
    @JsonProperty("surpriseFlag")
    private String surpriseFlag;
    @JsonProperty("outcome")
    private String outcome;
    @JsonProperty("movePct")
    private Double movePct;
    @JsonProperty("reactionPending")
    private Boolean reactionPending;
    @JsonProperty("liveReactionPct")
    private Double liveReactionPct;
    @JsonProperty("afterHoursReactionPct")
    private Double afterHoursReactionPct;
    @JsonProperty("awaitingConsensus")
    private Boolean awaitingConsensus;
    @JsonProperty("marketCap")
    private Double marketCap;
    @JsonProperty("sentisenseScore7d")
    private Double sentisenseScore7d;
    @JsonProperty("scoreChange7d")
    private Double scoreChange7d;
    @JsonProperty("importance")
    private Double importance;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * ISO calendar day <code>"YYYY-MM-DD"</code>.
     */
    public String getReportDate() {
        return reportDate;
    }

    /**
     * The <code>fiscalPeriod</code> field.
     */
    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    /**
     * The <code>headline</code> field.
     */
    public String getHeadline() {
        return headline;
    }

    /**
     * The <code>hasTranscriptSummary</code> field.
     */
    public Boolean getHasTranscriptSummary() {
        return hasTranscriptSummary;
    }

    /**
     * The <code>estimateEps</code> field.
     */
    public Double getEstimateEps() {
        return estimateEps;
    }

    /**
     * The <code>actualEps</code> field.
     */
    public Double getActualEps() {
        return actualEps;
    }

    /**
     * Signed percent. Omitted when either EPS figure is missing, the estimate is zero, or
     * <code>surpriseFlag</code> is present.
     */
    public Double getSurprisePct() {
        return surprisePct;
    }

    /**
     * Why <code>surprisePct</code> is withheld: <code>"SIGN_FLIP"</code> when the estimate and the
     * reported EPS sit on opposite sides of zero, <code>"OUTSIZED"</code> when the surprise exceeds
     * 100% of the absolute estimate or the estimate is zero. Both nearly always mean the two figures
     * are not on one basis. <code>estimateEps</code>, <code>actualEps</code> and <code>outcome</code>
     * are still served. Absent otherwise.
     */
    public String getSurpriseFlag() {
        return surpriseFlag;
    }

    /**
     * The <code>outcome</code> field.
     */
    public String getOutcome() {
        return outcome;
    }

    /**
     * Signed percent of the reacting session.
     */
    public Double getMovePct() {
        return movePct;
    }

    /**
     * The <code>reactionPending</code> field.
     */
    public Boolean getReactionPending() {
        return reactionPending;
    }

    /**
     * Signed percent, present only while the reacting session is trading.
     */
    public Double getLiveReactionPct() {
        return liveReactionPct;
    }

    /**
     * The extended-hours move in signed percent, against the report day's regular close. Present from
     * 16:00 ET on the report date until the reacting session opens at 09:30 ET (across the weekend for
     * a Friday report), for a company whose calendar entry says it reports after the close, and only
     * while <code>movePct</code> and <code>liveReactionPct</code> are both absent;
     * <code>reactionPending</code> stays true alongside it. Once pre-market trading has begun on the
     * reacting morning it can carry the pre-market move, against the same close. Omitted otherwise.
     * Read it as the extended-hours move, not as the reaction: <code>movePct</code>, which replaces
     * it, covers a different interval.
     */
    public Double getAfterHoursReactionPct() {
        return afterHoursReactionPct;
    }

    /**
     * The <code>awaitingConsensus</code> field.
     */
    public Boolean getAwaitingConsensus() {
        return awaitingConsensus;
    }

    /**
     * US dollars.
     */
    public Double getMarketCap() {
        return marketCap;
    }

    /**
     * 7-day average SentiSense Score. Signed and unbounded.
     */
    public Double getSentisenseScore7d() {
        return sentisenseScore7d;
    }

    /**
     * 7-day average Score minus the 30-day average, in signed score units. Positive means
     * strengthening.
     */
    public Double getScoreChange7d() {
        return scoreChange7d;
    }

    /**
     * Ranking importance from 0 to 1.
     */
    public Double getImportance() {
        return importance;
    }
}
