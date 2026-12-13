package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>ServingMetric</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ServingMetric extends ApiObject {
    @JsonProperty("timestamp")
    private Long timestamp;
    @JsonProperty("metricType")
    private String metricType;
    @JsonProperty("metricValue")
    private ServingMetricValue metricValue;
    @JsonProperty("value")
    private Double value;

    /**
     * Unix timestamp in milliseconds.
     */
    public Long getTimestamp() {
        return timestamp;
    }

    /**
     * The metric type, e.g. "SENTIMENT" or "MENTIONS".
     */
    public String getMetricType() {
        return metricType;
    }

    /**
     * The full metric value, including the stats block. For just the scalar, prefer the flat
     * <code>value</code> field below; this nests the scalar at <code>metricValue.value</code> (count
     * metrics) or <code>metricValue.value.value</code> (value metrics, e.g. sentiment polarity).
     */
    public ServingMetricValue getMetricValue() {
        return metricValue;
    }

    /**
     * The flattened scalar reading for this point: the polarity for a <code>sentiment</code> metric,
     * the count for <code>mentions</code>. Populated on the wire, so prefer it over walking
     * <code>metricValue</code>. Absent when the point has no reading (treat as "no reading", not
     * <code>0</code>).
     */
    public Double getValue() {
        return value;
    }
}
