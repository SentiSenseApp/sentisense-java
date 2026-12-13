package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response model <code>StockProfile</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StockProfile extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("name")
    private String name;
    @JsonProperty("ceo")
    private String ceo;
    @JsonProperty("sector")
    private String sector;
    @JsonProperty("industry")
    private String industry;
    @JsonProperty("marketCap")
    private Double marketCap;
    @JsonProperty("description")
    private String description;
    @JsonProperty("listingStatus")
    private String listingStatus;
    @JsonProperty("delistedDate")
    private String delistedDate;
    @JsonProperty("delistingReason")
    private String delistingReason;
    @JsonProperty("imageUrl")
    private String imageUrl;
    @JsonProperty("shareClasses")
    private List<ShareClass> shareClasses;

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
     * The <code>ceo</code> field.
     */
    public String getCeo() {
        return ceo;
    }

    /**
     * The <code>sector</code> field.
     */
    public String getSector() {
        return sector;
    }

    /**
     * The <code>industry</code> field.
     */
    public String getIndustry() {
        return industry;
    }

    /**
     * The <code>marketCap</code> field.
     */
    public Double getMarketCap() {
        return marketCap;
    }

    /**
     * The <code>description</code> field.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Listing lifecycle. Absent for an ordinarily listed stock. See
     * <code>StockPrice.listingStatus</code> for what <code>"DELISTED"</code> and
     * <code>"PENDING_DELISTING"</code> mean for the rest of the payload.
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
     * For a tracked ETF ticker, the curated landscape card image for the fund: the same value returned
     * by <code>EtfInfo.imageUrl</code>. Separate from <code>logoUrl</code> and <code>iconUrl</code>,
     * which are square branding marks. Absent when no curated image is assigned, and for ordinary
     * stocks.
     */
    public String getImageUrl() {
        return imageUrl;
    }

    /**
     * Every separately listed class of a multi-class company, primary first: <code>GOOGL</code> then
     * <code>GOOG</code>, <code>BRK.B</code> then <code>BRK.A</code>, <code>ZG</code> then
     * <code>Z</code>. The same whichever class you request. Absent for a single-class company and for
     * ETFs.
     */
    public List<ShareClass> getShareClasses() {
        return shareClasses;
    }
}
