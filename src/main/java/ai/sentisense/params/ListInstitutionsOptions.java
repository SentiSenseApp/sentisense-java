package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class ListInstitutionsOptions {
    private String category;
    private Double minAumUsd;
    private String q;
    private Integer limit;
    private Integer offset;
    private String sort;
    private String quarter;

    /** Creates empty options: every parameter is optional. */
    public ListInstitutionsOptions() {
    }

    /**
     * Filer category filter (e.g. <code>"HEDGE_FUND"</code>).
     *
     * @param category the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public ListInstitutionsOptions category(String category) {
        this.category = category;
        return this;
    }

    /**
     * Minimum total AUM in USD (e.g. <code>10_000_000_000</code>).
     *
     * @param minAumUsd the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public ListInstitutionsOptions minAumUsd(Double minAumUsd) {
        this.minAumUsd = minAumUsd;
        return this;
    }

    /**
     * Name search: a case-insensitive match on the institution's display name or URL slug (up to
     * 100 characters), such as <code>"berkshire"</code>. Combines with the other filters.
     *
     * @param q the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public ListInstitutionsOptions q(String q) {
        this.q = q;
        return this;
    }

    /**
     * Page size (default 50, max 200).
     *
     * @param limit the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public ListInstitutionsOptions limit(Integer limit) {
        this.limit = limit;
        return this;
    }

    /**
     * Pagination offset (default 0).
     *
     * @param offset the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public ListInstitutionsOptions offset(Integer offset) {
        this.offset = offset;
        return this;
    }

    /**
     * <code>"aumDesc"</code> (default), <code>"aumAsc"</code>, or <code>"nameAsc"</code>.
     *
     * @param sort the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public ListInstitutionsOptions sort(String sort) {
        this.sort = sort;
        return this;
    }

    /**
     * AUM snapshot quarter as <code>YYYYQN</code> (e.g. <code>"2026Q1"</code>); defaults to latest.
     *
     * @param quarter the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public ListInstitutionsOptions quarter(String quarter) {
        this.quarter = quarter;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "category", this.category);
        QueryMaps.put(result, "minAumUsd", this.minAumUsd);
        QueryMaps.put(result, "q", this.q);
        QueryMaps.put(result, "limit", this.limit);
        QueryMaps.put(result, "offset", this.offset);
        QueryMaps.put(result, "sort", this.sort);
        QueryMaps.put(result, "quarter", this.quarter);
        return result;
    }
}
