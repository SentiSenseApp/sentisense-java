package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>StockImage</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StockImage extends ApiObject {
    @JsonProperty("iconUrl")
    private String iconUrl;
    @JsonProperty("logoUrl")
    private String logoUrl;

    /**
     * The <code>iconUrl</code> field.
     */
    public String getIconUrl() {
        return iconUrl;
    }

    /**
     * The <code>logoUrl</code> field.
     */
    public String getLogoUrl() {
        return logoUrl;
    }
}
