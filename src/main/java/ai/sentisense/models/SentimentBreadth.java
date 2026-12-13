package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Market-wide sentiment breadth returned by <code>marketMood().getSentimentBreadth()</code>, a
 * daily precomputed snapshot. Before the first snapshot is built, <code>series</code> is empty and
 * the other fields are absent.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SentimentBreadth extends ApiObject {
    @JsonProperty("schemaVersion")
    private String schemaVersion;
    @JsonProperty("generatedAt")
    private Long generatedAt;
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("minMentions")
    private Integer minMentions;
    @JsonProperty("latest")
    private SentimentBreadthBucket latest;
    @JsonProperty("series")
    private List<SentimentBreadthBucket> series;

    /**
     * Snapshot schema version, e.g. <code>"1.0"</code>.
     */
    public String getSchemaVersion() {
        return schemaVersion;
    }

    /**
     * When the rollup was computed, epoch seconds.
     */
    public Long getGeneratedAt() {
        return generatedAt;
    }

    /**
     * New York calendar day the snapshot represents, ISO <code>YYYY-MM-DD</code>.
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * Minimum mention volume for a stock to count toward breadth.
     */
    public Integer getMinMentions() {
        return minMentions;
    }

    /**
     * The newest entry of <code>series</code>, also served on its own here.
     */
    public SentimentBreadthBucket getLatest() {
        return latest;
    }

    /**
     * Daily buckets, oldest to newest.
     */
    public List<SentimentBreadthBucket> getSeries() {
        return series;
    }
}
