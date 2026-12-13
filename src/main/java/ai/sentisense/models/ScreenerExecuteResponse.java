package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Stock screen results.
 *
 * <p><code>matched</code> is how many rows the plan matched *before* <code>limit</code> was applied,
 * so truncation is visible: when <code>matched</code> exceeds <code>limit</code> you are looking
 * at the top slice under the plan's sort, not the whole answer.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ScreenerExecuteResponse extends ApiObject {
    @JsonProperty("results")
    private List<ScreenerRow> results;
    @JsonProperty("matched")
    private Integer matched;
    @JsonProperty("limit")
    private Integer limit;

    /**
     * The <code>results</code> field.
     */
    public List<ScreenerRow> getResults() {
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
