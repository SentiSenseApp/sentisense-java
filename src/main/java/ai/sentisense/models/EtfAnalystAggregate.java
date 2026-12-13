package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response model <code>EtfAnalystAggregate</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EtfAnalystAggregate extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("asOfDate")
    private String asOfDate;
    @JsonProperty("computedAt")
    private Long computedAt;
    @JsonProperty("coverage")
    private EtfAggregateCoverage coverage;
    @JsonProperty("weightedConsensus")
    private WeightedConsensus weightedConsensus;
    @JsonProperty("topContributors")
    private List<EtfAnalystContributor> topContributors;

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
     * The <code>coverage</code> field.
     */
    public EtfAggregateCoverage getCoverage() {
        return coverage;
    }

    /**
     * The <code>weightedConsensus</code> field.
     */
    public WeightedConsensus getWeightedConsensus() {
        return weightedConsensus;
    }

    /**
     * Top contributors (up to 10) by absolute contribution to the weighted upside.
     */
    public List<EtfAnalystContributor> getTopContributors() {
        return topContributors;
    }
}
