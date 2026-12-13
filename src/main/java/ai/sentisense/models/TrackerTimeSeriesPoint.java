package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One point on a time series for a <code>viewType: "timeseries"</code> tracker.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackerTimeSeriesPoint extends ApiObject {
    @JsonProperty("date")
    private String date;
    @JsonProperty("label")
    private String label;
    @JsonProperty("values")
    private List<TrackerMetricValue> values;

    /**
     * Free-form date string; trackers pick the granularity.
     */
    public String getDate() {
        return date;
    }

    /**
     * The <code>label</code> field.
     */
    public String getLabel() {
        return label;
    }

    /**
     * The <code>values</code> field.
     */
    public List<TrackerMetricValue> getValues() {
        return values;
    }
}
