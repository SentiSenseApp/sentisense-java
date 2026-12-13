package ai.sentisense.params;

import ai.sentisense.models.ScreenerPlan;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Objects;

/**
 * The request body of a screen run: a plan, plus an optional ticker subset and row limit.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonAutoDetect(
        fieldVisibility = JsonAutoDetect.Visibility.NONE,
        getterVisibility = JsonAutoDetect.Visibility.NONE,
        isGetterVisibility = JsonAutoDetect.Visibility.NONE,
        setterVisibility = JsonAutoDetect.Visibility.NONE)
public final class ScreenerExecuteOptions {
    @JsonProperty("plan")
    private ScreenerPlan plan;
    @JsonProperty("tickers")
    private List<String> tickers;
    @JsonProperty("limit")
    private Integer limit;

    /**
     * Creates the request around a plan.
     *
     * @param plan the filter and sort plan to run
     */
    public ScreenerExecuteOptions(ScreenerPlan plan) {
        this.plan = Objects.requireNonNull(plan, "plan");
    }

    /**
     * Replaces the plan.
     *
     * @param plan the filter and sort plan to run
     * @return this request, for chaining
     */
    public ScreenerExecuteOptions plan(ScreenerPlan plan) {
        this.plan = Objects.requireNonNull(plan, "plan");
        return this;
    }

    /**
     * Optional ticker subset. Omit to screen the whole tracked universe.
     *
     * @param tickers the subset, or {@code null} to leave it out
     * @return this request, for chaining
     */
    public ScreenerExecuteOptions tickers(List<String> tickers) {
        this.tickers = tickers;
        return this;
    }

    /**
     * Rows to return. Defaults to 100 server-side, caps at 500.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return this request, for chaining
     */
    public ScreenerExecuteOptions limit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * The plan this request runs.
     *
     * @return the plan
     */
    public ScreenerPlan getPlan() {
        return plan;
    }

    /**
     * The ticker subset, or {@code null} for the whole universe.
     *
     * @return the tickers
     */
    public List<String> getTickers() {
        return tickers;
    }

    /**
     * The row limit, or {@code null} for the server default.
     *
     * @return the limit
     */
    public Integer getLimit() {
        return limit;
    }
}
