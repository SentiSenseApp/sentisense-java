package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One ETF that holds a given stock. Returned by <code>stocks.getEtfs</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EtfMembership extends ApiObject {
    @JsonProperty("etfTicker")
    private String etfTicker;
    @JsonProperty("etfName")
    private String etfName;
    @JsonProperty("weightPct")
    private Double weightPct;
    @JsonProperty("asOfDate")
    private String asOfDate;

    /**
     * The fund's ticker.
     */
    public String getEtfTicker() {
        return etfTicker;
    }

    /**
     * The fund's name; the fund ticker when no name is known.
     */
    public String getEtfName() {
        return etfName;
    }

    /**
     * The stock's weight in the fund as a percentage (0 to 100, so <code>7.1</code> means 7.1%). For a
     * company with several listed share classes (GOOGL and GOOG, BRK.B and BRK.A) it is the combined
     * weight of all the classes in that fund, and every class returns the same rows.
     */
    public Double getWeightPct() {
        return weightPct;
    }

    /**
     * ISO date <code>YYYY-MM-DD</code> of this fund's holdings file. It is per fund, so rows in one
     * response can carry different dates. May be absent.
     */
    public String getAsOfDate() {
        return asOfDate;
    }
}
