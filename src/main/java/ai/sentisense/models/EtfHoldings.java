package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response model <code>EtfHoldings</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EtfHoldings extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("issuer")
    private String issuer;
    @JsonProperty("issuerEndpoint")
    private String issuerEndpoint;
    @JsonProperty("asOfDate")
    private String asOfDate;
    @JsonProperty("fetchedAt")
    private Long fetchedAt;
    @JsonProperty("nextRefreshDue")
    private String nextRefreshDue;
    @JsonProperty("totalHoldings")
    private Integer totalHoldings;
    @JsonProperty("holdings")
    private List<EtfHolding> holdings;
    @JsonProperty("partial")
    private Boolean partial;
    @JsonProperty("totalKnownHoldings")
    private Integer totalKnownHoldings;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>issuer</code> field.
     */
    public String getIssuer() {
        return issuer;
    }

    /**
     * The <code>issuerEndpoint</code> field.
     */
    public String getIssuerEndpoint() {
        return issuerEndpoint;
    }

    /**
     * ISO date "YYYY-MM-DD". Composition snapshot date from the issuer.
     */
    public String getAsOfDate() {
        return asOfDate;
    }

    /**
     * Epoch seconds when SentiSense refreshed the composition.
     */
    public Long getFetchedAt() {
        return fetchedAt;
    }

    /**
     * ISO date "YYYY-MM-DD". When the composition is scheduled to be refreshed next.
     */
    public String getNextRefreshDue() {
        return nextRefreshDue;
    }

    /**
     * The <code>totalHoldings</code> field.
     */
    public Integer getTotalHoldings() {
        return totalHoldings;
    }

    /**
     * The <code>holdings</code> field.
     */
    public List<EtfHolding> getHoldings() {
        return holdings;
    }

    /**
     * True when this is a top-N view rather than the full fund.
     */
    public Boolean getPartial() {
        return partial;
    }

    /**
     * Issuer's reported total holdings when <code>partial=true</code>.
     */
    public Integer getTotalKnownHoldings() {
        return totalKnownHoldings;
    }
}
