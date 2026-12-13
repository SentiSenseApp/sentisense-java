package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Percentile context for <code>OptionsAggregate</code>, against that ticker's own trailing history
 * rather than against other tickers.
 *
 * <p>A percentile whose window holds too few observations is omitted while the baseline builds, which
 * is why a covered ticker can answer with readings and no percentiles.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsContext extends ApiObject {
    @JsonProperty("pcVolPctl1y")
    private Double pcVolPctl1y;
    @JsonProperty("pcVolPctl5y")
    private Double pcVolPctl5y;
    @JsonProperty("pcOiPctl1y")
    private Double pcOiPctl1y;
    @JsonProperty("ivRank1y")
    private Double ivRank1y;
    @JsonProperty("skewPctl1y")
    private Double skewPctl1y;
    @JsonProperty("unusualPremiumPctl1y")
    private Double unusualPremiumPctl1y;
    @JsonProperty("observations1y")
    private Integer observations1y;

    /**
     * The <code>pcVolPctl1y</code> field.
     */
    public Double getPcVolPctl1y() {
        return pcVolPctl1y;
    }

    /**
     * The <code>pcVolPctl5y</code> field.
     */
    public Double getPcVolPctl5y() {
        return pcVolPctl5y;
    }

    /**
     * The <code>pcOiPctl1y</code> field.
     */
    public Double getPcOiPctl1y() {
        return pcOiPctl1y;
    }

    /**
     * Where today's at-the-money implied volatility sits in its own trailing year.
     */
    public Double getIvRank1y() {
        return ivRank1y;
    }

    /**
     * The <code>skewPctl1y</code> field.
     */
    public Double getSkewPctl1y() {
        return skewPctl1y;
    }

    /**
     * Percentile of this session's largest unusual premium within its trailing year, 0-100.
     */
    public Double getUnusualPremiumPctl1y() {
        return unusualPremiumPctl1y;
    }

    /**
     * The <code>observations1y</code> field.
     */
    public Integer getObservations1y() {
        return observations1y;
    }
}
