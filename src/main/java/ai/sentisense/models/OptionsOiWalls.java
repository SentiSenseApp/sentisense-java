package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Open-interest wall structure for the dossier's expiry, up to three walls a side.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsOiWalls extends ApiObject {
    @JsonProperty("expiry")
    private String expiry;
    @JsonProperty("maxPain")
    private Double maxPain;
    @JsonProperty("callWalls")
    private List<OptionsWall> callWalls;
    @JsonProperty("putWalls")
    private List<OptionsWall> putWalls;
    @JsonProperty("totalCallOi")
    private Double totalCallOi;
    @JsonProperty("totalPutOi")
    private Double totalPutOi;
    @JsonProperty("maxPainCallOi")
    private Double maxPainCallOi;
    @JsonProperty("maxPainPutOi")
    private Double maxPainPutOi;

    /**
     * The <code>expiry</code> field.
     */
    public String getExpiry() {
        return expiry;
    }

    /**
     * The <code>maxPain</code> field.
     */
    public Double getMaxPain() {
        return maxPain;
    }

    /**
     * The <code>callWalls</code> field.
     */
    public List<OptionsWall> getCallWalls() {
        return callWalls;
    }

    /**
     * The <code>putWalls</code> field.
     */
    public List<OptionsWall> getPutWalls() {
        return putWalls;
    }

    /**
     * Call open interest summed across every strike of the expiry, when present. Omitted on snapshots
     * built before the field existed.
     */
    public Double getTotalCallOi() {
        return totalCallOi;
    }

    /**
     * Put open interest summed across every strike of the expiry, when present. Omitted on snapshots
     * built before the field existed.
     */
    public Double getTotalPutOi() {
        return totalPutOi;
    }

    /**
     * Call open interest at the <code>maxPain</code> strike, when present, even when that strike is
     * not one of the walls. <code>0</code> when no calls are open there; omitted on snapshots built
     * before the field existed.
     */
    public Double getMaxPainCallOi() {
        return maxPainCallOi;
    }

    /**
     * Put open interest at the <code>maxPain</code> strike, when present, even when that strike is not
     * one of the walls. <code>0</code> when no puts are open there; omitted on snapshots built before
     * the field existed.
     */
    public Double getMaxPainPutOi() {
        return maxPainPutOi;
    }
}
