package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Lightweight coverage entry. Returned by <code>client.stocks.listKpiCoverage</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KpiCoverageEntry extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("lastUpdated")
    private String lastUpdated;
    @JsonProperty("kpiCount")
    private Integer kpiCount;
    @JsonProperty("sampleCompany")
    private Boolean sampleCompany;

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
     * The <code>lastUpdated</code> field.
     */
    public String getLastUpdated() {
        return lastUpdated;
    }

    /**
     * The <code>kpiCount</code> field.
     */
    public Integer getKpiCount() {
        return kpiCount;
    }

    /**
     * <code>true</code> for the sample companies, whose full data a FREE key can read. Absent
     * otherwise.
     */
    public Boolean getSampleCompany() {
        return sampleCompany;
    }
}
