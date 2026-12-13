package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A citation backing a reported quarter.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarningsSource extends ApiObject {
    @JsonProperty("title")
    private String title;
    @JsonProperty("url")
    private String url;

    /**
     * The <code>title</code> field.
     */
    public String getTitle() {
        return title;
    }

    /**
     * The <code>url</code> field.
     */
    public String getUrl() {
        return url;
    }
}
