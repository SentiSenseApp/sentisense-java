package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Recent news/alert signal. <code>tier</code>: 1=authoritative, 2=secondary, 3=mainstream press.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackerSignal extends ApiObject {
    @JsonProperty("tier")
    private Integer tier;
    @JsonProperty("source")
    private String source;
    @JsonProperty("publishedAt")
    private String publishedAt;
    @JsonProperty("url")
    private String url;
    @JsonProperty("summary")
    private String summary;

    /**
     * The <code>tier</code> field.
     */
    public Integer getTier() {
        return tier;
    }

    /**
     * The <code>source</code> field.
     */
    public String getSource() {
        return source;
    }

    /**
     * The <code>publishedAt</code> field.
     */
    public String getPublishedAt() {
        return publishedAt;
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
