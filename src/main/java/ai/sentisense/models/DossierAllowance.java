package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A free key's monthly allowance of full options dossiers, as reported on the options summary
 * envelope by <code>stocks().getOptionsSummary()</code>.
 *
 * <p>The allowance belongs to the account, so every key on it draws from one count, and another
 * request can spend it between two of your calls. Branch on <code>isPreview</code> for what a
 * response is; read this for how many full dossiers are left.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class DossierAllowance extends ApiObject {
    @JsonProperty("limit")
    private Integer limit;
    @JsonProperty("remaining")
    private Integer remaining;
    @JsonProperty("resetsAt")
    private Long resetsAt;

    /**
     * Full dossiers the account receives per calendar month.
     */
    public Integer getLimit() {
        return limit;
    }

    /**
     * Full dossiers left after this call, never negative: <code>0</code> on the last full dossier and
     * on every headline preview. A sample company's dossier leaves it unchanged.
     */
    public Integer getRemaining() {
        return remaining;
    }

    /**
     * When the allowance next resets, as Unix epoch seconds: the start of the first day of next month,
     * Eastern time.
     */
    public Long getResetsAt() {
        return resetsAt;
    }
}
