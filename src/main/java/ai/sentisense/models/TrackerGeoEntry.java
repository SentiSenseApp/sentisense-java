package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One geographic row for a <code>viewType: "choropleth"</code> tracker.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackerGeoEntry extends ApiObject {
    @JsonProperty("geoId")
    private String geoId;
    @JsonProperty("isoCode")
    private String isoCode;
    @JsonProperty("fips")
    private String fips;
    @JsonProperty("name")
    private String name;
    @JsonProperty("metrics")
    private List<TrackerMetricValue> metrics;
    @JsonProperty("lastEvent")
    private LastEvent lastEvent;

    /**
     * The <code>geoId</code> field.
     */
    public String getGeoId() {
        return geoId;
    }

    /**
     * Two-letter ISO country code, when applicable.
     */
    public String getIsoCode() {
        return isoCode;
    }

    /**
     * FIPS code with leading zeros preserved (e.g. <code>"06"</code>), when applicable.
     */
    public String getFips() {
        return fips;
    }

    /**
     * The <code>name</code> field.
     */
    public String getName() {
        return name;
    }

    /**
     * The <code>metrics</code> field.
     */
    public List<TrackerMetricValue> getMetrics() {
        return metrics;
    }

    /**
     * The <code>lastEvent</code> field.
     */
    public LastEvent getLastEvent() {
        return lastEvent;
    }

    /** An entry of the inline object type on <code>TrackerGeoEntry</code>. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class LastEvent extends ApiObject {
        @JsonProperty("date")
        private String date;
        @JsonProperty("url")
        private String url;
        @JsonProperty("summary")
        private String summary;

        /**
         * The <code>date</code> field.
         */
        public String getDate() {
            return date;
        }

        /**
         * The <code>url</code> field.
         */
        public String getUrl() {
            return url;
        }

        /**
         * The <code>summary</code> field.
         */
        public String getSummary() {
            return summary;
        }
    }
}
