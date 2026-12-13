package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One stock's call and put positions as institutions reported them on Form 13F for a quarter: a
 * row of <code>institutional().getOptionFlows()</code>.
 *
 * <p>These are quarter-end 13F holdings, not options market activity: for options volume, open
 * interest and implied volatility, use <code>client.options</code> and
 * <code>stocks().getOptionsSummary()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionalOptionFlow extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("callValue")
    private Double callValue;
    @JsonProperty("putValue")
    private Double putValue;
    @JsonProperty("callPositions")
    private Double callPositions;
    @JsonProperty("putPositions")
    private Double putPositions;
    @JsonProperty("callNetChange")
    private Double callNetChange;
    @JsonProperty("putNetChange")
    private Double putNetChange;
    @JsonProperty("hedgeFundCount")
    private Integer hedgeFundCount;

    /**
     * Ticker of the stock the options are on.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Company name; <code>null</code> when no name is on record for the company.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Total value of the call option positions, in US dollars.
     */
    public Double getCallValue() {
        return callValue;
    }

    /**
     * Total value of the put option positions, in US dollars.
     */
    public Double getPutValue() {
        return putValue;
    }

    /**
     * Call option positions reported.
     */
    public Double getCallPositions() {
        return callPositions;
    }

    /**
     * Put option positions reported.
     */
    public Double getPutPositions() {
        return putPositions;
    }

    /**
     * Net change in call option shares, summed across the positions.
     */
    public Double getCallNetChange() {
        return callNetChange;
    }

    /**
     * Net change in put option shares, summed across the positions.
     */
    public Double getPutNetChange() {
        return putNetChange;
    }

    /**
     * Hedge funds holding options on this ticker.
     */
    public Integer getHedgeFundCount() {
        return hedgeFundCount;
    }
}
