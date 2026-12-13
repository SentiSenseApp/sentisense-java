package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A contract whose session volume far exceeds its open interest: fresh positioning.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsUnusualContract extends ApiObject {
    @JsonProperty("contract")
    private String contract;
    @JsonProperty("type")
    private String type;
    @JsonProperty("strike")
    private Double strike;
    @JsonProperty("expiry")
    private String expiry;
    @JsonProperty("dte")
    private Integer dte;
    @JsonProperty("volume")
    private Double volume;
    @JsonProperty("oi")
    private Double oi;
    @JsonProperty("volOiRatio")
    private Double volOiRatio;
    @JsonProperty("premium")
    private Double premium;
    @JsonProperty("oiPrior")
    private Double oiPrior;
    @JsonProperty("oiNext")
    private Double oiNext;
    @JsonProperty("oiChange")
    private Double oiChange;
    @JsonProperty("oiConfirmation")
    private String oiConfirmation;
    @JsonProperty("oiObservedAt")
    private Long oiObservedAt;
    @JsonProperty("oiVintage")
    private String oiVintage;

    /**
     * Exchange-style option symbol, e.g. <code>"NVDA260821C00200000"</code>.
     */
    public String getContract() {
        return contract;
    }

    /**
     * Side of the contract. Arrives lower case (<code>"call"</code> / <code>"put"</code>), so compare
     * case-insensitively.
     */
    public String getType() {
        return type;
    }

    /**
     * The <code>strike</code> field.
     */
    public Double getStrike() {
        return strike;
    }

    /**
     * The <code>expiry</code> field.
     */
    public String getExpiry() {
        return expiry;
    }

    /**
     * Days to expiry.
     */
    public Integer getDte() {
        return dte;
    }

    /**
     * The <code>volume</code> field.
     */
    public Double getVolume() {
        return volume;
    }

    /**
     * The <code>oi</code> field.
     */
    public Double getOi() {
        return oi;
    }

    /**
     * The <code>volOiRatio</code> field.
     */
    public Double getVolOiRatio() {
        return volOiRatio;
    }

    /**
     * Volume times the closing mark times 100: an estimate at the mark, not money paid. On a session
     * completed from a secondary feed it is valued at the contract's last trade instead.
     */
    public Double getPremium() {
        return premium;
    }

    /**
     * The <code>oiPrior</code> field.
     */
    public Double getOiPrior() {
        return oiPrior;
    }

    /**
     * The <code>oiNext</code> field.
     */
    public Double getOiNext() {
        return oiNext;
    }

    /**
     * The <code>oiChange</code> field.
     */
    public Double getOiChange() {
        return oiChange;
    }

    /**
     * Net open-interest change: opened, closed, mixed, pending, or unmatched.
     */
    public String getOiConfirmation() {
        return oiConfirmation;
    }

    /**
     * Open-interest observation time in UTC epoch seconds.
     */
    public Long getOiObservedAt() {
        return oiObservedAt;
    }

    /**
     * Which chain supplied the observed open interest.
     */
    public String getOiVintage() {
        return oiVintage;
    }
}
