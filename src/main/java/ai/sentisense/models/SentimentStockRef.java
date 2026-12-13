package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A stock named on a <code>SentimentSectorRow</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SentimentStockRef extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("value")
    private Double value;

    /**
     * Member stock ticker.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * That stock's sentiment polarity, from -1 (bearish) to 1 (bullish).
     */
    public Double getValue() {
        return value;
    }
}
