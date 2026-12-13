package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/**
 * Distribution data returned by the v2 distribution endpoint.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class MetricDistribution extends ApiObject {
    @JsonProperty("metricType")
    private String metricType;
    @JsonProperty("dimension")
    private String dimension;
    @JsonProperty("distribution")
    private Map<String, Double> distribution;
    @JsonProperty("valueType")
    private String valueType;

    /**
     * The metric queried.
     */
    public String getMetricType() {
        return metricType;
    }

    /**
     * The dimension the metric is broken down by, e.g. "source".
     */
    public String getDimension() {
        return dimension;
    }

    /**
     * Dimension value to a number whose meaning <code>valueType</code> gives. Empty when there is no
     * data.
     */
    public Map<String, Double> getDistribution() {
        return distribution;
    }

    /**
     * <code>"SHARE_PERCENT"</code> for a count metric (mentions, creators): each value is a percentage
     * share of the total, summing to about 100. <code>"MEAN"</code> for a value metric (sentiment):
     * each value is the mean reading on the metric's own scale, never a share.
     */
    public String getValueType() {
        return valueType;
    }
}
