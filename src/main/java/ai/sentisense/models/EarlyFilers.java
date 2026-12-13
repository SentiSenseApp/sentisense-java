package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A newer quarter that is still filing for this ticker, reported beside the selected quarter
 * rather than mixed into its holder rows.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarlyFilers extends ApiObject {
    @JsonProperty("reportDate")
    private String reportDate;
    @JsonProperty("status")
    private String status;
    @JsonProperty("holderCount")
    private Integer holderCount;
    @JsonProperty("distinctFilerCount")
    private Integer distinctFilerCount;
    @JsonProperty("baselineFilerCount")
    private Integer baselineFilerCount;
    @JsonProperty("coveragePct")
    private Double coveragePct;

    /**
     * Quarter end of the filing quarter (ISO date).
     */
    public String getReportDate() {
        return reportDate;
    }

    /**
     * Always <code>filing</code>.
     */
    public String getStatus() {
        return status;
    }

    /**
     * Holder families with a positive position in this ticker so far.
     */
    public Integer getHolderCount() {
        return holderCount;
    }

    /**
     * Distinct filers that have reported for the newer quarter, market-wide.
     */
    public Integer getDistinctFilerCount() {
        return distinctFilerCount;
    }

    /**
     * Distinct filers in the selected settled quarter, market-wide, as a baseline.
     */
    public Integer getBaselineFilerCount() {
        return baselineFilerCount;
    }

    /**
     * Share of this ticker's selected-quarter institutional value held by filers confirmed to have
     * filed for the newer quarter, including filers that have since exited the ticker, as a
     * percentage. Omitted when filing presence or the baseline value is unavailable or does not
     * reconcile.
     */
    public Double getCoveragePct() {
        return coveragePct;
    }
}
