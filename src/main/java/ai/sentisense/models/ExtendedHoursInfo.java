package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Extended-hours session view embedded in price / quote responses when the snapshot sees
 * pre-market (04:00–09:30 ET) or after-hours (16:00–20:00 ET) activity. <code>change</code> and
 * <code>changePercent</code> are computed by the server vs the regular-session
 * <code>currentPrice</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExtendedHoursInfo extends ApiObject {
    @JsonProperty("session")
    private String session;
    @JsonProperty("price")
    private Double price;
    @JsonProperty("change")
    private Double change;
    @JsonProperty("changePercent")
    private Double changePercent;

    /**
     * The <code>session</code> field.
     */
    public String getSession() {
        return session;
    }

    /**
     * The <code>price</code> field.
     */
    public Double getPrice() {
        return price;
    }

    /**
     * The <code>change</code> field.
     */
    public Double getChange() {
        return change;
    }

    /**
     * The <code>changePercent</code> field.
     */
    public Double getChangePercent() {
        return changePercent;
    }
}
