package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * The flows payload inside the response envelope: <code>institutional().getFlows()</code> returns
 * <code>PreviewResponse&lt;InstitutionalFlows&gt;</code>, so read the flows as
 * <code>result.data.inflows</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionalFlows extends ApiObject {
    @JsonProperty("inflows")
    private List<InstitutionalFlow> inflows;
    @JsonProperty("outflows")
    private List<InstitutionalFlow> outflows;
    @JsonProperty("reportDate")
    private String reportDate;
    @JsonProperty("isPending")
    private Boolean isPending;
    @JsonProperty("filerCount")
    private Integer filerCount;
    @JsonProperty("baselineFilerCount")
    private Integer baselineFilerCount;

    /**
     * The <code>inflows</code> field.
     */
    public List<InstitutionalFlow> getInflows() {
        return inflows;
    }

    /**
     * The <code>outflows</code> field.
     */
    public List<InstitutionalFlow> getOutflows() {
        return outflows;
    }

    /**
     * Quarter these flows are for (ISO date). Populated when <code>reportDate</code> is omitted from
     * the request so the caller knows which quarter the server defaulted to.
     */
    public String getReportDate() {
        return reportDate;
    }

    /**
     * True when <code>reportDate</code> is a still-open 13F filing window (within 45 days of quarter
     * end), so only early filers are represented and the flows are partial.
     */
    public Boolean getIsPending() {
        return isPending;
    }

    /**
     * Distinct 13F filers represented in this quarter. Present only when <code>isPending</code>.
     */
    public Integer getFilerCount() {
        return filerCount;
    }

    /**
     * Distinct filers in the latest fully-filed quarter, as a coverage baseline for a pending quarter
     * (e.g. <code>filerCount</code> 578 of <code>baselineFilerCount</code> 8789). Present only when
     * <code>isPending</code>.
     */
    public Integer getBaselineFilerCount() {
        return baselineFilerCount;
    }
}
