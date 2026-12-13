package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * A filter and sort plan. The same shape works for both universes; the endpoint you call decides
 * which one runs, so <code>universe</code> on a plan you pass in is a no-op.
 *
 * <p><code>limit</code> is deliberately not on this object: it rides next to the plan on the request,
 * because a plan is a stored object and paging is a transport concern.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ScreenerPlan extends ApiObject {
    @JsonProperty("universe")
    private String universe;
    @JsonProperty("filters")
    private List<ScreenerFilter> filters;
    @JsonProperty("sort")
    private ScreenerSort sort;
    @JsonProperty("intent")
    private String intent;
    @JsonProperty("summary")
    private String summary;

    /** Creates an empty ScreenerPlan to fill with the setters below. */
    public ScreenerPlan() {
    }

    /**
     * The <code>universe</code> field.
     */
    public String getUniverse() {
        return universe;
    }

    /**
     * Sets <code>universe</code>.
     *
     * @param universe the new value
     * @return this object, for chaining
     */
    public ScreenerPlan universe(String universe) {
        this.universe = universe;
        return this;
    }

    /**
     * The <code>filters</code> field.
     */
    public List<ScreenerFilter> getFilters() {
        return filters;
    }

    /**
     * Sets <code>filters</code>.
     *
     * @param filters the new value
     * @return this object, for chaining
     */
    public ScreenerPlan filters(List<ScreenerFilter> filters) {
        this.filters = filters;
        return this;
    }

    /**
     * The <code>sort</code> field.
     */
    public ScreenerSort getSort() {
        return sort;
    }

    /**
     * Sets <code>sort</code>.
     *
     * @param sort the new value
     * @return this object, for chaining
     */
    public ScreenerPlan sort(ScreenerSort sort) {
        this.sort = sort;
        return this;
    }

    /**
     * Present on curated plans; ignored on execution.
     */
    public String getIntent() {
        return intent;
    }

    /**
     * Sets <code>intent</code>.
     *
     * @param intent the new value
     * @return this object, for chaining
     */
    public ScreenerPlan intent(String intent) {
        this.intent = intent;
        return this;
    }

    /**
     * Present on curated plans; ignored on execution.
     */
    public String getSummary() {
        return summary;
    }

    /**
     * Sets <code>summary</code>.
     *
     * @param summary the new value
     * @return this object, for chaining
     */
    public ScreenerPlan summary(String summary) {
        this.summary = summary;
        return this;
    }
}
