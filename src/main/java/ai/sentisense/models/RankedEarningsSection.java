package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * A ranked earnings window and the rows returned for it.
 *
 * @param <T> the payload type
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class RankedEarningsSection<T> extends ApiObject {
    @JsonProperty("windowStart")
    private String windowStart;
    @JsonProperty("windowEnd")
    private String windowEnd;
    @JsonProperty("totalInWindow")
    private Integer totalInWindow;
    @JsonProperty("rows")
    private List<T> rows;

    /**
     * Inclusive first day, ISO <code>"YYYY-MM-DD"</code>.
     */
    public String getWindowStart() {
        return windowStart;
    }

    /**
     * Inclusive last day, ISO <code>"YYYY-MM-DD"</code>.
     */
    public String getWindowEnd() {
        return windowEnd;
    }

    /**
     * Full event count before tier or limit truncation.
     */
    public Integer getTotalInWindow() {
        return totalInWindow;
    }

    /**
     * The <code>rows</code> field.
     */
    public List<T> getRows() {
        return rows;
    }
}
