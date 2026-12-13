package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One ticker in an analyst's coverage book.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystCoverageBookEntry extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("noteCount")
    private Integer noteCount;
    @JsonProperty("firstNote")
    private String firstNote;
    @JsonProperty("lastNote")
    private String lastNote;
    @JsonProperty("latestPriceTarget")
    private Double latestPriceTarget;
    @JsonProperty("latestFirm")
    private String latestFirm;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>noteCount</code> field.
     */
    public Integer getNoteCount() {
        return noteCount;
    }

    /**
     * The <code>firstNote</code> field.
     */
    public String getFirstNote() {
        return firstNote;
    }

    /**
     * The <code>lastNote</code> field.
     */
    public String getLastNote() {
        return lastNote;
    }

    /**
     * The <code>latestPriceTarget</code> field.
     */
    public Double getLatestPriceTarget() {
        return latestPriceTarget;
    }

    /**
     * The <code>latestFirm</code> field.
     */
    public String getLatestFirm() {
        return latestFirm;
    }
}
