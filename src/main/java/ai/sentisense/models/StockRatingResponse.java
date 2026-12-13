package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;

/**
 * The fields both rating shapes carry, graded or not.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonDeserialize(using = RatingDeserializer.class)
public abstract class StockRatingResponse extends ApiObject {
    @JsonProperty("rated")
    private Boolean rated;
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("kbEntityId")
    private String kbEntityId;
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("dimensions")
    private List<RatingDimension> dimensions;
    @JsonProperty("flags")
    private List<RatingFlag> flags;
    @JsonProperty("disclaimer")
    private String disclaimer;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("betaNotice")
    private String betaNotice;

    /**
     * <code>true</code> when the stock has a grade (<code>StockRating</code>), <code>false</code> when
     * it has none (<code>StockNotRated</code>). Branch on this, or on the subclass, rather than
     * testing other fields.
     */
    public Boolean getRated() {
        return rated;
    }

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The stock's ontology id, e.g. <code>"kb/company/1"</code>. Addresses the metrics time
     * series without a second lookup.
     */
    public String getKbEntityId() {
        return kbEntityId;
    }

    /**
     * The New York calendar day this answer describes, <code>"YYYY-MM-DD"</code>.
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * Always all seven, in a fixed order, absent ones with <code>present</code> false.
     */
    public List<RatingDimension> getDimensions() {
        return dimensions;
    }

    /**
     * The <code>flags</code> field.
     */
    public List<RatingFlag> getFlags() {
        return flags;
    }

    /**
     * The standard financial disclaimer. Display it alongside the grade.
     */
    public String getDisclaimer() {
        return disclaimer;
    }

    /**
     * The company the ticker resolved to. Absent when the ontology holds no name for it.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Present while the Rating is in Beta: the response shape is stable, but a stock's score can shift
     * between <code>methodologyVersion</code> values. The field disappears when the Beta ends, so
     * treat it as optional.
     */
    public String getBetaNotice() {
        return betaNotice;
    }
}
