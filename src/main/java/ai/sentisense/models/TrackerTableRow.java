package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One row of a <code>viewType: "table"</code> tracker: a ranked leaderboard cell.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackerTableRow extends ApiObject {
    @JsonProperty("rank")
    private Integer rank;
    @JsonProperty("rowId")
    private String rowId;
    @JsonProperty("name")
    private String name;
    @JsonProperty("category")
    private String category;
    @JsonProperty("url")
    private String url;
    @JsonProperty("metrics")
    private List<TrackerMetricValue> metrics;
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("endsDate")
    private String endsDate;
    @JsonProperty("statesNamed")
    private List<String> statesNamed;

    /**
     * 1-based rank on the sort the tracker is built for; may be null.
     */
    public Integer getRank() {
        return rank;
    }

    /**
     * Stable identifier for the entity (CIK, ticker, etc.).
     */
    public String getRowId() {
        return rowId;
    }

    /**
     * Display name.
     */
    public String getName() {
        return name;
    }

    /**
     * Optional category tag (e.g. <code>"HEDGE_FUND"</code>).
     */
    public String getCategory() {
        return category;
    }

    /**
     * Optional canonical link to the entity behind the row (e.g.
     * <code>"/institutions/Berkshire-Hathaway"</code>).
     */
    public String getUrl() {
        return url;
    }

    /**
     * Per-cell metric values; each carries its own label and unit.
     */
    public List<TrackerMetricValue> getMetrics() {
        return metrics;
    }

    /**
     * The stock symbol the row is about, when it is about one company. Absent otherwise.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * ISO calendar day (<code>YYYY-MM-DD</code>) a row's stated term ends. Absent when it has none.
     */
    public String getEndsDate() {
        return endsDate;
    }

    /**
     * Two-letter state codes a record names (<code>data-center-moratoriums</code> company filings). A
     * row appears under a <code>state</code> filter for each of them. Absent when it names none.
     */
    public List<String> getStatesNamed() {
        return statesNamed;
    }
}
