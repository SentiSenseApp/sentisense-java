package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Calendar span covered by an earnings-statistics block.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarningsStatisticsWindow extends ApiObject {
    @JsonProperty("key")
    private String key;
    @JsonProperty("kind")
    private String kind;
    @JsonProperty("startDate")
    private String startDate;
    @JsonProperty("endDate")
    private String endDate;

    /**
     * Stable cache key for this span.
     */
    public String getKey() {
        return key;
    }

    /**
     * The <code>kind</code> field.
     */
    public String getKind() {
        return kind;
    }

    /**
     * Inclusive first day, ISO <code>"YYYY-MM-DD"</code>.
     */
    public String getStartDate() {
        return startDate;
    }

    /**
     * Inclusive last day, ISO <code>"YYYY-MM-DD"</code>.
     */
    public String getEndDate() {
        return endDate;
    }
}
