package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Per-tracker discovery row returned by <code>client.trackers().list()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackerListing extends ApiObject {
    @JsonProperty("trackerId")
    private String trackerId;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("category")
    private String category;
    @JsonProperty("description")
    private String description;
    @JsonProperty("viewType")
    private String viewType;
    @JsonProperty("accessTier")
    private String accessTier;
    @JsonProperty("methodologyAnchor")
    private String methodologyAnchor;
    @JsonProperty("refreshIntervalSeconds")
    private Integer refreshIntervalSeconds;
    @JsonProperty("canonicalUrl")
    private String canonicalUrl;
    @JsonProperty("filters")
    private List<TrackerFilter> filters;

    /**
     * The <code>trackerId</code> field.
     */
    public String getTrackerId() {
        return trackerId;
    }

    /**
     * The <code>displayName</code> field.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Coarse grouping for hub filtering: <code>"institutional"</code>, <code>"epidemiology"</code>,
     * etc.
     */
    public String getCategory() {
        return category;
    }

    /**
     * Sentence-long subtitle for hub cards + API discovery.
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
     * Access tier: <code>"free"</code> or <code>"pro"</code>. A <code>pro</code> tracker truncates to
     * a free preview for FREE callers; a <code>free</code> tracker returns the full snapshot to
     * everyone.
     */
    public String getAccessTier() {
        return accessTier;
    }

    /**
     * Fragment on <code>/methodology</code> explaining the tracker (e.g.
     * <code>"#institution-rankings"</code>).
     */
    public String getMethodologyAnchor() {
        return methodologyAnchor;
    }

    /**
     * Expected snapshot refresh cadence, in seconds. Informational.
     */
    public Integer getRefreshIntervalSeconds() {
        return refreshIntervalSeconds;
    }

    /**
     * Canonical detail URL (e.g. <code>"/api/v1/trackers/institution-concentration"</code>).
     */
    public String getCanonicalUrl() {
        return canonicalUrl;
    }

    /**
     * What this tracker accepts through <code>client.trackers().get(id, { filter })</code>: one entry
     * per key, each with the complete list of accepted values. Absent on a tracker with no filters.
     */
    public List<TrackerFilter> getFilters() {
        return filters;
    }
}
