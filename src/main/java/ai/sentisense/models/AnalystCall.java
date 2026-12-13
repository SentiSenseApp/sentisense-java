package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One row of an analyst's call history.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystCall extends ApiObject {
    @JsonProperty("publishedDate")
    private String publishedDate;
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("firm")
    private String firm;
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
     * ISO date the note was published, <code>"YYYY-MM-DD"</code>. Day granularity on purpose.
     */
    public String getPublishedDate() {
        return publishedDate;
    }

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The firm this analyst published under at the time.
     */
    public String getFirm() {
        return firm;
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
