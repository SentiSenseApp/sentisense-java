package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Per-index discovery row returned by <code>client.indexes().list()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class IndexListing extends ApiObject {
    @JsonProperty("indexId")
    private String indexId;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("description")
    private String description;
    @JsonProperty("scale")
    private String scale;
    @JsonProperty("accessTier")
    private String accessTier;
    @JsonProperty("canonicalUrl")
    private String canonicalUrl;

    /**
     * The <code>indexId</code> field.
     */
    public String getIndexId() {
        return indexId;
    }

    /**
     * The <code>displayName</code> field.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * One-sentence summary, suitable for a card subtitle.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Output scale: <code>"SENTIMENT"</code> (signed, -1 to +1) or <code>"PERCENT_0_100"</code>. Set
     * axis bounds from this, not from the id.
     */
    public String getScale() {
        return scale;
    }

    /**
     * Access tier: <code>"free"</code> or <code>"pro"</code>. Every index is <code>"free"</code>
     * today; read it rather than assuming.
     */
    public String getAccessTier() {
        return accessTier;
    }

    /**
     * Richest view of this index, which is NOT always the detail route. Market Mood points at
     * <code>/api/v2/market-mood</code>, which carries a phase band, weekly change, per-signal
     * breakdown and per-sector map that the shared envelope cannot hold. Every advertised
     * <code>indexId</code> still resolves on <code>Indexes.get</code>, so a generic client can iterate
     * the listing without special-casing anything.
     */
    public String getCanonicalUrl() {
        return canonicalUrl;
    }
}
