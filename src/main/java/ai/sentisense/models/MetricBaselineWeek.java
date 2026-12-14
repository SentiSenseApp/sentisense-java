package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One week of a {@link MetricBaseline}.
 *
 * <p>Units: <code>averageValue</code> and each day's <code>baselineValue</code> are plain means
 * over the metric rows stored for the entity in that week or on that day, breakdown rows (per
 * source and so on) included. They are not in the unit of <code>entityMetrics().getMetrics()</code>:
 * for <code>"mentions"</code> they typically sit several to more than ten times below the daily
 * counts. To judge whether a day is unusual, compare it with the metric's own trailing daily
 * values, such as the 30-day median from <code>getMetrics()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class MetricBaselineWeek extends ApiObject {
    @JsonProperty("weekOf")
    private String weekOf;
    @JsonProperty("averageValue")
    private Double averageValue;
    @JsonProperty("dataPoints")
    private Integer dataPoints;
    @JsonProperty("weekStartTimestamp")
    private Long weekStartTimestamp;
    @JsonProperty("dailyData")
    private List<MetricBaselineDay> dailyData;

    /**
     * ISO week label, e.g. <code>"2026-W50"</code>.
     */
    public String getWeekOf() {
        return weekOf;
    }

    /**
     * Mean of the week's stored rows, in the row unit described above.
     */
    public Double getAverageValue() {
        return averageValue;
    }

    /**
     * Number of stored rows behind <code>averageValue</code> (rows, not days).
     */
    public Integer getDataPoints() {
        return dataPoints;
    }

    /**
     * Start of the week (epoch milliseconds).
     */
    public Long getWeekStartTimestamp() {
        return weekStartTimestamp;
    }

    /**
     * Per-day breakdown within the week, only the days that have rows. May be absent.
     */
    public List<MetricBaselineDay> getDailyData() {
        return dailyData;
    }
}
