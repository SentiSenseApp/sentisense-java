package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One matching fund.
 *
 * <p>The two Score readings answer different questions. <code>constituentsWeightedSentisense</code>
 * is the holdings-weighted SentiSense Score across what the fund actually owns, which is usually
 * the one you want; <code>directSentisense</code> is the Score from chatter about the fund ticker
 * itself, which on a broad index fund is mostly macro noise.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EtfScreenerRow extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("name")
    private String name;
    @JsonProperty("issuer")
    private String issuer;
    @JsonProperty("assetClass")
    private String assetClass;
    @JsonProperty("trackedIndex")
    private String trackedIndex;
    @JsonProperty("marketCap")
    private Double marketCap;
    @JsonProperty("expenseRatio")
    private Double expenseRatio;
    @JsonProperty("currentPrice")
    private Double currentPrice;
    @JsonProperty("changePercent")
    private Double changePercent;
    @JsonProperty("priceChange")
    private Double priceChange;
    @JsonProperty("volume")
    private Double volume;
    @JsonProperty("week52High")
    private Double week52High;
    @JsonProperty("week52Low")
    private Double week52Low;
    @JsonProperty("pctOff52wHigh")
    private Double pctOff52wHigh;
    @JsonProperty("pctOff52wLow")
    private Double pctOff52wLow;
    @JsonProperty("weightedAnalystUpside")
    private Double weightedAnalystUpside;
    @JsonProperty("weightedConsensusLabel")
    private String weightedConsensusLabel;
    @JsonProperty("weightedInsiderNet30d")
    private Double weightedInsiderNet30d;
    @JsonProperty("weightedInsiderNet90d")
    private Double weightedInsiderNet90d;
    @JsonProperty("constituentsWeightedSentisense")
    private Double constituentsWeightedSentisense;
    @JsonProperty("directSentisense")
    private Double directSentisense;
    @JsonProperty("weightCoveredPct")
    private Double weightCoveredPct;
    @JsonProperty("holdingsCount")
    private Integer holdingsCount;
    @JsonProperty("totalKnownHoldings")
    private Integer totalKnownHoldings;
    @JsonProperty("partial")
    private Boolean partial;
    @JsonProperty("lastUpdated")
    private Long lastUpdated;
    @JsonProperty("ivRank1y")
    private Double ivRank1y;
    @JsonProperty("pcVol")
    private Double pcVol;
    @JsonProperty("pcVolPctl1y")
    private Double pcVolPctl1y;
    @JsonProperty("skew25dPctl1y")
    private Double skew25dPctl1y;
    @JsonProperty("optionsInterestScore")
    private Double optionsInterestScore;
    @JsonProperty("maxUnusualPremium")
    private Double maxUnusualPremium;
    @JsonProperty("expectedMove20d")
    private Double expectedMove20d;
    @JsonProperty("optionsAsOf")
    private String optionsAsOf;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>name</code> field.
     */
    public String getName() {
        return name;
    }

    /**
     * The <code>issuer</code> field.
     */
    public String getIssuer() {
        return issuer;
    }

    /**
     * The <code>assetClass</code> field.
     */
    public String getAssetClass() {
        return assetClass;
    }

    /**
     * The <code>trackedIndex</code> field.
     */
    public String getTrackedIndex() {
        return trackedIndex;
    }

    /**
     * AUM in USD.
     */
    public Double getMarketCap() {
        return marketCap;
    }

    /**
     * Percent points: <code>0.09</code> means 0.09%.
     */
    public Double getExpenseRatio() {
        return expenseRatio;
    }

    /**
     * The <code>currentPrice</code> field.
     */
    public Double getCurrentPrice() {
        return currentPrice;
    }

    /**
     * The <code>changePercent</code> field.
     */
    public Double getChangePercent() {
        return changePercent;
    }

    /**
     * The <code>priceChange</code> field.
     */
    public Double getPriceChange() {
        return priceChange;
    }

    /**
     * The <code>volume</code> field.
     */
    public Double getVolume() {
        return volume;
    }

    /**
     * The <code>week52High</code> field.
     */
    public Double getWeek52High() {
        return week52High;
    }

    /**
     * The <code>week52Low</code> field.
     */
    public Double getWeek52Low() {
        return week52Low;
    }

    /**
     * The <code>pctOff52wHigh</code> field.
     */
    public Double getPctOff52wHigh() {
        return pctOff52wHigh;
    }

    /**
     * The <code>pctOff52wLow</code> field.
     */
    public Double getPctOff52wLow() {
        return pctOff52wLow;
    }

    /**
     * The <code>weightedAnalystUpside</code> field.
     */
    public Double getWeightedAnalystUpside() {
        return weightedAnalystUpside;
    }

    /**
     * The <code>weightedConsensusLabel</code> field.
     */
    public String getWeightedConsensusLabel() {
        return weightedConsensusLabel;
    }

    /**
     * The <code>weightedInsiderNet30d</code> field.
     */
    public Double getWeightedInsiderNet30d() {
        return weightedInsiderNet30d;
    }

    /**
     * The <code>weightedInsiderNet90d</code> field.
     */
    public Double getWeightedInsiderNet90d() {
        return weightedInsiderNet90d;
    }

    /**
     * Holdings-weighted SentiSense Score across the fund's constituents.
     */
    public Double getConstituentsWeightedSentisense() {
        return constituentsWeightedSentisense;
    }

    /**
     * SentiSense Score from chatter about the fund ticker itself.
     */
    public Double getDirectSentisense() {
        return directSentisense;
    }

    /**
     * How much of the fund's weight had constituent data behind the weighted Score.
     */
    public Double getWeightCoveredPct() {
        return weightCoveredPct;
    }

    /**
     * The <code>holdingsCount</code> field.
     */
    public Integer getHoldingsCount() {
        return holdingsCount;
    }

    /**
     * The <code>totalKnownHoldings</code> field.
     */
    public Integer getTotalKnownHoldings() {
        return totalKnownHoldings;
    }

    /**
     * <code>true</code> when the holdings set behind the aggregates is incomplete.
     */
    public Boolean getPartial() {
        return partial;
    }

    /**
     * Epoch seconds.
     */
    public Long getLastUpdated() {
        return lastUpdated;
    }

    /**
     * IV rank, 0-100: where implied volatility sits in its own trailing one-year range. End of day,
     * from the nightly options board; <code>optionsAsOf</code> says which session. <code>null</code>
     * when the fund has no reading; absent on responses from before the field shipped.
     */
    public Double getIvRank1y() {
        return ivRank1y;
    }

    /**
     * Put volume divided by call volume in that session. End of day.
     */
    public Double getPcVol() {
        return pcVol;
    }

    /**
     * Percentile, 0-100, of <code>pcVol</code> against the fund's own trailing year. End of day.
     */
    public Double getPcVolPctl1y() {
        return pcVolPctl1y;
    }

    /**
     * Percentile, 0-100, of the 25-delta skew against the fund's own trailing year. End of day.
     */
    public Double getSkew25dPctl1y() {
        return skew25dPctl1y;
    }

    /**
     * Composite 0-100 options interest score; <code>null</code> when unscored. End of day.
     */
    public Double getOptionsInterestScore() {
        return optionsInterestScore;
    }

    /**
     * Dollar premium of the session's largest unusual contract; <code>null</code> when there was none.
     * End of day.
     */
    public Double getMaxUnusualPremium() {
        return maxUnusualPremium;
    }

    /**
     * Options-implied 90% expected move over 20 trading sessions as a <b>fraction</b> of price
     * (<code>0.2</code> is 20%), the same number as <code>expectedMove20d</code> on the options
     * endpoints. End of day.
     */
    public Double getExpectedMove20d() {
        return expectedMove20d;
    }

    /**
     * ISO date (<code>YYYY-MM-DD</code>) of the session the options values are from. <code>null</code>
     * when no valid options overview row was joined for the ticker; individual readings may still be
     * <code>null</code> when the date is present.
     */
    public String getOptionsAsOf() {
        return optionsAsOf;
    }
}
