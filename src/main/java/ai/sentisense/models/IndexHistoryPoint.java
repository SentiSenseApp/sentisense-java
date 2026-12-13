package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One point on an index's scalar series.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class IndexHistoryPoint extends ApiObject {
    @JsonProperty("date")
    private String date;
    @JsonProperty("value")
    private Double value;

    /**
     * <code>"YYYY-MM-DD"</code>.
     */
    public String getDate() {
        return date;
    }

    /**
     * The <code>value</code> field.
     */
    public Double getValue() {
        return value;
    }
}
