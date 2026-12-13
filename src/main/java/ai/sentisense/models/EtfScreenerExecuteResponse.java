package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * ETF screen results. Same envelope; <code>matched</code> is the pre-limit count.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EtfScreenerExecuteResponse extends ApiObject {
    @JsonProperty("results")
    private List<EtfScreenerRow> results;
    @JsonProperty("matched")
    private Integer matched;
    @JsonProperty("limit")
    private Integer limit;

    /**
     * The <code>results</code> field.
     */
    public List<EtfScreenerRow> getResults() {
        return results;
    }

    /**
     * The <code>matched</code> field.
     */
    public Integer getMatched() {
        return matched;
    }

    /**
     * The <code>limit</code> field.
     */
    public Integer getLimit() {
        return limit;
    }
}
