package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One day inside a {@link MetricBaselineWeek}.
 *
 * <p><code>baselineValue</code> is a mean over the metric rows stored for that day, breakdown rows
 * included, so it is not in the unit of <code>entityMetrics().getMetrics()</code> (see
 * {@link MetricBaselineWeek}).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class MetricBaselineDay extends ApiObject {
    @JsonProperty("dayOfWeek")
    private String dayOfWeek;
    @JsonProperty("baselineValue")
    private Double baselineValue;
    @JsonProperty("dataPoints")
    private Integer dataPoints;
    @JsonProperty("hasReliableData")
    private Boolean hasReliableData;
    @JsonProperty("dayName")
    private String dayName;

    /**
     * The day, <code>"MONDAY"</code> through <code>"SUNDAY"</code>.
     */
    public String getDayOfWeek() {
        return dayOfWeek;
    }

    /**
     * Mean of the stored rows for that day, in the row unit, not the daily series' unit.
     */
    public Double getBaselineValue() {
        return baselineValue;
    }

    /**
     * Number of stored rows behind <code>baselineValue</code> (rows, not days).
     */
    public Integer getDataPoints() {
        return dataPoints;
    }

    /**
     * <code>true</code> when enough data stands behind the value to read it as a baseline: at least 3
     * stored rows for a historical baseline, enough contributing peers for a peer baseline.
     */
    public Boolean getHasReliableData() {
        return hasReliableData;
    }

    /**
     * The same day as <code>dayOfWeek</code>, as an English display name: <code>"Monday"</code>
     * through <code>"Sunday"</code>.
     */
    public String getDayName() {
        return dayName;
    }
}
