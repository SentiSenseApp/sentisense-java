package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>FundamentalsPeriod</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FundamentalsPeriod extends ApiObject {
    @JsonProperty("fiscalPeriod")
    private String fiscalPeriod;
    @JsonProperty("fiscalYear")
    private Integer fiscalYear;

    /**
     * The <code>fiscalPeriod</code> field.
     */
    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    /**
     * The <code>fiscalYear</code> field.
     */
    public Integer getFiscalYear() {
        return fiscalYear;
    }
}
