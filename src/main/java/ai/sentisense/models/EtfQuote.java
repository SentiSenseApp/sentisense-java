package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Quote snapshot for an ETF from <code>GET /api/v1/etfs/{ticker}/quote</code>: the same price-side
 * fields as the stock quote, with fund facts (AUM, expense ratio, NAV, inception date) in place of
 * market cap, P/E and EPS.
 *
 * <p>Every field except <code>ticker</code> and <code>timestamp</code> is left out of the response
 * when unknown rather than sent as <code>null</code>, so check for presence before rendering.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EtfQuote extends ApiObject {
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
    @JsonProperty("dividendYield")
    private Double dividendYield;
    @JsonProperty("aum")
    private Double aum;
    @JsonProperty("expenseRatio")
    private Double expenseRatio;
    @JsonProperty("nav")
    private Double nav;
    @JsonProperty("inceptionDate")
    private String inceptionDate;
    @JsonProperty("timestamp")
    private Long timestamp;
    @JsonProperty("priceAsOf")
    private Long priceAsOf;
    @JsonProperty("extendedHours")
    private ExtendedHoursInfo extendedHours;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Regular-session price, delayed. During regular hours: the most recent regular-session value.
     * Otherwise: the most recent regular-session close.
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
     * Change in percentage points: <code>-0.21</code> means -0.21%.
     */
    public Double getChangePercent() {
        return changePercent;
    }

    /**
     * Shares traded in the session.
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
     * Trailing-12-month dividend yield as a fraction, not percentage points: <code>0.0099</code> is a
     * 0.99% yield.
     */
    public Double getDividendYield() {
        return dividendYield;
    }

    /**
     * Assets under management, in USD. The fund analogue of a stock's market cap.
     */
    public Double getAum() {
        return aum;
    }

    /**
     * Annual expense ratio as a fraction: <code>0.0009</code> is 0.09%.
     */
    public Double getExpenseRatio() {
        return expenseRatio;
    }

    /**
     * Net asset value per share, in USD.
     */
    public Double getNav() {
        return nav;
    }

    /**
     * Fund inception date, ISO <code>"YYYY-MM-DD"</code>.
     */
    public String getInceptionDate() {
        return inceptionDate;
    }

    /**
     * Unix timestamp in MILLISECONDS of when this response was served. Not the age of the price.
     */
    public Long getTimestamp() {
        return timestamp;
    }

    /**
     * Unix timestamp in MILLISECONDS of the market data behind <code>currentPrice</code>. Read this
     * for freshness rather than <code>timestamp</code>. Absent when the price cannot be dated, so
     * treat an absent value as unknown age, not as fresh.
     */
    public Long getPriceAsOf() {
        return priceAsOf;
    }

    /**
     * Pre-market or after-hours view. Absent during regular hours, overnight and weekends.
     */
    public ExtendedHoursInfo getExtendedHours() {
        return extendedHours;
    }
}
