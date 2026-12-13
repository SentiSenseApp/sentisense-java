package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Standardized envelope every tracker returns. Exactly one of the payload fields
 * (<code>rows</code>, <code>geo</code>, <code>timeSeries</code>) is populated based on
 * <code>viewType</code>; <code>headline</code>, <code>events</code>, <code>signals</code>,
 * <code>sources</code>, and <code>narrative</code> are companion fields that may appear on any
 * tracker.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackerSnapshot extends ApiObject {
    @JsonProperty("trackerId")
    private String trackerId;
    @JsonProperty("scope")
    private String scope;
    @JsonProperty("schemaVersion")
    private String schemaVersion;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("description")
    private String description;
    @JsonProperty("viewType")
    private String viewType;
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("generatedAt")
    private String generatedAt;
    @JsonProperty("generatedBy")
    private String generatedBy;
    @JsonProperty("narrative")
    private String narrative;
    @JsonProperty("headline")
    private List<TrackerHeadlineMetric> headline;
    @JsonProperty("geo")
    private List<TrackerGeoEntry> geo;
    @JsonProperty("timeSeries")
    private List<TrackerTimeSeriesPoint> timeSeries;
    @JsonProperty("rows")
    private List<TrackerTableRow> rows;
    @JsonProperty("events")
    private List<TrackerEvent> events;
    @JsonProperty("signals")
    private List<TrackerSignal> signals;
    @JsonProperty("sources")
    private List<TrackerSourceRef> sources;

    /**
     * The <code>trackerId</code> field.
     */
    public String getTrackerId() {
        return trackerId;
    }

    /**
     * Optional sub-scope (e.g. <code>"us"</code> for hantavirus). Null for unscoped trackers.
     */
    public String getScope() {
        return scope;
    }

    /**
     * The <code>schemaVersion</code> field.
     */
    public String getSchemaVersion() {
        return schemaVersion;
    }

    /**
     * The <code>displayName</code> field.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * The <code>description</code> field.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Renderer hint: <code>"table"</code>, <code>"choropleth"</code>, <code>"timeseries"</code>,
     * <code>"heatmap"</code>.
     */
    public String getViewType() {
        return viewType;
    }

    /**
     * Free-form "data as of" label (typically a quarter, date, or week).
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * The <code>generatedAt</code> field.
     */
    public String getGeneratedAt() {
        return generatedAt;
    }

    /**
     * The <code>generatedBy</code> field.
     */
    public String getGeneratedBy() {
        return generatedBy;
    }

    /**
     * Optional Markdown narrative.
     */
    public String getNarrative() {
        return narrative;
    }

    /**
     * The <code>headline</code> field.
     */
    public List<TrackerHeadlineMetric> getHeadline() {
        return headline;
    }

    /**
     * The <code>geo</code> field.
     */
    public List<TrackerGeoEntry> getGeo() {
        return geo;
    }

    /**
     * The <code>timeSeries</code> field.
     */
    public List<TrackerTimeSeriesPoint> getTimeSeries() {
        return timeSeries;
    }

    /**
     * Populated when <code>viewType === "table"</code>.
     */
    public List<TrackerTableRow> getRows() {
        return rows;
    }

    /**
     * The <code>events</code> field.
     */
    public List<TrackerEvent> getEvents() {
        return events;
    }

    /**
     * The <code>signals</code> field.
     */
    public List<TrackerSignal> getSignals() {
        return signals;
    }

    /**
     * The <code>sources</code> field.
     */
    public List<TrackerSourceRef> getSources() {
        return sources;
    }
}
