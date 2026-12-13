package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One of the seven dimensions the composite is blended from.
 *
 * <p><b>All seven always arrive, in a fixed order, whether or not they had data.</b> An absent
 * dimension is a full row with <code>present</code> false and a <code>null</code> percentile; the
 * server never drops it, precisely so a client cannot mistake a gap for a five-dimension rating.
 * Read <code>present</code> before reading <code>percentile</code>, and never substitute zero for
 * a <code>null</code>: zero is the bottom of the cross-section, absence is not a position on it.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class RatingDimension extends ApiObject {
    @JsonProperty("key")
    private String key;
    @JsonProperty("label")
    private String label;
    @JsonProperty("percentile")
    private Double percentile;
    @JsonProperty("raw")
    private Double raw;
    @JsonProperty("rawLabel")
    private String rawLabel;
    @JsonProperty("present")
    private Boolean present;
    @JsonProperty("subLegs")
    private List<RatingSubLeg> subLegs;

    /**
     * The <code>key</code> field.
     */
    public String getKey() {
        return key;
    }

    /**
     * Display label, owned by the API so every surface agrees on the wording.
     */
    public String getLabel() {
        return label;
    }

    /**
     * The dimension's cross-sectional rank, 0 to 100. <code>null</code> when absent.
     */
    public Double getPercentile() {
        return percentile;
    }

    /**
     * The natural-scale reading behind the percentile, when the dimension has one.
     */
    public Double getRaw() {
        return raw;
    }

    /**
     * What <code>raw</code> means and in what unit, e.g. <code>"Operating margin, percent"</code>.
     */
    public String getRawLabel() {
        return rawLabel;
    }

    /**
     * Whether this dimension had data for this stock.
     */
    public Boolean getPresent() {
        return present;
    }

    /**
     * Constituent legs, currently smart-money only. Absent on every other dimension.
     */
    public List<RatingSubLeg> getSubLegs() {
        return subLegs;
    }
}
