package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Document object with sentiment metrics and metadata.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Document extends ApiObject {
    @JsonProperty("id")
    private String id;
    @JsonProperty("url")
    private String url;
    @JsonProperty("source")
    private String source;
    @JsonProperty("sourceName")
    private String sourceName;
    @JsonProperty("published")
    private Long published;
    @JsonProperty("averageSentiment")
    private Double averageSentiment;
    @JsonProperty("reliability")
    private Double reliability;
    @JsonProperty("sentiment")
    private List<SentimentEntry> sentiment;

    /**
     * The <code>id</code> field.
     */
    public String getId() {
        return id;
    }

    /**
     * The <code>url</code> field.
     */
    public String getUrl() {
        return url;
    }

    /**
     * The <code>source</code> field.
     */
    public String getSource() {
        return source;
    }

    /**
     * Publisher name for a news article, e.g. <code>"The Motley Fool"</code>. Null on social sources,
     * where the publisher is the platform already named in <code>source</code>, so fall back to
     * <code>source</code> for a label rather than printing an empty string.
     *
     * <p>The API sends the key on every document row.
     */
    public String getSourceName() {
        return sourceName;
    }

    /**
     * The <code>published</code> field.
     */
    public Long getPublished() {
        return published;
    }

    /**
     * The <code>averageSentiment</code> field.
     */
    public Double getAverageSentiment() {
        return averageSentiment;
    }

    /**
     * The <code>reliability</code> field.
     */
    public Double getReliability() {
        return reliability;
    }

    /**
     * The <code>sentiment</code> field.
     */
    public List<SentimentEntry> getSentiment() {
        return sentiment;
    }
}
