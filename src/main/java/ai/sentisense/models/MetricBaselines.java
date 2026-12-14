package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * Response of <code>entityMetrics().getBaselines()</code>: weekly baselines for one entity's metric.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class MetricBaselines extends ApiObject {
    @JsonProperty("metricType")
    private String metricType;
    @JsonProperty("availableBaselines")
    private List<String> availableBaselines;
    @JsonProperty("defaultBaseline")
    private String defaultBaseline;
    @JsonProperty("showByDefault")
    private Boolean showByDefault;
    @JsonProperty("baselines")
    private Map<String, MetricBaseline> baselines;

    /**
     * The metric queried, as given.
     */
    public String getMetricType() {
        return metricType;
    }

    /**
     * The baseline types this response carries, a key of <code>baselines</code> each; empty when
     * none has been computed.
     */
    public List<String> getAvailableBaselines() {
        return availableBaselines;
    }

    /**
     * The baseline to show first: <code>"HISTORICAL_WEEKLY"</code>.
     */
    public String getDefaultBaseline() {
        return defaultBaseline;
    }

    /**
     * A display hint for charts: whether to draw the baseline without the reader asking.
     */
    public Boolean getShowByDefault() {
        return showByDefault;
    }

    /**
     * Baseline type (<code>"HISTORICAL_WEEKLY"</code> or <code>"PEER_WEEKLY"</code>) to baseline. A
     * type is absent when no baseline has been computed for it yet.
     */
    public Map<String, MetricBaseline> getBaselines() {
        return baselines;
    }
}
