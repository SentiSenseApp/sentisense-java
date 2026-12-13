package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Citation reference.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackerSourceRef extends ApiObject {
    @JsonProperty("name")
    private String name;
    @JsonProperty("url")
    private String url;
    @JsonProperty("date")
    private String date;

    /**
     * The <code>name</code> field.
     */
    public String getName() {
        return name;
    }

    /**
     * The <code>url</code> field.
     */
    public String getUrl() {
        return url;
    }

    /**
     * The <code>date</code> field.
     */
    public String getDate() {
        return date;
    }
}
