package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * How <code>institutional().getHolders()</code> chose the quarter it answered.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OwnershipSelection extends ApiObject {
    @JsonProperty("mode")
    private String mode;
    @JsonProperty("status")
    private String status;
    @JsonProperty("policyVersion")
    private String policyVersion;
    @JsonProperty("marketDefaultReportDate")
    private String marketDefaultReportDate;
    @JsonProperty("isStaleForMarket")
    private Boolean isStaleForMarket;

    /**
     * <code>EXPLICIT</code> when the request named a <code>reportDate</code>, <code>DEFAULT</code>
     * when the server chose.
     */
    public String getMode() {
        return mode;
    }

    /**
     * <code>settled</code> once the quarter's filing deadline has passed, <code>filing</code> before
     * that.
     */
    public String getStatus() {
        return status;
    }

    /**
     * Identifier of the quarter-selection rule, e.g. <code>"v2-sec-deadline-next-day"</code>.
     */
    public String getPolicyVersion() {
        return policyVersion;
    }

    /**
     * The newest eligible quarter across the market (ISO date).
     */
    public String getMarketDefaultReportDate() {
        return marketDefaultReportDate;
    }

    /**
     * True when this response is for an older quarter than <code>marketDefaultReportDate</code>. An
     * explicit <code>reportDate</code> is still the quarter you asked for.
     */
    public Boolean getIsStaleForMarket() {
        return isStaleForMarket;
    }
}
