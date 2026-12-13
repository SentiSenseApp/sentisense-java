package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Totals over every holding that matches a filtered institution detail request, not just the
 * returned page. <code>priorValueUsd</code> and <code>estimatedFlowUsd</code> are present only
 * when the detail's <code>comparisonStatus</code> is <code>AVAILABLE</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionMatchTotals extends ApiObject {
    @JsonProperty("count")
    private Integer count;
    @JsonProperty("valueUsd")
    private Double valueUsd;
    @JsonProperty("priorValueUsd")
    private Double priorValueUsd;
    @JsonProperty("estimatedFlowUsd")
    private Double estimatedFlowUsd;

    /**
     * The <code>count</code> field.
     */
    public Integer getCount() {
        return count;
    }

    /**
     * The <code>valueUsd</code> field.
     */
    public Double getValueUsd() {
        return valueUsd;
    }

    /**
     * The <code>priorValueUsd</code> field.
     */
    public Double getPriorValueUsd() {
        return priorValueUsd;
    }

    /**
     * The <code>estimatedFlowUsd</code> field.
     */
    public Double getEstimatedFlowUsd() {
        return estimatedFlowUsd;
    }
}
