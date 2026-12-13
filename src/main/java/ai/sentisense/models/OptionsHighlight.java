package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One ticker's highest-premium unusual contract in the completed session.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsHighlight extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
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
    @JsonProperty("premiumPctl1y")
    private Double premiumPctl1y;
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
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("publishedAt")
    private String publishedAt;
    @JsonProperty("session")
    private String session;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>contract</code> field.
     */
    public String getContract() {
        return contract;
    }

    /**
     * The <code>type</code> field.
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
     * The <code>dte</code> field.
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
     * Percentile against this ticker's trailing-year largest daily unusual premiums, 0-100.
     */
    public Double getPremiumPctl1y() {
        return premiumPctl1y;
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
     * The <code>oiConfirmation</code> field.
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
     * The <code>oiVintage</code> field.
     */
    public String getOiVintage() {
        return oiVintage;
    }

    /**
     * Completed session, ISO calendar day.
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * UTC ISO timestamp when the build published this highlight.
     */
    public String getPublishedAt() {
        return publishedAt;
    }

    /**
     * <code>completed</code> for an end-of-day session.
     */
    public String getSession() {
        return session;
    }
}
