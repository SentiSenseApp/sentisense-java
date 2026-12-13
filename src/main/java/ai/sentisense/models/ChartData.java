package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response model <code>ChartData</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChartData extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("timeframe")
    private String timeframe;
    @JsonProperty("data")
    private List<ChartDataPoint> data;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>timeframe</code> field.
     */
    public String getTimeframe() {
        return timeframe;
    }

    /**
     * The <code>data</code> field.
     */
    public List<ChartDataPoint> getData() {
        return data;
    }
}
