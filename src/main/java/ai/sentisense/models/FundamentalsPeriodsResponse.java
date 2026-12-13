package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * What <code>stocks().getFundamentalsPeriods()</code> returns: the periods are in
 * <code>periods</code>, not at the top level.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FundamentalsPeriodsResponse extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("periods")
    private List<FundamentalsPeriod> periods;
    @JsonProperty("reason")
    private String reason;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>periods</code> field.
     */
    public List<FundamentalsPeriod> getPeriods() {
        return periods;
    }

    /**
     * Populated when no periods are available, explaining why.
     */
    public String getReason() {
        return reason;
    }
}
