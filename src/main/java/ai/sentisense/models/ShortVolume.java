package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Daily short volume from <code>stocks().getShortVolume()</code>, newest first. An unknown ticker
 * returns an empty <code>dataPoints</code> array and <code>count: 0</code>, not an error.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ShortVolume extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("dataPoints")
    private List<ShortVolumeDataPoint> dataPoints;
    @JsonProperty("count")
    private Integer count;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>dataPoints</code> field.
     */
    public List<ShortVolumeDataPoint> getDataPoints() {
        return dataPoints;
    }

    /**
     * Number of entries in <code>dataPoints</code>.
     */
    public Integer getCount() {
        return count;
    }
}
