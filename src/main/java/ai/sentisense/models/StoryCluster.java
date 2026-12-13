package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Story cluster with title, sentiment, and metrics.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StoryCluster extends ApiObject {
    @JsonProperty("id")
    private String id;
    @JsonProperty("title")
    private String title;
    @JsonProperty("clusterSize")
    private Integer clusterSize;
    @JsonProperty("averageSentiment")
    private Double averageSentiment;
    @JsonProperty("clusteredAt")
    private Long clusteredAt;
    @JsonProperty("storySource")
    private String storySource;
    @JsonProperty("isLive")
    private Boolean isLive;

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
     * The <code>clusterSize</code> field.
     */
    public Integer getClusterSize() {
        return clusterSize;
    }

    /**
     * The <code>averageSentiment</code> field.
     */
    public Double getAverageSentiment() {
        return averageSentiment;
    }

    /**
     * Unix timestamp in seconds when the cluster was assembled by our pipeline.
     */
    public Long getClusteredAt() {
        return clusteredAt;
    }

    /**
     * How the story was authored: <code>"ORIGINAL"</code> for an editorially authored SentiSense
     * Original, <code>"AI"</code> for a pipeline-generated story. Optional because an older API build
     * omits it, in which case it is <code>null</code> rather than <code>"AI"</code>.
     */
    public String getStorySource() {
        return storySource;
    }

    /**
     * True while the story is still being revised as the event develops. Optional because an older API
     * build omits it, in which case it is <code>null</code> rather than <code>false</code>: read that
     * as "not known", not as "settled".
     */
    public Boolean getIsLive() {
        return isLive;
    }
}
