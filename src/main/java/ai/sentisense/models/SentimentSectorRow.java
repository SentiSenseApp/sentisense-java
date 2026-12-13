package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One GICS sector on <code>marketMood().getSentimentSectors()</code>, read against the market's
 * own news-and-social tone. Compare sectors on <code>consensusVsMarket</code>: financial news
 * reads positive as a genre, so <code>meanSentiment</code> is bullish for most sectors on most
 * days.
 *
 * <p>The API omits a field rather than sending <code>null</code>, so every field is optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SentimentSectorRow extends ApiObject {
    @JsonProperty("sector")
    private String sector;
    @JsonProperty("meanSentiment")
    private Double meanSentiment;
    @JsonProperty("label")
    private String label;
    @JsonProperty("meanScore")
    private Double meanScore;
    @JsonProperty("scoreLabel")
    private String scoreLabel;
    @JsonProperty("consensusRatio")
    private Double consensusRatio;
    @JsonProperty("consensusVsMarket")
    private Double consensusVsMarket;
    @JsonProperty("consensusLabel")
    private String consensusLabel;
    @JsonProperty("bullMentions")
    private Integer bullMentions;
    @JsonProperty("bearMentions")
    private Integer bearMentions;
    @JsonProperty("stockCount")
    private Integer stockCount;
    @JsonProperty("totalMentions")
    private Integer totalMentions;
    @JsonProperty("topStock")
    private SentimentStockRef topStock;
    @JsonProperty("bottomStock")
    private SentimentStockRef bottomStock;
    @JsonProperty("scoreShifts")
    private List<SentimentSectorScoreShift> scoreShifts;
    @JsonProperty("mostMentioned")
    private List<SentimentSectorMostMentioned> mostMentioned;

    /**
     * GICS level-1 sector name, e.g. <code>"Information Technology"</code>.
     */
    public String getSector() {
        return sector;
    }

    /**
     * Mean sentiment polarity across the sector's covered stocks, from -1 to 1.
     */
    public Double getMeanSentiment() {
        return meanSentiment;
    }

    /**
     * Tone label for <code>meanSentiment</code>.
     */
    public String getLabel() {
        return label;
    }

    /**
     * Mean SentiSense Score across the sector's covered stocks: signed, conviction-weighted, with no
     * fixed range.
     */
    public Double getMeanScore() {
        return meanScore;
    }

    /**
     * Band label for <code>meanScore</code>.
     */
    public String getScoreLabel() {
        return scoreLabel;
    }

    /**
     * The sector's directional-consensus ratio over its stocks' summed bullish and bearish mentions,
     * between -1 and 1. A tone ratio on its own scale, not a SentiSense Score.
     */
    public Double getConsensusRatio() {
        return consensusRatio;
    }

    /**
     * <code>consensusRatio</code> minus the snapshot's <code>marketConsensusRatio</code>. Positive
     * means the sector runs hotter than the market over the same window; negative means cooler than
     * the market, which is not the same as bearish.
     */
    public Double getConsensusVsMarket() {
        return consensusVsMarket;
    }

    /**
     * Band label for <code>consensusVsMarket</code>.
     */
    public String getConsensusLabel() {
        return consensusLabel;
    }

    /**
     * Summed bullish mentions of the sector's stocks over the window.
     */
    public Integer getBullMentions() {
        return bullMentions;
    }

    /**
     * Summed bearish mentions of the sector's stocks over the window.
     */
    public Integer getBearMentions() {
        return bearMentions;
    }

    /**
     * Member stocks that had a sentiment reading.
     */
    public Integer getStockCount() {
        return stockCount;
    }

    /**
     * Summed mention volume across those stocks.
     */
    public Integer getTotalMentions() {
        return totalMentions;
    }

    /**
     * The sector's most bullish member stock.
     */
    public SentimentStockRef getTopStock() {
        return topStock;
    }

    /**
     * The sector's most bearish member stock.
     */
    public SentimentStockRef getBottomStock() {
        return bottomStock;
    }

    /**
     * The sector's own largest SentiSense Score shifts: up to 5 <code>"improving"</code> stocks,
     * largest first, then up to 5 <code>"deteriorating"</code>, most negative first. Only stocks that
     * clear the movers board's mention floor and carry both averaged Scores appear. An empty list
     * means no stock in the sector qualified that day; absent on a snapshot written before this
     * field existed.
     */
    public List<SentimentSectorScoreShift> getScoreShifts() {
        return scoreShifts;
    }

    /**
     * Up to 5 of the sector's most mentioned stocks over the last 7 days, most mentioned first. An
     * empty list means no covered stock had a mention; absent on a snapshot written before this
     * field existed.
     */
    public List<SentimentSectorMostMentioned> getMostMentioned() {
        return mostMentioned;
    }
}
