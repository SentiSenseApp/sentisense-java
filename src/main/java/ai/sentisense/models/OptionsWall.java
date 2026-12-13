package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One open-interest concentration at a strike.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsWall extends ApiObject {
    @JsonProperty("strike")
    private Double strike;
    @JsonProperty("oi")
    private Double oi;

    /**
     * The <code>strike</code> field.
     */
    public Double getStrike() {
        return strike;
    }

    /**
     * The <code>oi</code> field.
     */
    public Double getOi() {
        return oi;
    }
}
