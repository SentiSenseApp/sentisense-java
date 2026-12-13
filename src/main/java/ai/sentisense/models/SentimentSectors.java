package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * The per-sector sentiment rollup returned by <code>marketMood().getSentimentSectors()</code>, a
 * daily precomputed snapshot. Before the first snapshot is built, <code>sectors</code> is empty
 * and the other fields are absent.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SentimentSectors extends ApiObject {
    @JsonProperty("schemaVersion")
    private String schemaVersion;
    @JsonProperty("generatedAt")
    private Long generatedAt;
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("narrative")
    private String narrative;
    @JsonProperty("marketConsensusRatio")
    private Double marketConsensusRatio;
    @JsonProperty("sectors")
    private List<SentimentSectorRow> sectors;

    /**
     * Snapshot schema version, e.g. <code>"1.0"</code>.
     */
    public String getSchemaVersion() {
        return schemaVersion;
    }

    /**
     * When the rollup was computed, epoch seconds.
     */
    public Long getGeneratedAt() {
        return generatedAt;
    }

    /**
     * New York calendar day the snapshot represents, ISO <code>YYYY-MM-DD</code>.
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * One-line summary: the most and least bullish sector, and the covered stock count.
     */
    public String getNarrative() {
        return narrative;
    }

    /**
     * The whole covered universe's directional-consensus ratio for the window, between -1 and 1: the
     * market reading each row's <code>consensusVsMarket</code> is measured against.
     */
    public Double getMarketConsensusRatio() {
        return marketConsensusRatio;
    }

    /**
     * One row per GICS sector.
     */
    public List<SentimentSectorRow> getSectors() {
        return sectors;
    }
}
