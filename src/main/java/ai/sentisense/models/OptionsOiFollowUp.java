package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The open-interest follow-up for one contract, as carried by an aggregate's
 * <code>unusualOi</code> list: the same fields an unusual contract carries, keyed by symbol.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsOiFollowUp extends ApiObject {
    @JsonProperty("contract")
    private String contract;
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
     * Exchange-style option symbol.
     */
    public String getContract() {
        return contract;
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
