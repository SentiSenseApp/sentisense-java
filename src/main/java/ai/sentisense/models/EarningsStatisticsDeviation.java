package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Signed differences from the trailing baseline.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarningsStatisticsDeviation extends ApiObject {
    @JsonProperty("beatRate")
    private Double beatRate;
    @JsonProperty("beatsFellRate")
    private Double beatsFellRate;
    @JsonProperty("beatRateIsMaterial")
    private Boolean beatRateIsMaterial;
    @JsonProperty("beatsFellRateIsMaterial")
    private Boolean beatsFellRateIsMaterial;

    /**
     * The <code>beatRate</code> field.
     */
    public Double getBeatRate() {
        return beatRate;
    }

    /**
     * The <code>beatsFellRate</code> field.
     */
    public Double getBeatsFellRate() {
        return beatsFellRate;
    }

    /**
     * The <code>beatRateIsMaterial</code> field.
     */
    public Boolean getBeatRateIsMaterial() {
        return beatRateIsMaterial;
    }

    /**
     * The <code>beatsFellRateIsMaterial</code> field.
     */
    public Boolean getBeatsFellRateIsMaterial() {
        return beatsFellRateIsMaterial;
    }
}
