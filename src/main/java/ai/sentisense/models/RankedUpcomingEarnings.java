package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One upcoming company in the earnings ranking.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class RankedUpcomingEarnings extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("earningsDate")
    private String earningsDate;
    @JsonProperty("earningsTime")
    private String earningsTime;
    @JsonProperty("confirmed")
    private Boolean confirmed;
    @JsonProperty("estimatedEps")
    private Double estimatedEps;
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
     * Omitted when the calendar entry carries no company name.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * ISO calendar day <code>"YYYY-MM-DD"</code>.
     */
    public String getEarningsDate() {
        return earningsDate;
    }

    /**
     * Omitted when no timing value is available, which is different from the explicit
     * <code>"unknown"</code>.
     */
    public String getEarningsTime() {
        return earningsTime;
    }

    /**
     * The <code>confirmed</code> field.
     */
    public Boolean getConfirmed() {
        return confirmed;
    }

    /**
     * The <code>estimatedEps</code> field.
     */
    public Double getEstimatedEps() {
        return estimatedEps;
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
