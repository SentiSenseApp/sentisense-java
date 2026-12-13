package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Latest reading for one index, returned by <code>client.indexes().get()</code>.
 *
 * <p>Two archetypes share this envelope, and the difference is load-bearing. A <b>basket</b> index
 * (<code>fed-sentiment</code>, <code>ai-sentiment</code>) weight-averages tracked entities, so
 * <code>constituents</code>, <code>basketSize</code>, <code>coverage</code> and
 * <code>totalMentions</code> describe how the headline was built. A <b>composite</b> index
 * (<code>market-mood</code>) is built from signals rather than entities, so those four are
 * <code>null</code> *by construction*, not because data is missing. Branch on them; never treat
 * <code>null</code> there as an error.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class IndexSnapshot extends ApiObject {
    @JsonProperty("indexId")
    private String indexId;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("value")
    private Double value;
    @JsonProperty("scale")
    private String scale;
    @JsonProperty("coverage")
    private Double coverage;
    @JsonProperty("basketSize")
    private Integer basketSize;
    @JsonProperty("totalMentions")
    private Integer totalMentions;
    @JsonProperty("methodologyNote")
    private String methodologyNote;
    @JsonProperty("constituents")
    private List<IndexConstituent> constituents;

    /**
     * The <code>indexId</code> field.
     */
    public String getIndexId() {
        return indexId;
    }

    /**
     * The <code>displayName</code> field.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Date the reading covers, <code>"YYYY-MM-DD"</code>. Bucket start for weekly indexes.
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * The headline scalar, on <code>scale</code>.
     */
    public Double getValue() {
        return value;
    }

    /**
     * The <code>scale</code> field.
     */
    public String getScale() {
        return scale;
    }

    /**
     * Constituents that actually contributed. <code>null</code> on a composite index.
     */
    public Double getCoverage() {
        return coverage;
    }

    /**
     * Constituents in the basket on this date. <code>null</code> on a composite index.
     */
    public Integer getBasketSize() {
        return basketSize;
    }

    /**
     * Mentions behind the reading. <code>null</code> on a composite index.
     */
    public Integer getTotalMentions() {
        return totalMentions;
    }

    /**
     * How the value was computed, and what any <code>null</code> fields mean.
     */
    public String getMethodologyNote() {
        return methodologyNote;
    }

    /**
     * Per-entity breakdown. <code>null</code> on a composite index.
     */
    public List<IndexConstituent> getConstituents() {
        return constituents;
    }
}
