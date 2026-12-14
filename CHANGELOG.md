# Changelog

## 0.2.0

### Added

- `entityMetrics().getMeanBy(symbol, metricType, dimension, options)` returns a metric's mean per source,
  publisher or type as a `Map<String, Double>`, with an optional window and `weighting("mentions")`
  through the new `MetricMeanByOptions`.
- `entityMetrics().getBaselines(symbol, metricType)` returns the weekly historical and peer baselines as
  `MetricBaselines`, made of `MetricBaseline`, `MetricBaselineWeek` and `MetricBaselineDay`. Baseline
  values are means over stored rows, not the daily series' unit; the model comments say how to
  compare them. `MetricBaseline.getTtlDays()` and `MetricBaselineDay.getDayName()` read the two
  fields the API returns beside the documented ones.

### Removed

- `Fundamentals.getSource()`: the API always sends an empty string there.

## 0.1.0

First release.

- A synchronous client for the SentiSense API on Java 11 and later, built on the JDK HTTP client
  and Jackson. A client is immutable and thread-safe; a missing key fails when it is built.
- Every endpoint area: stocks (including the trailing and forward P/E from
  `stocks().getFundamentalsPe()`), the SentiSense Rating, documents and stories, entity metrics,
  news signals, insights, insider trades, congressional trades, institutional 13F, analyst
  ratings, earnings and the earnings calendar, ETFs, options, the screener, Market Mood, the market
  summary, indexes, trackers and the ontology.
- Typed models for every response, including `StoryDetail`, `HistoricalRevenue` and
  `InstitutionDetail`. Models keep fields they do not declare, readable through
  `getAdditionalProperties()`.
- `PreviewResponse<T>` for endpoints that give the free plan a shorter answer.
- `client.health()` checks the connection and the key with one request, without throwing.
- Retries for the per-minute 429, server errors, dropped connections and timeouts, with
  `Retry-After` honoured and `quota_exceeded` never retried. A long chart that is still being
  built (HTTP 202) is waited on and retried.
- One exception hierarchy under `SentiSenseException`, including `NetworkException` for failures
  with no HTTP response, whose code names the cause (`"timeout"`, `"ENOTFOUND"`,
  `"ECONNREFUSED"`, ...).
