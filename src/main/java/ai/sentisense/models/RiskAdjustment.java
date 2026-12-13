package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One graded deduction applied to a rated stock's score.
 *
 * <p>A condition is graded rather than binary, so <code>points</code> is the share of the 12-point
 * maximum this one actually cost. Only active conditions appear, and <code>penaltyPoints</code> is
 * the sum of these.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class RiskAdjustment extends ApiObject {
    @JsonProperty("condition")
    private String condition;
    @JsonProperty("points")
    private Double points;

    /**
     * Which condition, by the same key <code>riskConditions</code> reports.
     */
    public String getCondition() {
        return condition;
    }

    /**
     * Points deducted, to one decimal, up to 12 for a single condition.
     */
    public Double getPoints() {
        return points;
    }
}
