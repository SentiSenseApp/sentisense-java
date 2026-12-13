package ai.sentisense.params;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Paging, sort and filter options for {@code institutional().getInstitutionDetail(...)}.
 *
 * <p>Every option here only takes effect together with {@code limit}; send one without it and
 * the server ignores it and returns the full holdings list. A free key ignores them all and gets
 * the top 10 holdings.
 */
public final class GetInstitutionDetailOptions {
    private Integer limit;
    private Integer offset;
    private String sortBy;
    private String sortDir;
    private List<String> changeType;
    private String q;
    private Double minWeight;

    /** Creates empty options: every parameter is optional. */
    public GetInstitutionDetailOptions() {
    }

    /**
     * Page size, 1 to 1000. Omit for the full holdings list.
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetInstitutionDetailOptions limit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * Start position within the sorted holdings. Server default is 0.
     *
     * @param offset the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetInstitutionDetailOptions offset(Integer offset) {
        this.offset = offset;
        return this;
    }

    /**
     * Sort field: {@code "valueUsd"} (the server default), {@code "shares"},
     * {@code "portfolioWeight"}, {@code "sharesChangePct"}, {@code "valueChangeUsd"},
     * {@code "sharesChange"}, {@code "estimatedFlowUsd"} or {@code "priorValueUsd"}.
     * {@code valueChangeUsd} is {@code valueUsd - priorValueUsd}; for {@code sharesChange},
     * {@code estimatedFlowUsd} and {@code priorValueUsd}, holdings without the field are placed
     * last in either direction.
     *
     * @param sortBy the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetInstitutionDetailOptions sortBy(String sortBy) {
        this.sortBy = sortBy;
        return this;
    }

    /**
     * Sort direction: {@code "asc"} or {@code "desc"}. Server default is {@code "desc"}.
     *
     * @param sortDir the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetInstitutionDetailOptions sortDir(String sortDir) {
        this.sortDir = sortDir;
        return this;
    }

    /**
     * Keep only holdings matching these filters ({@code "NEW"}, {@code "INCREASED"},
     * {@code "DECREASED"}, {@code "SOLD_OUT"}, {@code "UNCHANGED"}, {@code "HELD"}); values
     * combine as a union. {@code "HELD"} keeps every position still held, whatever its change,
     * including holdings without a {@code changeType}. Sent comma-joined.
     *
     * @param changeType the filters, or {@code null} to leave the parameter out
     * @return these options, for chaining
     */
    public GetInstitutionDetailOptions changeType(List<String> changeType) {
        this.changeType = changeType;
        return this;
    }

    /**
     * Same as {@link #changeType(List)}, for filters given inline.
     *
     * @param changeType the filters
     * @return these options, for chaining
     */
    public GetInstitutionDetailOptions changeType(String... changeType) {
        this.changeType = changeType == null ? null : Arrays.asList(changeType);
        return this;
    }

    /**
     * Case-insensitive match on ticker or company name, up to 100 characters.
     *
     * @param q the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetInstitutionDetailOptions q(String q) {
        this.q = q;
        return this;
    }

    /**
     * Keep holdings whose {@code portfolioWeight} or {@code priorPortfolioWeight} is at least
     * this percent.
     *
     * @param minWeight the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetInstitutionDetailOptions minWeight(Double minWeight) {
        this.minWeight = minWeight;
        return this;
    }

    /**
     * The query parameters these options send. An empty filter list is left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> query = new LinkedHashMap<>();
        QueryMaps.put(query, "limit", limit);
        QueryMaps.put(query, "offset", offset);
        QueryMaps.put(query, "sortBy", sortBy);
        QueryMaps.put(query, "sortDir", sortDir);
        QueryMaps.put(query, "q", q);
        QueryMaps.put(query, "minWeight", minWeight);
        QueryMaps.put(query, "changeType", QueryMaps.join(changeType));
        return query;
    }
}
