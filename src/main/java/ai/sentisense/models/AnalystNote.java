package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One price target note.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystNote extends ApiObject {
    @JsonProperty("publishedDate")
    private String publishedDate;
    @JsonProperty("analyst")
    private AnalystRef analyst;
    @JsonProperty("priceTarget")
    private Double priceTarget;
    @JsonProperty("adjPriceTarget")
    private Double adjPriceTarget;
    @JsonProperty("priceWhenPosted")
    private Double priceWhenPosted;
    @JsonProperty("newsTitle")
    private String newsTitle;
    @JsonProperty("newsUrl")
    private String newsUrl;
    @JsonProperty("newsPublisher")
    private String newsPublisher;

    /**
     * ISO date the note was published, <code>"YYYY-MM-DD"</code>.
     */
    public String getPublishedDate() {
        return publishedDate;
    }

    /**
     * The individual named on the note, or <code>null</code> when the report named nobody. Absent
     * means the report did not identify one, never that the note did not happen.
     */
    public AnalystRef getAnalyst() {
        return analyst;
    }

    /**
     * The <code>priceTarget</code> field.
     */
    public Double getPriceTarget() {
        return priceTarget;
    }

    /**
     * The <code>adjPriceTarget</code> field.
     */
    public Double getAdjPriceTarget() {
        return adjPriceTarget;
    }

    /**
     * The <code>priceWhenPosted</code> field.
     */
    public Double getPriceWhenPosted() {
        return priceWhenPosted;
    }

    /**
     * The <code>newsTitle</code> field.
     */
    public String getNewsTitle() {
        return newsTitle;
    }

    /**
     * The <code>newsUrl</code> field.
     */
    public String getNewsUrl() {
        return newsUrl;
    }

    /**
     * The <code>newsPublisher</code> field.
     */
    public String getNewsPublisher() {
        return newsPublisher;
    }
}
