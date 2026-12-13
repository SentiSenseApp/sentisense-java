package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetFundamentalsOptions {
    private String timeframe;
    private String fiscalPeriod;
    private Integer fiscalYear;

    /** Creates empty options: every parameter is optional. */
    public GetFundamentalsOptions() {
    }

    /**
     * Sets the <code>timeframe</code> query parameter.
     *
     * @param timeframe the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetFundamentalsOptions timeframe(String timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    /**
     * Sets the <code>fiscalPeriod</code> query parameter.
     *
     * @param fiscalPeriod the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetFundamentalsOptions fiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
        return this;
    }

    /**
     * Sets the <code>fiscalYear</code> query parameter.
     *
     * @param fiscalYear the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetFundamentalsOptions fiscalYear(Integer fiscalYear) {
        this.fiscalYear = fiscalYear;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "timeframe", this.timeframe);
        QueryMaps.put(result, "fiscalPeriod", this.fiscalPeriod);
        QueryMaps.put(result, "fiscalYear", this.fiscalYear);
        return result;
    }
}
