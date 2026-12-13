package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One issuer's convertible bonds as institutions reported them on Form 13F for a quarter: a row of
 * <code>institutional().getBondFlows()</code>. Positions are grouped by the issuer's equity
 * ticker.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionalBondFlow extends ApiObject {
    @JsonProperty("baseTicker")
    private String baseTicker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("positionCount")
    private Integer positionCount;
    @JsonProperty("totalValue")
    private Double totalValue;
    @JsonProperty("netSharesChange")
    private Double netSharesChange;
    @JsonProperty("bondTickers")
    private String bondTickers;
    @JsonProperty("hedgeFundCount")
    private Integer hedgeFundCount;

    /**
     * The equity ticker the issuer's bonds are grouped under, e.g. <code>"ABNB"</code>.
     */
    public String getBaseTicker() {
        return baseTicker;
    }

    /**
     * Company name; <code>null</code> when no name is on record for the issuer.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Institutional positions in this issuer's bonds.
     */
    public Integer getPositionCount() {
        return positionCount;
    }

    /**
     * Total value of those positions, in US dollars.
     */
    public Double getTotalValue() {
        return totalValue;
    }

    /**
     * Net change in shares or units held, summed across the positions.
     */
    public Double getNetSharesChange() {
        return netSharesChange;
    }

    /**
     * The bond notations held, as ONE comma-separated string on the wire, not an array: for example
     * <code>"ABNB 0 03/15/26, ABNB 0.5 06/15/27"</code>. Split it on <code>", "</code> for a list.
     */
    public String getBondTickers() {
        return bondTickers;
    }

    /**
     * Hedge funds holding this issuer's bonds.
     */
    public Integer getHedgeFundCount() {
        return hedgeFundCount;
    }
}
