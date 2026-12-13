package ai.sentisense;

import static ai.sentisense.Query.seg;

import ai.sentisense.models.MetricDistribution;
import ai.sentisense.models.MetricSlice;
import ai.sentisense.models.ServingMetric;
import ai.sentisense.params.MetricDistributionOptions;
import ai.sentisense.params.MetricsOptions;
import java.util.List;
import java.util.Map;

/** Time-series metrics for any tracked entity: a ticker, or the slug of a person, product or topic. */
public final class EntityMetricsResource {
    private final HttpCore core;

    EntityMetricsResource(HttpCore core) {
        this.core = core;
    }

    /**
     * Get time-series metric data for an entity using the v2 Serving Metrics API.
     *
     * @param symbol a ticker or an entity slug
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<ServingMetric> getMetrics(String symbol, MetricsOptions options) {
        MetricsOptions opts = options == null ? new MetricsOptions() : options;
        return core.get(
                "/api/v2/metrics/entity/" + seg(symbol) + "/metric/" + seg(opts.getMetricType()),
                opts.toQueryParams(),
                Types.list(ServingMetric.class));
    }

    /**
     * Same as {@link #getMetrics(String, MetricsOptions)} with the server's defaults.
     *
     * @param symbol a ticker or an entity slug
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<ServingMetric> getMetrics(String symbol) {
        return getMetrics(symbol, null);
    }

    /**
     * Get a metric broken down by dimension (default dimension: source).
     *
     * <p><code>valueType</code> on the response says what each number in <code>distribution</code> is.
     * For a count metric such as <code>"mentions"</code> it is <code>"SHARE_PERCENT"</code>: each
     * source's percentage share of the total, summing to about 100. For <code>"sentiment"</code> it is
     * <code>"MEAN"</code>: each source's mean polarity over the window, in [-1, 1].
     * <code>"sentisense_score"</code> has no per-source split and answers with an empty distribution.
     *
     * @param symbol a ticker or an entity slug
     * @param metricType the metric, such as {@code "sentiment"}
     * @param options optional parameters, or {@code null} for the defaults
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public MetricDistribution getDistribution(
            String symbol, String metricType, MetricDistributionOptions options) {
        Map<String, Object> params = Query.of("dimension", "source");
        Query.with(params, options == null ? null : options.toQueryParams());
        return core.get(
                "/api/v2/metrics/entity/" + seg(symbol) + "/distribution/" + seg(metricType),
                params,
                MetricDistribution.class);
    }

    /**
     * Same as {@link #getDistribution(String, String, MetricDistributionOptions)} with the server's defaults.
     *
     * @param symbol a ticker or an entity slug
     * @param metricType the metric, such as {@code "sentiment"}
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public MetricDistribution getDistribution(String symbol, String metricType) {
        return getDistribution(symbol, metricType, null);
    }

    /**
     * List the slices the API reports for one entity's metric.
     *
     * <p>Today it returns only the entity's own type marker, <code>[{ dimension: "type", values: ["root"]
     * }]</code>, for every entity and metric. It does not list <code>"source"</code> or
     * <code>"publisher"</code>, which <code>getDistribution()</code> accepts, so it cannot tell you
     * what a metric breaks down by. To break a metric down by source, pass <code>"source"</code> to
     * <code>getDistribution()</code> directly.
     *
     * <p>Returns a plain array. Available on every tier; each call counts against the monthly quota.
     *
     * @param symbol a ticker or an entity slug
     * @param metricType the metric, such as {@code "sentiment"}
     * @return the decoded rows
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public List<MetricSlice> getSlices(String symbol, String metricType) {
        String entity = requirePathSegment("entityMetrics.getSlices", "symbol", symbol);
        String metric = requirePathSegment("entityMetrics.getSlices", "metricType", metricType);
        return core.get(
                "/api/v2/metrics/entity/" + seg(entity) + "/metric/" + seg(metric) + "/slices",
                null,
                Types.list(MetricSlice.class));
    }

    /**
     * A path argument must fill its own segment. An empty value leaves the segment blank, and a
     * "." or ".." would resolve the path to another endpoint, so each is refused before a request.
     */
    private static String requirePathSegment(String method, String name, String value) {
        if (value == null || value.trim().isEmpty() || value.equals(".") || value.equals("..")) {
            throw new SentiSenseException(
                    method + ": " + name + " must not be empty, \".\" or \"..\" (got "
                            + (value == null ? "null" : "\"" + value + "\"") + ")");
        }
        return value;
    }
}
