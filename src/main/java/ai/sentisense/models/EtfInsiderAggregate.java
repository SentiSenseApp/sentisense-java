package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response model <code>EtfInsiderAggregate</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EtfInsiderAggregate extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("asOfDate")
    private String asOfDate;
    @JsonProperty("computedAt")
    private Long computedAt;
    @JsonProperty("lookbackDays")
    private Integer lookbackDays;
    @JsonProperty("coverage")
    private EtfAggregateCoverage coverage;
    @JsonProperty("weightedNetFlow")
    private WeightedNetFlow weightedNetFlow;
    @JsonProperty("topContributors")
    private List<EtfInsiderContributor> topContributors;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * ISO date "YYYY-MM-DD". Composition snapshot date.
     */
    public String getAsOfDate() {
        return asOfDate;
    }

    /**
     * Epoch seconds when this rollup was computed.
     */
    public Long getComputedAt() {
        return computedAt;
    }

    /**
     * The <code>lookbackDays</code> field.
     */
    public Integer getLookbackDays() {
        return lookbackDays;
    }

    /**
     * The <code>coverage</code> field.
     */
    public EtfAggregateCoverage getCoverage() {
        return coverage;
    }

    /**
     * The <code>weightedNetFlow</code> field.
     */
    public WeightedNetFlow getWeightedNetFlow() {
        return weightedNetFlow;
    }

    /**
     * Top contributors (up to 10) by absolute weighted-net-dollar contribution.
     */
    public List<EtfInsiderContributor> getTopContributors() {
        return topContributors;
    }
}
