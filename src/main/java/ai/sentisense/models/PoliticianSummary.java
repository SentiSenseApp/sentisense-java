package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Summary statistics for a tracked politician.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PoliticianSummary extends ApiObject {
    @JsonProperty("urlSlug")
    private String urlSlug;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("firstName")
    private String firstName;
    @JsonProperty("lastName")
    private String lastName;
    @JsonProperty("chamber")
    private String chamber;
    @JsonProperty("party")
    private String party;
    @JsonProperty("state")
    private String state;
    @JsonProperty("bioguideId")
    private String bioguideId;
    @JsonProperty("imageUrl")
    private String imageUrl;
    @JsonProperty("kbEntityId")
    private String kbEntityId;
    @JsonProperty("totalTrades")
    private Integer totalTrades;
    @JsonProperty("purchaseCount")
    private Integer purchaseCount;
    @JsonProperty("saleCount")
    private Integer saleCount;
    @JsonProperty("latestTradeDate")
    private String latestTradeDate;
    @JsonProperty("sentiSenseScore")
    private Double sentiSenseScore;
    @JsonProperty("former")
    private Boolean former;
    @JsonProperty("servedUntil")
    private String servedUntil;

    /**
     * The <code>urlSlug</code> field.
     */
    public String getUrlSlug() {
        return urlSlug;
    }

    /**
     * The <code>displayName</code> field.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * The <code>firstName</code> field.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * The <code>lastName</code> field.
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * The <code>chamber</code> field.
     */
    public String getChamber() {
        return chamber;
    }

    /**
     * The <code>party</code> field.
     */
    public String getParty() {
        return party;
    }

    /**
     * The <code>state</code> field.
     */
    public String getState() {
        return state;
    }

    /**
     * The <code>bioguideId</code> field.
     */
    public String getBioguideId() {
        return bioguideId;
    }

    /**
     * The <code>imageUrl</code> field.
     */
    public String getImageUrl() {
        return imageUrl;
    }

    /**
     * The <code>kbEntityId</code> field.
     */
    public String getKbEntityId() {
        return kbEntityId;
    }

    /**
     * The <code>totalTrades</code> field.
     */
    public Integer getTotalTrades() {
        return totalTrades;
    }

    /**
     * The <code>purchaseCount</code> field.
     */
    public Integer getPurchaseCount() {
        return purchaseCount;
    }

    /**
     * The <code>saleCount</code> field.
     */
    public Integer getSaleCount() {
        return saleCount;
    }

    /**
     * The <code>latestTradeDate</code> field.
     */
    public String getLatestTradeDate() {
        return latestTradeDate;
    }

    /**
     * The <code>sentiSenseScore</code> field.
     */
    public Double getSentiSenseScore() {
        return sentiSenseScore;
    }

    /**
     * True for a member who has left Congress. The members roster serves only sitting members, so this
     * reads true only on a member detail or directory response. Render the tense accordingly ("Former
     * Senator").
     */
    public Boolean getFormer() {
        return former;
    }

    /**
     * Year the member left Congress, e.g. <code>"2021"</code>. Null for a sitting member.
     */
    public String getServedUntil() {
        return servedUntil;
    }
}
