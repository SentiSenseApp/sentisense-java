package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>CalendarMeta</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CalendarMeta extends ApiObject {
    @JsonProperty("generatedAt")
    private Long generatedAt;
    @JsonProperty("windowStart")
    private String windowStart;
    @JsonProperty("windowEnd")
    private String windowEnd;
    @JsonProperty("count")
    private Integer count;
    @JsonProperty("source")
    private String source;

    /**
     * When the snapshot was generated, epoch seconds.
     */
    public Long getGeneratedAt() {
        return generatedAt;
    }

    /**
     * First day covered, ISO "YYYY-MM-DD".
     */
    public String getWindowStart() {
        return windowStart;
    }

    /**
     * Last day covered, ISO "YYYY-MM-DD".
     */
    public String getWindowEnd() {
        return windowEnd;
    }

    /**
     * Number of events in this response.
     */
    public Integer getCount() {
        return count;
    }

    /**
     * Always "sentisense".
     */
    public String getSource() {
        return source;
    }
}
