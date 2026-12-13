package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * The <code>data</code> payload of the institution discovery list.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionList extends ApiObject {
    @JsonProperty("quarter")
    private String quarter;
    @JsonProperty("totalCount")
    private Integer totalCount;
    @JsonProperty("offset")
    private Integer offset;
    @JsonProperty("limit")
    private Integer limit;
    @JsonProperty("institutions")
    private List<InstitutionSummary> institutions;

    /**
     * Quarter of the AUM snapshot, e.g. <code>"2026Q1"</code>.
     */
    public String getQuarter() {
        return quarter;
    }

    /**
     * Total institutions matching the filters, before pagination.
     */
    public Integer getTotalCount() {
        return totalCount;
    }

    /**
     * The <code>offset</code> field.
     */
    public Integer getOffset() {
        return offset;
    }

    /**
     * The <code>limit</code> field.
     */
    public Integer getLimit() {
        return limit;
    }

    /**
     * The <code>institutions</code> field.
     */
    public List<InstitutionSummary> getInstitutions() {
        return institutions;
    }
}
