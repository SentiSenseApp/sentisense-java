package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Aggregate quote snapshot from GET /api/v1/stocks/{ticker}/quote.
 *
 * <p>The API leaves a field with no value out of the body rather than sending <code>null</code>, so
 * the optional fields below are absent, not null, when there is nothing to report.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StockQuote extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("currentPrice")
    private Double currentPrice;
    @JsonProperty("change")
    private Double change;
    @JsonProperty("changePercent")
    private Double changePercent;
    @JsonProperty("volume")
    private Double volume;
    @JsonProperty("open")
    private Double open;
    @JsonProperty("dayHigh")
    private Double dayHigh;
    @JsonProperty("dayLow")
    private Double dayLow;
    @JsonProperty("previousClose")
    private Double previousClose;
    @JsonProperty("week52High")
    private Double week52High;
    @JsonProperty("week52Low")
    private Double week52Low;
    @JsonProperty("marketCap")
    private Double marketCap;
    @JsonProperty("peRatio")
    private Double peRatio;
    @JsonProperty("epsTTM")
    private Double epsTTM;
    @JsonProperty("dividendYield")
    private Double dividendYield;
    @JsonProperty("movingAverage200Day")
    private Double movingAverage200Day;
    @JsonProperty("reportedCurrency")
    private String reportedCurrency;
    @JsonProperty("listingStatus")
    private String listingStatus;
    @JsonProperty("delistedDate")
    private String delistedDate;
    @JsonProperty("delistingReason")
    private String delistingReason;
    @JsonProperty("timestamp")
    private Long timestamp;
    @JsonProperty("priceAsOf")
    private Long priceAsOf;
    @JsonProperty("extendedHours")
    private ExtendedHoursInfo extendedHours;
    @JsonProperty("seeInstead")
    private List<String> seeInstead;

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
     * Session volume. Absent when the API has no volume for the symbol.
     */
    public Double getVolume() {
        return volume;
    }

    /**
     * The <code>open</code> field.
     */
    public Double getOpen() {
        return open;
    }

    /**
     * The <code>dayHigh</code> field.
     */
    public Double getDayHigh() {
        return dayHigh;
    }

    /**
     * The <code>dayLow</code> field.
     */
    public Double getDayLow() {
        return dayLow;
    }

    /**
     * The <code>previousClose</code> field.
     */
    public Double getPreviousClose() {
        return previousClose;
    }

    /**
     * 52-week high. Absent when unavailable.
     */
    public Double getWeek52High() {
        return week52High;
    }

    /**
     * 52-week low. Absent when unavailable.
     */
    public Double getWeek52Low() {
        return week52Low;
    }

    /**
     * Market capitalization in US dollars. Absent when unknown, as on a fund's stock quote.
     */
    public Double getMarketCap() {
        return marketCap;
    }

    /**
     * Trailing P/E. Absent when it is not computed: when trailing EPS is not positive, or for a
     * foreign filer whose EPS is in a different currency from the price (see
     * <code>reportedCurrency</code>). It is absent whenever it has no value, as on a fund's stock
     * quote.
     */
    public Double getPeRatio() {
        return peRatio;
    }

    /**
     * Trailing-twelve-month EPS, in the currency <code>reportedCurrency</code> names, which is not
     * necessarily US dollars: a foreign filer's EPS is served in its home currency, so do not compare
     * it with the dollar price without converting. Absent when unavailable, as on a fund's stock
     * quote.
     */
    public Double getEpsTTM() {
        return epsTTM;
    }

    /**
     * Trailing dividend yield as a fraction, not as percentage points: 0.031 is a 3.1% yield. This
     * differs from <code>StockQuote.changePercent</code>, which is already in percentage points.
     * Absent for a stock that pays no dividend.
     */
    public Double getDividendYield() {
        return dividendYield;
    }

    /**
     * 200-day simple moving average of daily closes. Absent when fewer than 200 trading days of
     * history exist.
     */
    public Double getMovingAverage200Day() {
        return movingAverage200Day;
    }

    /**
     * Currency the issuer reports its financials in ("USD", "TWD", "JPY", ...). Absent when the
     * currency is unknown, which is not the same as implicitly USD. Same field and same meaning as
     * <code>Fundamentals.reportedCurrency</code>.
     *
     * <p>Price fields on this response are always in the listing currency of the quoted symbol, so on an
     * ADR filing in a home currency the price and the per-share statement figures are in different
     * units. In that case <code>peRatio</code>, which would divide one by the other, is omitted rather
     * than computed, so treat it as possibly absent, not zero. <code>epsTTM</code> is still served, in
     * the currency named here.
     */
    public String getReportedCurrency() {
        return reportedCurrency;
    }

    /**
     * Listing lifecycle. Absent for an ordinarily listed stock, which is almost every ticker.
     *
     * <p><code>"DELISTED"</code> means the company no longer trades publicly and EVERY price field above
     * is frozen at the last trade before <code>delistedDate</code>. It is not a live quote, so do not
     * render <code>changePercent</code> as a market move.
     *
     * <p><code>"PENDING_DELISTING"</code> means a merger or take-private is scheduled but the stock still
     * trades and reports normally, so the figures above ARE current. Treat it as informational, never
     * as a data-quality warning.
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

    /**
     * Unix timestamp in milliseconds of when this response was served. Not the age of the price.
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
     * Present when the symbol is a fund covered by the ETF quote: API paths that answer it with the
     * fund's own fields (AUM, expense ratio, NAV, inception date), such as
     * <code>["/api/v1/etfs/SPY/quote"]</code>. Call <code>etfs().quote()</code> for those. Absent for
     * stocks and for funds the ETF quote does not cover.
     */
    public List<String> getSeeInstead() {
        return seeInstead;
    }
}
