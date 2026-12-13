package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>SimilarStock</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SimilarStock extends ApiObject {
    @JsonProperty("symbol")
    private String symbol;
    @JsonProperty("name")
    private String name;
    @JsonProperty("price")
    private Double price;
    @JsonProperty("changePercent")
    private Double changePercent;

    /**
     * The <code>symbol</code> field.
     */
    public String getSymbol() {
        return symbol;
    }

    /**
     * The <code>name</code> field.
     */
    public String getName() {
        return name;
    }

    /**
     * The <code>price</code> field.
     */
    public Double getPrice() {
        return price;
    }

    /**
     * The <code>changePercent</code> field.
     */
    public Double getChangePercent() {
        return changePercent;
    }
}
