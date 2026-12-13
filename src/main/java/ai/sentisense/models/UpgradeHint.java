package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * What lifts the gate on a preview response, in a form you can show a user directly.
 *
 * <p>Present only when <code>isPreview</code> is <code>true</code>. Every field is optional: the copy
 * and the offer are set server-side and can change without an SDK release, so read what is there
 * rather than depending on any one field.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpgradeHint extends ApiObject {
    @JsonProperty("plan")
    private String plan;
    @JsonProperty("message")
    private String message;
    @JsonProperty("price")
    private String price;
    @JsonProperty("url")
    private String url;
    @JsonProperty("relay")
    private String relay;
    @JsonProperty("sampleTickers")
    private List<String> sampleTickers;

    /**
     * Plan that lifts the gate, e.g. <code>"PRO"</code>.
     */
    public String getPlan() {
        return plan;
    }

    /**
     * One sentence naming what was withheld. Safe to show verbatim.
     */
    public String getMessage() {
        return message;
    }

    /**
     * Current price, including any active discount code.
     */
    public String getPrice() {
        return price;
    }

    /**
     * Where to complete the upgrade.
     */
    public String getUrl() {
        return url;
    }

    /**
     * What an automated caller should do with this object.
     */
    public String getRelay() {
        return relay;
    }

    /**
     * Tickers whose full data a FREE key can read (the sample companies). Sent on a
     * <code>PRO_REQUIRED</code> preview only.
     */
    public List<String> getSampleTickers() {
        return sampleTickers;
    }
}
