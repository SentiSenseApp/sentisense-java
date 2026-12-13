package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Coverage listing envelope: count + list of covered tickers.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KpiCoverageResponse extends ApiObject {
    @JsonProperty("count")
    private Integer count;
    @JsonProperty("tickers")
    private List<KpiCoverageEntry> tickers;

    /**
     * The <code>count</code> field.
     */
    public Integer getCount() {
        return count;
    }

    /**
     * The <code>tickers</code> field.
     */
    public List<KpiCoverageEntry> getTickers() {
        return tickers;
    }
}
