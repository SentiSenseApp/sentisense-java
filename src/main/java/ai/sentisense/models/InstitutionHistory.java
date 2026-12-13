package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * An institution's 13F book filing by filing, newest first: the <code>data</code> payload of
 * <code>institutional().getInstitutionHistory()</code>, which returns
 * <code>PreviewResponse&lt;InstitutionHistory&gt;</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionHistory extends ApiObject {
    @JsonProperty("filerCik")
    private String filerCik;
    @JsonProperty("urlSlug")
    private String urlSlug;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("quarters")
    private List<InstitutionHistoryQuarter> quarters;
    @JsonProperty("positions")
    private Map<String, List<InstitutionPositionPoint>> positions;

    /**
     * The <code>filerCik</code> field.
     */
    public String getFilerCik() {
        return filerCik;
    }

    /**
     * The <code>urlSlug</code> field.
     */
    public String getUrlSlug() {
        return urlSlug;
    }

    /**
     * The <code>displayName</code> field.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * The <code>quarters</code> field.
     */
    public List<InstitutionHistoryQuarter> getQuarters() {
        return quarters;
    }

    /**
     * Present only when <code>tickers</code> was requested: each ticker maps to its filings, newest
     * first. A filing in which the institution did not hold the ticker is absent from its list.
     */
    public Map<String, List<InstitutionPositionPoint>> getPositions() {
        return positions;
    }
}
