package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One statement line read from the company's SEC filing, as listed in
 * <code>Fundamentals.lineSources</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FundamentalsLineSource extends ApiObject {
    @JsonProperty("source")
    private String source;
    @JsonProperty("accession")
    private String accession;
    @JsonProperty("filed")
    private String filed;

    /**
     * Always <code>"SEC"</code>: only SEC-sourced lines are listed.
     */
    public String getSource() {
        return source;
    }

    /**
     * SEC accession number of the filing, <code>0000000000-00-000000</code>.
     */
    public String getAccession() {
        return accession;
    }

    /**
     * ISO date <code>"YYYY-MM-DD"</code> the filing was filed.
     */
    public String getFiled() {
        return filed;
    }
}
