package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A single institution summary from the discovery list.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionSummary extends ApiObject {
    @JsonProperty("cik")
    private String cik;
    @JsonProperty("urlSlug")
    private String urlSlug;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("filerCategory")
    private String filerCategory;
    @JsonProperty("totalValueUsd")
    private Double totalValueUsd;
    @JsonProperty("holdingsCount")
    private Integer holdingsCount;
    @JsonProperty("multiCikRollup")
    private Boolean multiCikRollup;
    @JsonProperty("childCikCount")
    private Integer childCikCount;

    /**
     * SEC Central Index Key of the (rolled-up) institution.
     */
    public String getCik() {
        return cik;
    }

    /**
     * URL slug for routing to <code>getInstitutionDetail</code>.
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
     * Filer category, or null if unclassified.
     */
    public String getFilerCategory() {
        return filerCategory;
    }

    /**
     * Total AUM in USD for the quarter (rolled-up across the filer group).
     */
    public Double getTotalValueUsd() {
        return totalValueUsd;
    }

    /**
     * Distinct equity tickers held this quarter (rolled-up, de-duped).
     */
    public Integer getHoldingsCount() {
        return holdingsCount;
    }

    /**
     * True when this institution aggregates multiple related filer CIKs.
     */
    public Boolean getMultiCikRollup() {
        return multiCikRollup;
    }

    /**
     * Number of subsidiary filers rolled up under this institution (0 when not a rollup).
     */
    public Integer getChildCikCount() {
        return childCikCount;
    }
}
