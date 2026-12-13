package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Covering firms counted by the tier of their current rating. Counted over the whole book before
 * the free truncation, so <code>buy + hold + sell + unrated === total</code> and a free key reads
 * the same numbers as a PRO one.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystRatingBuckets extends ApiObject {
    @JsonProperty("buy")
    private Integer buy;
    @JsonProperty("hold")
    private Integer hold;
    @JsonProperty("sell")
    private Integer sell;
    @JsonProperty("unrated")
    private Integer unrated;
    @JsonProperty("total")
    private Double total;

    /**
     * Buy-tier grades: Buy, Overweight, Outperform, Strong Buy, Sector Outperform.
     */
    public Integer getBuy() {
        return buy;
    }

    /**
     * Hold-tier grades: Hold, Neutral, Equal-Weight, Market Perform.
     */
    public Integer getHold() {
        return hold;
    }

    /**
     * Sell-tier grades.
     */
    public Integer getSell() {
        return sell;
    }

    /**
     * No current rating on record (a price-target-only desk), or a grade we do not recognise.
     */
    public Integer getUnrated() {
        return unrated;
    }

    /**
     * Every covering firm. Equals <code>firmCount</code>.
     */
    public Double getTotal() {
        return total;
    }
}
