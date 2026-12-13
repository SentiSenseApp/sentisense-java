package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Trailing comparison span for an earnings-statistics window.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarningsStatisticsBaseline extends ApiObject {
    @JsonProperty("window")
    private EarningsStatisticsWindow window;
    @JsonProperty("classifiedEvents")
    private Integer classifiedEvents;
    @JsonProperty("completedReactions")
    private Integer completedReactions;
    @JsonProperty("distinctTickers")
    private Integer distinctTickers;
    @JsonProperty("beatRate")
    private Double beatRate;
    @JsonProperty("beatsFellRate")
    private Double beatsFellRate;
    @JsonProperty("coverageRatio")
    private Double coverageRatio;
    @JsonProperty("sufficientData")
    private Boolean sufficientData;

    /**
     * The <code>window</code> field.
     */
    public EarningsStatisticsWindow getWindow() {
        return window;
    }

    /**
     * The <code>classifiedEvents</code> field.
     */
    public Integer getClassifiedEvents() {
        return classifiedEvents;
    }

    /**
     * The <code>completedReactions</code> field.
     */
    public Integer getCompletedReactions() {
        return completedReactions;
    }

    /**
     * The <code>distinctTickers</code> field.
     */
    public Integer getDistinctTickers() {
        return distinctTickers;
    }

    /**
     * The <code>beatRate</code> field.
     */
    public Double getBeatRate() {
        return beatRate;
    }

    /**
     * The <code>beatsFellRate</code> field.
     */
    public Double getBeatsFellRate() {
        return beatsFellRate;
    }

    /**
     * The <code>coverageRatio</code> field.
     */
    public Double getCoverageRatio() {
        return coverageRatio;
    }

    /**
     * The <code>sufficientData</code> field.
     */
    public Boolean getSufficientData() {
        return sufficientData;
    }
}
