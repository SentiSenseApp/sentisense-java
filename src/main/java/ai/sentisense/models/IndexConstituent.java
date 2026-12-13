package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One entity's row in a basket index's constituent breakdown.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class IndexConstituent extends ApiObject {
    @JsonProperty("kbEntityId")
    private String kbEntityId;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("role")
    private String role;
    @JsonProperty("weight")
    private Double weight;
    @JsonProperty("value")
    private Double value;
    @JsonProperty("mentionsCount")
    private Integer mentionsCount;
    @JsonProperty("staleness")
    private String staleness;
    @JsonProperty("contribution")
    private Double contribution;
    @JsonProperty("link")
    private String link;

    /**
     * Ontology entity id, resolvable via the entities API.
     */
    public String getKbEntityId() {
        return kbEntityId;
    }

    /**
     * The <code>displayName</code> field.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * The entity's role in this basket; the role is what carries the weight.
     */
    public String getRole() {
        return role;
    }

    /**
     * Relative weight on this date. <code>0</code> when <code>staleness</code> is
     * <code>"OUT_OF_SEGMENT"</code>.
     */
    public Double getWeight() {
        return weight;
    }

    /**
     * The entity's own reading.
     */
    public Double getValue() {
        return value;
    }

    /**
     * Mentions behind that reading in the lookback window.
     */
    public Integer getMentionsCount() {
        return mentionsCount;
    }

    /**
     * <code>"FRESH"</code> (mentioned inside the lookback), <code>"CARRIED_FORWARD"</code> (last known
     * value standing in), <code>"EXCLUDED"</code> (no usable reading, renormalized out), or
     * <code>"OUT_OF_SEGMENT"</code> (not in the basket on this date, reported only for transparency).
     */
    public String getStaleness() {
        return staleness;
    }

    /**
     * Reserved. The API currently returns <code>null</code> here on every constituent, so do not build
     * on it. To get the same number today, compute <code>weight * value</code> over the sum of
     * <code>weight</code> across constituents whose <code>staleness</code> is not
     * <code>"EXCLUDED"</code>.
     */
    public Double getContribution() {
        return contribution;
    }

    /**
     * Detail page for the entity, or <code>null</code> when there is no resolvable target.
     */
    public String getLink() {
        return link;
    }
}
