package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model <code>AnalystAction</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystAction extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("actionDate")
    private String actionDate;
    @JsonProperty("firm")
    private String firm;
    @JsonProperty("actionType")
    private String actionType;
    @JsonProperty("fromGrade")
    private String fromGrade;
    @JsonProperty("toGrade")
    private String toGrade;
    @JsonProperty("priceTarget")
    private Double priceTarget;
    @JsonProperty("priorPriceTarget")
    private Double priorPriceTarget;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>actionDate</code> field.
     */
    public String getActionDate() {
        return actionDate;
    }

    /**
     * The <code>firm</code> field.
     */
    public String getFirm() {
        return firm;
    }

    /**
     * UPGRADE, DOWNGRADE, INITIATE, REITERATE, OTHER
     */
    public String getActionType() {
        return actionType;
    }

    /**
     * The <code>fromGrade</code> field.
     */
    public String getFromGrade() {
        return fromGrade;
    }

    /**
     * The <code>toGrade</code> field.
     */
    public String getToGrade() {
        return toGrade;
    }

    /**
     * The price target the firm stated with this action, raw as stated on the day. <code>null</code>
     * when the firm stated none or the row is not covered, never zero. PRO (and sample companies):
     * every free preview row carries <code>null</code>. On <code>Analyst.actions</code>, rows dated
     * before a split of the ticker carry <code>null</code>, because firms do not restate old targets.
     * Absent on older responses.
     */
    public Double getPriceTarget() {
        return priceTarget;
    }

    /**
     * The target the firm moved from, as stated with this action; read the pair as "400 to 200".
     * <code>null</code> when we hold none, when the firm kept its target unchanged, and always when
     * <code>priceTarget</code> is <code>null</code>. Same PRO and split rules as
     * <code>priceTarget</code>. Absent on older responses.
     */
    public Double getPriorPriceTarget() {
        return priorPriceTarget;
    }
}
