package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>EarningsEvent</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarningsEvent extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("earningsDate")
    private String earningsDate;
    @JsonProperty("earningsTime")
    private String earningsTime;
    @JsonProperty("callTime")
    private String callTime;
    @JsonProperty("webcastUrl")
    private String webcastUrl;
    @JsonProperty("fiscalQuarter")
    private String fiscalQuarter;
    @JsonProperty("confirmed")
    private Boolean confirmed;
    @JsonProperty("estimatedEps")
    private Double estimatedEps;
    @JsonProperty("estimatedRevenue")
    private Double estimatedRevenue;
    @JsonProperty("actualEps")
    private Double actualEps;
    @JsonProperty("actualRevenue")
    private Double actualRevenue;
    @JsonProperty("epsSurprisePct")
    private Double epsSurprisePct;
    @JsonProperty("revenueSurprisePct")
    private Double revenueSurprisePct;
    @JsonProperty("epsBasis")
    private String epsBasis;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>companyName</code> field.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Report date, ISO calendar day "YYYY-MM-DD".
     */
    public String getEarningsDate() {
        return earningsDate;
    }

    /**
     * Session timing.
     */
    public String getEarningsTime() {
        return earningsTime;
    }

    /**
     * Start of the earnings conference call as the company's own announcement states it: an ISO 8601
     * date-time with the UTC offset, e.g. "2026-11-19T10:00:00-05:00". It is an ISO string, not epoch
     * seconds (an exception to the usual timestamp convention). It can fall on the day after
     * <code>earningsDate</code> (a release after the close, a call the next morning). Null when the
     * row is not confirmed, the announcement gives no time, or the company holds no call. Never
     * derived from <code>earningsTime</code>.
     */
    public String getCallTime() {
        return callTime;
    }

    /**
     * The https link the company's announcement gives for the call's webcast; null when it gives none.
     * Some links need a free registration, and some go live only shortly before the call. Filled only
     * on confirmed rows.
     */
    public String getWebcastUrl() {
        return webcastUrl;
    }

    /**
     * Fiscal period label (e.g. "Q2 2026"), nullable.
     */
    public String getFiscalQuarter() {
        return fiscalQuarter;
    }

    /**
     * Whether the company has confirmed the date (vs. estimated/projected).
     */
    public Boolean getConfirmed() {
        return confirmed;
    }

    /**
     * Consensus EPS estimate, nullable.
     */
    public Double getEstimatedEps() {
        return estimatedEps;
    }

    /**
     * Consensus revenue estimate, nullable.
     */
    public Double getEstimatedRevenue() {
        return estimatedRevenue;
    }

    /**
     * Reported EPS; null until the company reports.
     */
    public Double getActualEps() {
        return actualEps;
    }

    /**
     * Reported revenue; null until the company reports.
     */
    public Double getActualRevenue() {
        return actualRevenue;
    }

    /**
     * EPS surprise in percent, (actual - estimate) / abs(estimate) * 100; null if either side is
     * missing or the estimate is 0.
     */
    public Double getEpsSurprisePct() {
        return epsSurprisePct;
    }

    /**
     * Revenue surprise in percent, same formula as epsSurprisePct.
     */
    public Double getRevenueSurprisePct() {
        return revenueSurprisePct;
    }

    /**
     * Basis of actualEps against the company's filed GAAP EPS for the quarter; null until the company
     * reports.
     */
    public String getEpsBasis() {
        return epsBasis;
    }
}
