package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * The trailing P/E over time, in <code>FundamentalsPe.getHistory()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FundamentalsPeHistory extends ApiObject {
    @JsonProperty("range")
    private String range;
    @JsonProperty("interval")
    private String interval;
    @JsonProperty("priceBasis")
    private String priceBasis;
    @JsonProperty("firstDate")
    private String firstDate;
    @JsonProperty("lastDate")
    private String lastDate;
    @JsonProperty("points")
    private List<FundamentalsPePoint> points;

    /**
     * The <code>range</code> used; <code>null</code> when <code>from</code> or <code>to</code> was
     * sent.
     */
    public String getRange() {
        return range;
    }

    /**
     * The <code>interval</code> field.
     */
    public String getInterval() {
        return interval;
    }

    /**
     * <code>"CLOSE_SPLIT_ADJUSTED"</code>.
     */
    public String getPriceBasis() {
        return priceBasis;
    }

    /**
     * Date of the first point; <code>null</code> when there are none.
     */
    public String getFirstDate() {
        return firstDate;
    }

    /**
     * Date of the last point; <code>null</code> when there are none.
     */
    public String getLastDate() {
        return lastDate;
    }

    /**
     * The points, oldest first.
     */
    public List<FundamentalsPePoint> getPoints() {
        return points;
    }
}
