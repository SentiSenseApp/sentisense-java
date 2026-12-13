package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Free float from <code>stocks().getFloat()</code>. An unknown ticker returns every field other
 * than <code>ticker</code> as <code>null</code>, not an error.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FloatInfo extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("freeFloat")
    private Double freeFloat;
    @JsonProperty("freeFloatPercent")
    private Double freeFloatPercent;
    @JsonProperty("effectiveDate")
    private String effectiveDate;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Shares available to trade publicly. <code>0</code> means the symbol has no free float, as with
     * funds such as SPY or QQQ. Shares outstanding is not on this response; read it from the
     * fundamentals endpoints.
     */
    public Double getFreeFloat() {
        return freeFloat;
    }

    /**
     * Free float as percentage points of shares outstanding: <code>92.1</code> means 92.1%.
     */
    public Double getFreeFloatPercent() {
        return freeFloatPercent;
    }

    /**
     * Date the float figure is effective: <code>"YYYY-MM-DD"</code> or <code>"YYYY-MM-DD
     * HH:mm:ss"</code> depending on the data source, so parse it leniently.
     */
    public String getEffectiveDate() {
        return effectiveDate;
    }
}
