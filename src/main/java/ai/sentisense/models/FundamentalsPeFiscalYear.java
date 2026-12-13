package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One fiscal year's consensus, in <code>FundamentalsPeForward.getFy1()</code> and
 * <code>getFy2()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FundamentalsPeFiscalYear extends ApiObject {
    @JsonProperty("fiscalPeriodEnd")
    private String fiscalPeriodEnd;
    @JsonProperty("estimateMean")
    private Double estimateMean;
    @JsonProperty("weight")
    private Double weight;
    @JsonProperty("peRatio")
    private Double peRatio;
    @JsonProperty("notMeaningful")
    private Boolean notMeaningful;

    /**
     * Last day of the fiscal year, <code>"YYYY-MM-DD"</code>.
     */
    public String getFiscalPeriodEnd() {
        return fiscalPeriodEnd;
    }

    /**
     * The analysts' mean EPS estimate for the year.
     */
    public Double getEstimateMean() {
        return estimateMean;
    }

    /**
     * The year's weight in <code>epsNTM</code>; <code>null</code> when there is no
     * <code>epsNTM</code>.
     */
    public Double getWeight() {
        return weight;
    }

    /**
     * The price over <code>estimateMean</code>; <code>null</code> when <code>notMeaningful</code>
     * is true.
     */
    public Double getPeRatio() {
        return peRatio;
    }

    /**
     * The <code>notMeaningful</code> field.
     */
    public Boolean getNotMeaningful() {
        return notMeaningful;
    }
}
