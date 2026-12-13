package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response model <code>AnalystEstimatesResponse</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystEstimatesResponse extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("estimates")
    private List<AnalystEstimate> estimates;
    @JsonProperty("surprises")
    private List<AnalystEarningsSurprise> surprises;

    /**
     * The listing the per-share figures are quoted for. Estimates are stored under a company's primary
     * share class, so <code>BRK-A</code> answers <code>"BRK.B"</code> and <code>GOOG</code> answers
     * <code>"GOOGL"</code>. Absent on older responses.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>estimates</code> field.
     */
    public List<AnalystEstimate> getEstimates() {
        return estimates;
    }

    /**
     * The <code>surprises</code> field.
     */
    public List<AnalystEarningsSurprise> getSurprises() {
        return surprises;
    }
}
