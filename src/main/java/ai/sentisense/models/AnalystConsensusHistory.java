package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response model <code>AnalystConsensusHistory</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystConsensusHistory extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("from")
    private String from;
    @JsonProperty("to")
    private String to;
    @JsonProperty("count")
    private Integer count;
    @JsonProperty("history")
    private List<AnalystConsensusHistoryPoint> history;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Inclusive first date of the served window, <code>"YYYY-MM-DD"</code>.
     */
    public String getFrom() {
        return from;
    }

    /**
     * Inclusive last date of the served window, <code>"YYYY-MM-DD"</code>.
     */
    public String getTo() {
        return to;
    }

    /**
     * Rows returned after the limit and any free-preview clipping.
     */
    public Integer getCount() {
        return count;
    }

    /**
     * Daily observations ordered by <code>snapshotDate</code> ascending.
     */
    public List<AnalystConsensusHistoryPoint> getHistory() {
        return history;
    }
}
