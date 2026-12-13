package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One recorded call associated with a stock move.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystCalledItCall extends ApiObject {
    @JsonProperty("firm")
    private String firm;
    @JsonProperty("analystName")
    private String analystName;
    @JsonProperty("attribution")
    private String attribution;
    @JsonProperty("priceTarget")
    private Double priceTarget;
    @JsonProperty("priorPriceTarget")
    private Double priorPriceTarget;
    @JsonProperty("publishedOn")
    private String publishedOn;
    @JsonProperty("daysBeforeMove")
    private Integer daysBeforeMove;

    /**
     * The <code>firm</code> field.
     */
    public String getFirm() {
        return firm;
    }

    /**
     * Always present; <code>null</code> when the publisher named nobody.
     */
    public String getAnalystName() {
        return analystName;
    }

    /**
     * The <code>attribution</code> field.
     */
    public String getAttribution() {
        return attribution;
    }

    /**
     * The <code>priceTarget</code> field.
     */
    public Double getPriceTarget() {
        return priceTarget;
    }

    /**
     * The <code>priorPriceTarget</code> field.
     */
    public Double getPriorPriceTarget() {
        return priorPriceTarget;
    }

    /**
     * Publication date, <code>"YYYY-MM-DD"</code>.
     */
    public String getPublishedOn() {
        return publishedOn;
    }

    /**
     * The <code>daysBeforeMove</code> field.
     */
    public Integer getDaysBeforeMove() {
        return daysBeforeMove;
    }
}
