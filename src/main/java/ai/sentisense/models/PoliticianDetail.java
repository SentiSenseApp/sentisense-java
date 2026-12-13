package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Detailed politician profile with recent trades and top tickers.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PoliticianDetail extends ApiObject {
    @JsonProperty("profile")
    private PoliticianSummary profile;
    @JsonProperty("recentTrades")
    private List<CongressTrade> recentTrades;
    @JsonProperty("topTickers")
    private List<String> topTickers;

    /**
     * The <code>profile</code> field.
     */
    public PoliticianSummary getProfile() {
        return profile;
    }

    /**
     * The <code>recentTrades</code> field.
     */
    public List<CongressTrade> getRecentTrades() {
        return recentTrades;
    }

    /**
     * The <code>topTickers</code> field.
     */
    public List<String> getTopTickers() {
        return topTickers;
    }
}
