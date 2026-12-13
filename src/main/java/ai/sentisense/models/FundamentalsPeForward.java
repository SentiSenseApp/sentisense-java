package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The forward P/E at the latest price, in <code>FundamentalsPe.getForward()</code>: the price over
 * the analysts' mean EPS estimate for the next twelve months (adjusted consensus, a different
 * basis from trailing). Its price is the one behind <code>trailing.priceAsOf</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FundamentalsPeForward extends ApiObject {
    @JsonProperty("basis")
    private String basis;
    @JsonProperty("method")
    private String method;
    @JsonProperty("statistic")
    private String statistic;
    @JsonProperty("epsNTM")
    private Double epsNTM;
    @JsonProperty("peRatio")
    private Double peRatio;
    @JsonProperty("notMeaningful")
    private Boolean notMeaningful;
    @JsonProperty("estimatesRefreshedOn")
    private String estimatesRefreshedOn;
    @JsonProperty("unavailableReason")
    private String unavailableReason;
    @JsonProperty("fy1")
    private FundamentalsPeFiscalYear fy1;
    @JsonProperty("fy2")
    private FundamentalsPeFiscalYear fy2;

    /**
     * <code>"ADJUSTED_CONSENSUS"</code>.
     */
    public String getBasis() {
        return basis;
    }

    /**
     * <code>"NTM_FY1_FY2_TIME_WEIGHTED"</code>.
     */
    public String getMethod() {
        return method;
    }

    /**
     * <code>"MEAN"</code>.
     */
    public String getStatistic() {
        return statistic;
    }

    /**
     * Mean EPS estimate for the next twelve months.
     */
    public Double getEpsNTM() {
        return epsNTM;
    }

    /**
     * <code>null</code> when <code>notMeaningful</code> is true or <code>unavailableReason</code>
     * is set.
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

    /**
     * The day the estimates were last refreshed, <code>"YYYY-MM-DD"</code>.
     */
    public String getEstimatesRefreshedOn() {
        return estimatesRefreshedOn;
    }

    /**
     * Why there is no figure, e.g. <code>"NO_ESTIMATES"</code> or <code>"STALE_ESTIMATES"</code>;
     * <code>null</code> when there is one.
     */
    public String getUnavailableReason() {
        return unavailableReason;
    }

    /**
     * The current fiscal year, PRO. A free key gets it for the sample companies and no
     * <code>fy1</code> key for any other ticker. <code>null</code> when absent or when the year has
     * no usable estimate.
     */
    public FundamentalsPeFiscalYear getFy1() {
        return fy1;
    }

    /**
     * The next fiscal year, PRO, served like <code>fy1</code>.
     */
    public FundamentalsPeFiscalYear getFy2() {
        return fy2;
    }
}
