package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * A notable event (outbreak, disruption, enforcement action).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackerEvent extends ApiObject {
    @JsonProperty("id")
    private String id;
    @JsonProperty("title")
    private String title;
    @JsonProperty("status")
    private String status;
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("severity")
    private String severity;
    @JsonProperty("geoIds")
    private List<String> geoIds;
    @JsonProperty("metrics")
    private List<TrackerMetricValue> metrics;
    @JsonProperty("summary")
    private String summary;
    @JsonProperty("sources")
    private List<TrackerSourceRef> sources;

    /**
     * The <code>id</code> field.
     */
    public String getId() {
        return id;
    }

    /**
     * The <code>title</code> field.
     */
    public String getTitle() {
        return title;
    }

    /**
     * The <code>status</code> field.
     */
    public String getStatus() {
        return status;
    }

    /**
     * The <code>asOf</code> field.
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * The <code>severity</code> field.
     */
    public String getSeverity() {
        return severity;
    }

    /**
     * The <code>geoIds</code> field.
     */
    public List<String> getGeoIds() {
        return geoIds;
    }

    /**
     * The <code>metrics</code> field.
     */
    public List<TrackerMetricValue> getMetrics() {
        return metrics;
    }

    /**
     * The <code>summary</code> field.
     */
    public String getSummary() {
        return summary;
    }

    /**
     * The <code>sources</code> field.
     */
    public List<TrackerSourceRef> getSources() {
        return sources;
    }
}
