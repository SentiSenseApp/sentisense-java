package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One dimension a metric can be broken down by, as listed by
 * <code>entityMetrics().getSlices()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class MetricSlice extends ApiObject {
    @JsonProperty("metricType")
    private String metricType;
    @JsonProperty("dimension")
    private String dimension;
    @JsonProperty("values")
    private List<String> values;
    @JsonProperty("displayName")
    private String displayName;

    /**
     * The metric the slice applies to.
     */
    public String getMetricType() {
        return metricType;
    }

    /**
     * Dimension key, e.g. <code>"source"</code>.
     */
    public String getDimension() {
        return dimension;
    }

    /**
     * The dimension's values present in the data.
     */
    public List<String> getValues() {
        return values;
    }

    /**
     * Human-readable label for the dimension.
     */
    public String getDisplayName() {
        return displayName;
    }
}
