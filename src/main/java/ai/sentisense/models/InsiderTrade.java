package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>InsiderTrade</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InsiderTrade extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("insiderName")
    private String insiderName;
    @JsonProperty("insiderTitle")
    private String insiderTitle;
    @JsonProperty("insiderRelation")
    private String insiderRelation;
    @JsonProperty("officer")
    private Boolean officer;
    @JsonProperty("director")
    private Boolean director;
    @JsonProperty("tenPctOwner")
    private Boolean tenPctOwner;
    @JsonProperty("transactionDate")
    private String transactionDate;
    @JsonProperty("filedDate")
    private String filedDate;
    @JsonProperty("transactionCode")
    private String transactionCode;
    @JsonProperty("transactionType")
    private String transactionType;
    @JsonProperty("securityTitle")
    private String securityTitle;
    @JsonProperty("securityBasis")
    private String securityBasis;
    @JsonProperty("sharesTransacted")
    private Double sharesTransacted;
    @JsonProperty("pricePerShare")
    private Double pricePerShare;
    @JsonProperty("totalValue")
    private Double totalValue;
    @JsonProperty("sharesOwnedAfter")
    private Double sharesOwnedAfter;
    @JsonProperty("directOwnership")
    private Boolean directOwnership;
    @JsonProperty("rule10b51")
    private Boolean rule10b51;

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
     * The <code>insiderName</code> field.
     */
    public String getInsiderName() {
        return insiderName;
    }

    /**
     * The <code>insiderTitle</code> field.
     */
    public String getInsiderTitle() {
        return insiderTitle;
    }

    /**
     * The <code>insiderRelation</code> field.
     */
    public String getInsiderRelation() {
        return insiderRelation;
    }

    /**
     * The <code>officer</code> field.
     */
    public Boolean getOfficer() {
        return officer;
    }

    /**
     * The <code>director</code> field.
     */
    public Boolean getDirector() {
        return director;
    }

    /**
     * The <code>tenPctOwner</code> field.
     */
    public Boolean getTenPctOwner() {
        return tenPctOwner;
    }

    /**
     * The <code>transactionDate</code> field.
     */
    public String getTransactionDate() {
        return transactionDate;
    }

    /**
     * The <code>filedDate</code> field.
     */
    public String getFiledDate() {
        return filedDate;
    }

    /**
     * The <code>transactionCode</code> field.
     */
    public String getTransactionCode() {
        return transactionCode;
    }

    /**
     * The <code>transactionType</code> field.
     */
    public String getTransactionType() {
        return transactionType;
    }

    /**
     * The <code>securityTitle</code> field.
     */
    public String getSecurityTitle() {
        return securityTitle;
    }

    /**
     * The security the row was filed in when it is not the US listing <code>ticker</code> names (e.g.
     * "Common Shares (2330.TW)"); null on the ordinary case, and when set <code>pricePerShare</code>
     * is null because the filed price is per foreign ordinary share.
     */
    public String getSecurityBasis() {
        return securityBasis;
    }

    /**
     * The <code>sharesTransacted</code> field.
     */
    public Double getSharesTransacted() {
        return sharesTransacted;
    }

    /**
     * The <code>pricePerShare</code> field.
     */
    public Double getPricePerShare() {
        return pricePerShare;
    }

    /**
     * The <code>totalValue</code> field.
     */
    public Double getTotalValue() {
        return totalValue;
    }

    /**
     * The <code>sharesOwnedAfter</code> field.
     */
    public Double getSharesOwnedAfter() {
        return sharesOwnedAfter;
    }

    /**
     * The <code>directOwnership</code> field.
     */
    public Boolean getDirectOwnership() {
        return directOwnership;
    }

    /**
     * True only when the trade was under a confirmed Rule 10b5-1 pre-planned trading plan.
     */
    public Boolean getRule10b51() {
        return rule10b51;
    }
}
