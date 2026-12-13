package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A curated screen from <code>client.screener().screens()</code>.
 *
 * <p><code>plan</code> round-trips straight back into <code>Screener.run</code> (or
 * <code>Screener.runEtfs</code> when <code>plan.universe === "ETF"</code>), so a curated screen is
 * both a ready-made query and a worked example of the plan shape.
 *
 * <p><code>id</code> is stable and safe to persist. <code>name</code> and <code>summary</code> are
 * display copy and may be revised. Two conventions in the names are load-bearing: <code>+</code>
 * means both conditions hold, <code>vs</code> means the two sides disagree.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class FeaturedScreen extends ApiObject {
    @JsonProperty("id")
    private String id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("summary")
    private String summary;
    @JsonProperty("plan")
    private ScreenerPlan plan;

    /**
     * The <code>id</code> field.
     */
    public String getId() {
        return id;
    }

    /**
     * The <code>name</code> field.
     */
    public String getName() {
        return name;
    }

    /**
     * The <code>summary</code> field.
     */
    public String getSummary() {
        return summary;
    }

    /**
     * The <code>plan</code> field.
     */
    public ScreenerPlan getPlan() {
        return plan;
    }
}
