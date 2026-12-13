package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One separately listed share class of a company, as carried in <code>shareClasses</code> on
 * <code>StockProfile</code> and on the primary class's <code>StockDetail</code> row.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ShareClass extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("primary")
    private Boolean primary;

    /**
     * The class's ticker, e.g. <code>"BRK.A"</code>.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * <code>true</code> for the company's primary class, which is always listed first.
     */
    public Boolean getPrimary() {
        return primary;
    }
}
