package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Counts, rates, and measured moves for one earnings outcome.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarningsOutcomeStatistics extends ApiObject {
    @JsonProperty("count")
    private Integer count;
    @JsonProperty("rate")
    private Double rate;
    @JsonProperty("withReaction")
    private Integer withReaction;
    @JsonProperty("fell")
    private Integer fell;
    @JsonProperty("rose")
    private Integer rose;
    @JsonProperty("flat")
    private Integer flat;
    @JsonProperty("fellRate")
    private Double fellRate;
    @JsonProperty("averageMovePct")
    private Double averageMovePct;

    /**
     * The <code>count</code> field.
     */
    public Integer getCount() {
        return count;
    }

    /**
     * <code>count</code> divided by all classified events; <code>null</code> when the denominator is
     * zero.
     */
    public Double getRate() {
        return rate;
    }

    /**
     * The <code>withReaction</code> field.
     */
    public Integer getWithReaction() {
        return withReaction;
    }

    /**
     * The <code>fell</code> field.
     */
    public Integer getFell() {
        return fell;
    }

    /**
     * The <code>rose</code> field.
     */
    public Integer getRose() {
        return rose;
    }

    /**
     * The <code>flat</code> field.
     */
    public Integer getFlat() {
        return flat;
    }

    /**
     * <code>fell</code> divided by <code>withReaction</code>; <code>null</code> when the denominator
     * is zero.
     */
    public Double getFellRate() {
        return fellRate;
    }

    /**
     * Mean signed session move as a percent, or <code>null</code> when no move is available.
     */
    public Double getAverageMovePct() {
        return averageMovePct;
    }
}
