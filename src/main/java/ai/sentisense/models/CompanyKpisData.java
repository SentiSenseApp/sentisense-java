package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Full KPI payload for a company. Returned by <code>client.stocks.getKpis</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CompanyKpisData extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("cik")
    private String cik;
    @JsonProperty("lastUpdated")
    private String lastUpdated;
    @JsonProperty("kpis")
    private List<KpiSeries> kpis;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>companyName</code> field.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * The <code>cik</code> field.
     */
    public String getCik() {
        return cik;
    }

    /**
     * The <code>lastUpdated</code> field.
     */
    public String getLastUpdated() {
        return lastUpdated;
    }

    /**
     * The <code>kpis</code> field.
     */
    public List<KpiSeries> getKpis() {
        return kpis;
    }
}
