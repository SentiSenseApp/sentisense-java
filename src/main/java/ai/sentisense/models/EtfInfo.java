package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>EtfInfo</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EtfInfo extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("name")
    private String name;
    @JsonProperty("kbEntityId")
    private String kbEntityId;
    @JsonProperty("urlSlug")
    private String urlSlug;
    @JsonProperty("issuer")
    private String issuer;
    @JsonProperty("trackedIndex")
    private String trackedIndex;
    @JsonProperty("assetClass")
    private String assetClass;
    @JsonProperty("imageUrl")
    private String imageUrl;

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
     * The <code>kbEntityId</code> field.
     */
    public String getKbEntityId() {
        return kbEntityId;
    }

    /**
     * The <code>urlSlug</code> field.
     */
    public String getUrlSlug() {
        return urlSlug;
    }

    /**
     * The <code>issuer</code> field.
     */
    public String getIssuer() {
        return issuer;
    }

    /**
     * The <code>trackedIndex</code> field.
     */
    public String getTrackedIndex() {
        return trackedIndex;
    }

    /**
     * The <code>assetClass</code> field.
     */
    public String getAssetClass() {
        return assetClass;
    }

    /**
     * Curated landscape card image for the fund, suitable for a list row or a profile header. Distinct
     * from a square logo mark. Null when the fund has no curated image assigned.
     */
    public String getImageUrl() {
        return imageUrl;
    }
}
