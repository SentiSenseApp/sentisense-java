package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One long put or call leg in an institution detail's <code>optionPositions</code>. One row per
 * ticker and side, so a filer holding both a put and a call on one underlying has two rows.
 * <code>valueUsd</code> is the notional exposure as disclosed, not premium paid, and is left out
 * of <code>totalValueUsd</code> and of every <code>portfolioWeight</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionOptionPosition extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("putCall")
    private String putCall;
    @JsonProperty("valueUsd")
    private Double valueUsd;
    @JsonProperty("shares")
    private Double shares;
    @JsonProperty("changeType")
    private String changeType;

    /**
     * The underlying's ticker.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Issuer name as disclosed on the filing.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * <code>PUT</code> or <code>CALL</code>.
     */
    public String getPutCall() {
        return putCall;
    }

    /**
     * Notional exposure in USD.
     */
    public Double getValueUsd() {
        return valueUsd;
    }

    /**
     * Underlying shares the contracts represent.
     */
    public Double getShares() {
        return shares;
    }

    /**
     * <code>NEW</code>, <code>INCREASED</code>, <code>DECREASED</code> or <code>UNCHANGED</code> vs
     * the prior quarter's same leg.
     */
    public String getChangeType() {
        return changeType;
    }
}
