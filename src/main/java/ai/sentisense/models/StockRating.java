package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;

/**
 * A stock that has a grade for <code>asOf</code>.
 *
 * <p><code>score</code>, <code>bucketLetter</code>, <code>riskConditions</code>,
 * <code>riskAdjustments</code> and <code>penaltyPoints</code> arrive from the next API deploy
 * onward and are optional here because a response served before then omits them.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonDeserialize(using = JsonDeserializer.None.class)
public class StockRating extends StockRatingResponse {
    @JsonProperty("score")
    private Double score;
    @JsonProperty("letter")
    private String letter;
    @JsonProperty("bucketLetter")
    private String bucketLetter;
    @JsonProperty("percentile")
    private Double percentile;
    @JsonProperty("composite")
    private Double composite;
    @JsonProperty("riskConditions")
    private List<String> riskConditions;
    @JsonProperty("riskAdjustments")
    private List<RiskAdjustment> riskAdjustments;
    @JsonProperty("penaltyPoints")
    private Double penaltyPoints;
    @JsonProperty("ratedCount")
    private Integer ratedCount;
    @JsonProperty("methodologyVersion")
    private String methodologyVersion;

    /**
     * The headline number, 0 to 100 with one decimal, and the number <code>letter</code> is the band
     * of: <code>score = percentile - (the sum of riskAdjustments[].points)</code>, floored at 10 when
     * fewer than five dimensions are available and at 0 otherwise. Absent on a response served before
     * this field shipped.
     */
    public Double getScore() {
        return score;
    }

    /**
     * <code>"A"</code>, <code>"B"</code>, <code>"C"</code>, <code>"D"</code> or <code>"F"</code>: the
     * band <code>score</code> falls in, at edges 90, 70, 30 and 10. Served as stored, so read it
     * rather than deriving your own edges. Deriving it from <code>percentile</code> disagrees with the
     * API for every stock carrying a risk condition.
     */
    public String getLetter() {
        return letter;
    }

    /**
     * The band <code>percentile</code> alone would fall in, so a difference from <code>letter</code>
     * is exactly what the risk conditions cost. Absent on a response served before this field shipped.
     */
    public String getBucketLetter() {
        return bucketLetter;
    }

    /**
     * Rank of <code>composite</code> among the day's rated stocks, 0 to 100. This stays the true rank
     * of the blended signals: the risk conditions are subtracted from <code>score</code>, never here.
     */
    public Double getPercentile() {
        return percentile;
    }

    /**
     * The weighted blend before ranking, in [-1, +1].
     */
    public Double getComposite() {
        return composite;
    }

    /**
     * Which risk conditions were active. An empty array means none were, and the field is absent on a
     * response served before it shipped.
     */
    public List<String> getRiskConditions() {
        return riskConditions;
    }

    /**
     * The same conditions with the points each one actually cost, since a condition is graded rather
     * than binary and can cost anything up to 12. Absent on a response served before this field
     * shipped.
     */
    public List<RiskAdjustment> getRiskAdjustments() {
        return riskAdjustments;
    }

    /**
     * The sum of <code>riskAdjustments</code> points, to one decimal: how far <code>score</code> sits
     * below <code>percentile</code> before the floor applies. Absent on a response served before this
     * field shipped.
     */
    public Double getPenaltyPoints() {
        return penaltyPoints;
    }

    /**
     * How many stocks were rated that day: the rank's denominator.
     */
    public Integer getRatedCount() {
        return ratedCount;
    }

    /**
     * The weights and floors in force when the row was written, e.g. <code>"2026.09-v1"</code>.
     */
    public String getMethodologyVersion() {
        return methodologyVersion;
    }
}
