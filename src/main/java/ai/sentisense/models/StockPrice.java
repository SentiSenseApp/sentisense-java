package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>StockPrice</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StockPrice extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("currentPrice")
    private Double currentPrice;
    @JsonProperty("change")
    private Double change;
    @JsonProperty("changePercent")
    private Double changePercent;
    @JsonProperty("previousClose")
    private Double previousClose;
    @JsonProperty("volume")
    private Double volume;
    @JsonProperty("timestamp")
    private Long timestamp;
    @JsonProperty("priceAsOf")
    private Long priceAsOf;
    @JsonProperty("extendedHours")
    private ExtendedHoursInfo extendedHours;
    @JsonProperty("listingStatus")
    private String listingStatus;
    @JsonProperty("delistedDate")
    private String delistedDate;
    @JsonProperty("delistingReason")
    private String delistingReason;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Regular-session price, delayed 15 minutes. During RTH: the most recent regular-session value.
     * Otherwise: most recent RTH close.
     */
    public Double getCurrentPrice() {
        return currentPrice;
    }

    /**
     * The <code>change</code> field.
     */
    public Double getChange() {
        return change;
    }

    /**
     * The <code>changePercent</code> field.
     */
    public Double getChangePercent() {
        return changePercent;
    }

    /**
     * The <code>previousClose</code> field.
     */
    public Double getPreviousClose() {
        return previousClose;
    }

    /**
     * Regular-session volume.
     */
    public Double getVolume() {
        return volume;
    }

    /**
     * Unix timestamp in milliseconds of when this response was served. Not the age of the price: it
     * tracks the current clock regardless of how old the value is.
     */
    public Long getTimestamp() {
        return timestamp;
    }

    /**
     * Unix timestamp in milliseconds of the market data behind <code>currentPrice</code>. Read this
     * for freshness rather than <code>timestamp</code>. Absent outside regular hours, and whenever the
     * upstream data carries no time of its own, so treat an absent value as unknown age, not as fresh.
     */
    public Long getPriceAsOf() {
        return priceAsOf;
    }

    /**
     * Extended-hours view (pre-market or after-hours). Null/absent during RTH, overnight, and
     * weekends.
     */
    public ExtendedHoursInfo getExtendedHours() {
        return extendedHours;
    }

    /**
     * Listing lifecycle. Absent for an ordinarily listed stock, which is almost every ticker.
     *
     * <p><code>"DELISTED"</code> means the company no longer trades publicly and EVERY price field above
     * is frozen at the last trade before <code>delistedDate</code>. It is not a live price, so do not
     * render <code>changePercent</code> as a market move.
     *
     * <p><code>"PENDING_DELISTING"</code> means a merger or take-private is scheduled but the stock still
     * trades normally, so the figures above ARE current. Treat it as informational, never as a
     * data-quality warning.
     */
    public String getListingStatus() {
        return listingStatus;
    }

    /**
     * ISO date (YYYY-MM-DD) trading stopped. Absent unless <code>listingStatus</code> is
     * <code>DELISTED</code>.
     */
    public String getDelistedDate() {
        return delistedDate;
    }

    /**
     * Why it delisted. Absent unless <code>listingStatus</code> is <code>DELISTED</code>.
     */
    public String getDelistingReason() {
        return delistingReason;
    }
}
