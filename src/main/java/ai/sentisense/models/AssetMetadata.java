package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Asset-type-specific detail on a congressional trade.
 *
 * <p><code>null</code> for plain <code>Stock</code>/<code>ETF</code> holdings. When present it is a
 * discriminated ("oneOf") shape keyed by <code>kind</code>. Today only options carry metadata; new
 * asset types slot in additively under their own <code>kind</code>. Only the fields relevant to
 * <code>kind</code> are present.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetMetadata extends ApiObject {
    @JsonProperty("kind")
    private String kind;
    @JsonProperty("optionType")
    private String optionType;
    @JsonProperty("strikePrice")
    private Double strikePrice;
    @JsonProperty("expirationDate")
    private String expirationDate;

    /**
     * Discriminator; currently only <code>"OPTION"</code>.
     */
    public String getKind() {
        return kind;
    }

    /**
     * <code>"CALL"</code> or <code>"PUT"</code> (OPTION).
     */
    public String getOptionType() {
        return optionType;
    }

    /**
     * Strike in dollars (OPTION).
     */
    public Double getStrikePrice() {
        return strikePrice;
    }

    /**
     * Expiry as ISO <code>"YYYY-MM-DD"</code> (OPTION).
     */
    public String getExpirationDate() {
        return expirationDate;
    }
}
