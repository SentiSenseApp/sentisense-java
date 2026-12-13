package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response model <code>Story</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Story extends ApiObject {
    @JsonProperty("cluster")
    private StoryCluster cluster;
    @JsonProperty("displayTickers")
    private List<String> displayTickers;
    @JsonProperty("tickers")
    private List<String> tickers;
    @JsonProperty("primaryEntityNames")
    private List<String> primaryEntityNames;
    @JsonProperty("impactScore")
    private Double impactScore;
    @JsonProperty("brokeAt")
    private Long brokeAt;

    /**
     * The <code>cluster</code> field.
     */
    public StoryCluster getCluster() {
        return cluster;
    }

    /**
     * Human-formatted labels for display, e.g. <code>"Apple Inc (AAPL)"</code>. For display only; do
     * not parse symbols out of these. Use <code>tickers</code> programmatically.
     */
    public List<String> getDisplayTickers() {
        return displayTickers;
    }

    /**
     * Bare ticker symbols for programmatic use, e.g. <code>"AAPL"</code>. Use these to filter or look
     * up stocks.
     */
    public List<String> getTickers() {
        return tickers;
    }

    /**
     * The <code>primaryEntityNames</code> field.
     */
    public List<String> getPrimaryEntityNames() {
        return primaryEntityNames;
    }

    /**
     * The <code>impactScore</code> field.
     */
    public Double getImpactScore() {
        return impactScore;
    }

    /**
     * Unix timestamp in seconds when the story first broke. Null when the story has no representative
     * document timestamp yet.
     */
    public Long getBrokeAt() {
        return brokeAt;
    }
}
