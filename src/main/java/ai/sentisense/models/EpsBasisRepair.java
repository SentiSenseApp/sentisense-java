package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * How one period's EPS was restated to the current share basis, on the rows that carry it.
 *
 * <p>Reproduce the original figure by dividing the served value by <code>multiplier</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EpsBasisRepair extends ApiObject {
    @JsonProperty("fields")
    private List<String> fields;
    @JsonProperty("multiplier")
    private Double multiplier;
    @JsonProperty("splitExecutionDates")
    private List<String> splitExecutionDates;

    /**
     * Which EPS fields on the row were restated, in the order <code>epsBasic</code>,
     * <code>epsDiluted</code>, <code>eps</code>.
     */
    public List<String> getFields() {
        return fields;
    }

    /**
     * Restated value divided by the value the provider reported: <code>0.25</code> for a 4-for-1
     * split.
     */
    public Double getMultiplier() {
        return multiplier;
    }

    /**
     * Execution dates of the splits the provider had not applied to this row's EPS, newest first, as
     * <code>YYYY-MM-DD</code>.
     */
    public List<String> getSplitExecutionDates() {
        return splitExecutionDates;
    }
}
