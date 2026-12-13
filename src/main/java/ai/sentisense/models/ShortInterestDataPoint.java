package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One settlement-date reading in <code>ShortInterest</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ShortInterestDataPoint extends ApiObject {
    @JsonProperty("shortInterest")
    private Double shortInterest;
    @JsonProperty("daysToCover")
    private Double daysToCover;
    @JsonProperty("avgDailyVolume")
    private Double avgDailyVolume;
    @JsonProperty("settlementDate")
    private String settlementDate;

    /**
     * Shares sold short and not yet covered as of <code>settlementDate</code>.
     */
    public Double getShortInterest() {
        return shortInterest;
    }

    /**
     * <code>shortInterest</code> divided by <code>avgDailyVolume</code>: trading days to cover at
     * average volume.
     */
    public Double getDaysToCover() {
        return daysToCover;
    }

    /**
     * Average daily trading volume, in shares.
     */
    public Double getAvgDailyVolume() {
        return avgDailyVolume;
    }

    /**
     * ISO date <code>"YYYY-MM-DD"</code> of the settlement this reading is for.
     */
    public String getSettlementDate() {
        return settlementDate;
    }
}
