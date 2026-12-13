package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One entry in the member discovery directory: identity and page slug, no trade data.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PoliticianDirectoryEntry extends ApiObject {
    @JsonProperty("urlSlug")
    private String urlSlug;
    @JsonProperty("displayName")
    private String displayName;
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
     * True for a member who has left Congress.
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
