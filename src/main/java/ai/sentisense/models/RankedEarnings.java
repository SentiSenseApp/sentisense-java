package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Recently reported and upcoming earnings ranked by importance.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class RankedEarnings extends ApiObject {
    @JsonProperty("asOf")
    private Long asOf;
    @JsonProperty("rankingVersion")
    private String rankingVersion;
    @JsonProperty("reported")
    private RankedEarningsSection<RankedReportedEarnings> reported;
    @JsonProperty("upcoming")
    private RankedEarningsSection<RankedUpcomingEarnings> upcoming;

    /**
     * When the ranking was computed, epoch seconds.
     */
    public Long getAsOf() {
        return asOf;
    }

    /**
     * Revision of the ordering rules.
     */
    public String getRankingVersion() {
        return rankingVersion;
    }

    /**
     * The <code>reported</code> field.
     */
    public RankedEarningsSection<RankedReportedEarnings> getReported() {
        return reported;
    }

    /**
     * The <code>upcoming</code> field.
     */
    public RankedEarningsSection<RankedUpcomingEarnings> getUpcoming() {
        return upcoming;
    }
}
