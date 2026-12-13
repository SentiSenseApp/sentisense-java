package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>EtfHolding</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EtfHolding extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("name")
    private String name;
    @JsonProperty("weightPct")
    private Double weightPct;
    @JsonProperty("firstSeen")
    private String firstSeen;
    @JsonProperty("exchange")
    private String exchange;
    @JsonProperty("localTicker")
    private String localTicker;
    @JsonProperty("linkedTicker")
    private String linkedTicker;

    /**
     * The symbol as the issuer filed it. For an international fund this is the local exchange code,
     * not a US ticker, so resolve stocks with <code>linkedTicker</code> instead.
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
     * Weight in the fund as a percentage (0-100).
     */
    public Double getWeightPct() {
        return weightPct;
    }

    /**
     * ISO date "YYYY-MM-DD". First date this holding appeared in the composition.
     */
    public String getFirstSeen() {
        return firstSeen;
    }

    /**
     * Listing venue the issuer reported for this position, verbatim (e.g. "NYSE", "SIX Swiss
     * Exchange"). Null when the source carries no venue column.
     */
    public String getExchange() {
        return exchange;
    }

    /**
     * The symbol as listed on <code>exchange</code>. Same value as <code>ticker</code>, named to make
     * it clear the symbol is venue-local and may not identify a US company.
     */
    public String getLocalTicker() {
        return localTicker;
    }

    /**
     * The US stock symbol this holding resolves to, or null when it cannot be resolved to one.
     */
    public String getLinkedTicker() {
        return linkedTicker;
    }
}
