package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One trading day in <code>ShortVolume</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ShortVolumeDataPoint extends ApiObject {
    @JsonProperty("shortVolume")
    private Double shortVolume;
    @JsonProperty("totalVolume")
    private Double totalVolume;
    @JsonProperty("shortVolumeRatio")
    private Double shortVolumeRatio;
    @JsonProperty("date")
    private String date;

    /**
     * Shares sold short that day on the reporting venues.
     */
    public Double getShortVolume() {
        return shortVolume;
    }

    /**
     * Total shares traded that day on the same reporting venues, not consolidated volume.
     */
    public Double getTotalVolume() {
        return totalVolume;
    }

    /**
     * <code>shortVolume</code> as percentage points of <code>totalVolume</code>: <code>41.04</code>
     * means 41.04%.
     */
    public Double getShortVolumeRatio() {
        return shortVolumeRatio;
    }

    /**
     * ISO date <code>"YYYY-MM-DD"</code> of the trading day.
     */
    public String getDate() {
        return date;
    }
}
