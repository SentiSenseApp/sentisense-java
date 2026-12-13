package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A congressional STOCK Act trade disclosure.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CongressTrade extends ApiObject {
    @JsonProperty("politicianName")
    private String politicianName;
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
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("assetDescription")
    private String assetDescription;
    @JsonProperty("assetType")
    private String assetType;
    @JsonProperty("assetMetadata")
    private AssetMetadata assetMetadata;
    @JsonProperty("transactionType")
    private String transactionType;
    @JsonProperty("transactionDate")
    private String transactionDate;
    @JsonProperty("disclosureDate")
    private String disclosureDate;
    @JsonProperty("disclosureDelayDays")
    private Integer disclosureDelayDays;
    @JsonProperty("amountRange")
    private String amountRange;
    @JsonProperty("amountMin")
    private Double amountMin;
    @JsonProperty("amountMax")
    private Double amountMax;
    @JsonProperty("owner")
    private String owner;
    @JsonProperty("urlSlug")
    private String urlSlug;
    @JsonProperty("sentiSenseScore")
    private Double sentiSenseScore;

    /**
     * The <code>politicianName</code> field.
     */
    public String getPoliticianName() {
        return politicianName;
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
     * Party affiliation, or <code>null</code> when the disclosure carries none. Nulls are uncommon but
     * real on the ticker-scoped feed, so build a label from what is present rather than interpolating
     * this directly.
     */
    public String getParty() {
        return party;
    }

    /**
     * Two-letter state, or <code>null</code> when the disclosure carries none. Same caveat as
     * <code>party</code>.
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
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>assetDescription</code> field.
     */
    public String getAssetDescription() {
        return assetDescription;
    }

    /**
     * The <code>assetType</code> field.
     */
    public String getAssetType() {
        return assetType;
    }

    /**
     * Structured asset detail, or <code>null</code>/absent for plain stocks and ETFs. For options
     * carries optionType/strikePrice/expirationDate under <code>kind: "OPTION"</code>.
     */
    public AssetMetadata getAssetMetadata() {
        return assetMetadata;
    }

    /**
     * The <code>transactionType</code> field.
     */
    public String getTransactionType() {
        return transactionType;
    }

    /**
     * The <code>transactionDate</code> field.
     */
    public String getTransactionDate() {
        return transactionDate;
    }

    /**
     * The <code>disclosureDate</code> field.
     */
    public String getDisclosureDate() {
        return disclosureDate;
    }

    /**
     * The <code>disclosureDelayDays</code> field.
     */
    public Integer getDisclosureDelayDays() {
        return disclosureDelayDays;
    }

    /**
     * Raw STOCK Act range (e.g., "$1,001 - $15,000").
     */
    public String getAmountRange() {
        return amountRange;
    }

    /**
     * The <code>amountMin</code> field.
     */
    public Double getAmountMin() {
        return amountMin;
    }

    /**
     * The <code>amountMax</code> field.
     */
    public Double getAmountMax() {
        return amountMax;
    }

    /**
     * The <code>owner</code> field.
     */
    public String getOwner() {
        return owner;
    }

    /**
     * The <code>urlSlug</code> field.
     */
    public String getUrlSlug() {
        return urlSlug;
    }

    /**
     * The <code>sentiSenseScore</code> field.
     */
    public Double getSentiSenseScore() {
        return sentiSenseScore;
    }
}
