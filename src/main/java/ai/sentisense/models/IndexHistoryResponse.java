package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Historical series returned by <code>client.indexes().history()</code>.
 *
 * <p>Point spacing follows the index, not the calendar: a weekly index emits one point per
 * Monday-Sunday bucket, a daily index one per day, and Market Mood trading days only. Thin or
 * low-coverage buckets are withheld rather than published, so <code>history</code> can be shorter
 * than <code>days</code> and can contain gaps. Plot against <code>date</code>; never assume a
 * fixed interval, and never read a missing date as zero.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class IndexHistoryResponse extends ApiObject {
    @JsonProperty("indexId")
    private String indexId;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("scale")
    private String scale;
    @JsonProperty("days")
    private Integer days;
    @JsonProperty("history")
    private List<IndexHistoryPoint> history;

    /**
     * The <code>indexId</code> field.
     */
    public String getIndexId() {
        return indexId;
    }

    /**
     * The <code>displayName</code> field.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * The <code>scale</code> field.
     */
    public String getScale() {
        return scale;
    }

    /**
     * The window you requested, echoed back.
     */
    public Integer getDays() {
        return days;
    }

    /**
     * The <code>history</code> field.
     */
    public List<IndexHistoryPoint> getHistory() {
        return history;
    }
}
