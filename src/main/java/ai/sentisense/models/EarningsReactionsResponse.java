package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Up to twelve measured earnings reactions for one ticker, newest first.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarningsReactionsResponse extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("reactions")
    private List<EarningsReaction> reactions;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Date the response was produced, ISO calendar day <code>"YYYY-MM-DD"</code>.
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * The <code>reactions</code> field.
     */
    public List<EarningsReaction> getReactions() {
        return reactions;
    }
}
