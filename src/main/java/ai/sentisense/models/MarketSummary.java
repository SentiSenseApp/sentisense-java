package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * AI-generated market summary with headline and analysis.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class MarketSummary extends ApiObject {
    @JsonProperty("totalMentions")
    private Integer totalMentions;
    @JsonProperty("topActiveStocks")
    private List<String> topActiveStocks;
    @JsonProperty("lastUpdated")
    private Long lastUpdated;
    @JsonProperty("headline")
    private String headline;
    @JsonProperty("expandedContent")
    private String expandedContent;
    @JsonProperty("generatedAt")
    private Long generatedAt;

    /**
     * Not populated by the API (always empty); retained for backward compatibility.
     */
    public Integer getTotalMentions() {
        return totalMentions;
    }

    /**
     * Not populated by the API (always empty); retained for backward compatibility.
     */
    public List<String> getTopActiveStocks() {
        return topActiveStocks;
    }

    /**
     * Timestamp when this data was last updated (epoch milliseconds).
     */
    public Long getLastUpdated() {
        return lastUpdated;
    }

    /**
     * 1-2 sentence headline/punchline (may be null if unavailable).
     */
    public String getHeadline() {
        return headline;
    }

    /**
     * Full markdown analysis content (may be null if unavailable).
     */
    public String getExpandedContent() {
        return expandedContent;
    }

    /**
     * Timestamp when the AI summary was generated (epoch seconds, may be null).
     */
    public Long getGeneratedAt() {
        return generatedAt;
    }
}
