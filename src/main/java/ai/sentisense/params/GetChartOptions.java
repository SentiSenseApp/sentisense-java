package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetChartOptions {
    private String timeframe;

    /** Creates empty options: every parameter is optional. */
    public GetChartOptions() {
    }

    /**
     * Chart range. "MAX" returns the full available history (up to ~26 years) as monthly bars; "10Y"
     * and "5Y" return weekly bars.
     *
     * <p>Price basis differs by range, so do not compare closes across two ranges without checking this:
     * "10Y" and "MAX" are split- and dividend-adjusted, while "5Y" and every shorter range are
     * split-adjusted only. A "5Y" weekly close equals the "1Y" daily close of that week's last trading
     * day; the "10Y" bar for the same week is lower by the dividends paid since, and the gap widens
     * the further back you read.
     *
     * <p>"ALL" is a legacy alias of "5Y" that the API still accepts.
     *
     * @param timeframe the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetChartOptions timeframe(String timeframe) {
        this.timeframe = timeframe;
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
        return result;
    }
}
