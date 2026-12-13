package ai.sentisense.params;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Optional query parameters for {@code institutional().getInstitutionHistory(...)}.
 */
public final class GetInstitutionHistoryOptions {
    private Integer quarters;
    private List<String> tickers;

    /** Creates empty options: every parameter is optional. */
    public GetInstitutionHistoryOptions() {
    }

    /**
     * How many of the newest filings to return. Server default is 12; values above 40 are capped
     * server-side, and values below 1 are rejected with a 400.
     *
     * @param quarters the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetInstitutionHistoryOptions quarters(Integer quarters) {
        this.quarters = quarters;
        return this;
    }

    /**
     * Up to 100 tickers; adds {@code positions} to the response. Sent comma-joined. A bad symbol
     * or more than 100 is rejected with a 400. Free keys receive positions only for the
     * institution's ten largest holdings; other tickers are left out.
     *
     * @param tickers the tickers, or {@code null} to leave the parameter out
     * @return these options, for chaining
     */
    public GetInstitutionHistoryOptions tickers(List<String> tickers) {
        this.tickers = tickers;
        return this;
    }

    /**
     * Same as {@link #tickers(List)}, for tickers given inline.
     *
     * @param tickers the tickers
     * @return these options, for chaining
     */
    public GetInstitutionHistoryOptions tickers(String... tickers) {
        this.tickers = tickers == null ? null : Arrays.asList(tickers);
        return this;
    }

    /**
     * The query parameters these options send. An empty ticker list is left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> query = new LinkedHashMap<>();
        QueryMaps.put(query, "quarters", quarters);
        QueryMaps.put(query, "tickers", QueryMaps.join(tickers));
        return query;
    }
}
