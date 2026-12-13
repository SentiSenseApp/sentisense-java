package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Short interest history from <code>stocks().getShortInterest()</code>, newest first. An unknown
 * ticker returns an empty <code>dataPoints</code> array and <code>count: 0</code>, not an error.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ShortInterest extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("dataPoints")
    private List<ShortInterestDataPoint> dataPoints;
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
    public List<ShortInterestDataPoint> getDataPoints() {
        return dataPoints;
    }

    /**
     * Number of entries in <code>dataPoints</code>.
     */
    public Integer getCount() {
        return count;
    }
}
