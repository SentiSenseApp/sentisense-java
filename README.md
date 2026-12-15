# SentiSense Java SDK

The official Java client for the [SentiSense](https://sentisense.ai) API: prices and fundamentals, news and social sentiment, the SentiSense Score and Rating, insider and congressional trades, 13F holdings, analyst ratings, earnings, options positioning, ETFs and a screener.

It runs on Java 11 and later, uses the JDK's own HTTP client, and depends only on Jackson.

## Install

Maven:

```xml
<dependency>
  <groupId>ai.sentisense</groupId>
  <artifactId>sentisense-java</artifactId>
  <version>0.2.0</version>
</dependency>
```

Gradle:

```groovy
implementation "ai.sentisense:sentisense-java:0.2.0"
```

You need an API key. The free one at [app.sentisense.ai/get-api-key](https://app.sentisense.ai/get-api-key) works with every endpoint.

## Quick start

```java
import ai.sentisense.SentiSense;
import ai.sentisense.models.*;

SentiSense client = new SentiSense(); // reads SENTISENSE_API_KEY

StockQuote quote = client.stocks().getQuote("NVDA");
System.out.println(quote.getCurrentPrice() + " " + quote.getChangePercent());

PreviewResponse<AnalystConsensus> consensus = client.analyst().consensus("NVDA");
System.out.println(consensus.getData().getConsensusLabel());
```

A runnable version is in [`examples/QuickStart.java`](examples/QuickStart.java). [`examples/market-report`](examples/market-report)
is a small Maven project that prints a price, Score and analyst line per ticker.

## Configuration

```java
SentiSense client = SentiSense.builder()
        .apiKey("your-key")                    // default: SENTISENSE_API_KEY
        .timeout(Duration.ofSeconds(30))       // per request
        .maxRetries(3)                         // 0 to handle 429s, 5xx and network failures yourself
        .userAgentSuffix("my-bot/1.4")         // appended to sentisense-java/<version>
        .build();
```

A missing key fails when the client is built, before any request. A client is immutable and thread-safe, so build one and share it. Pass your own `Transport` to `builder().transport(...)` to route calls through a proxy or add tracing.

To check a new setup before anything else, `health()` makes one request and reports what happened instead of throwing:

```java
HealthStatus status = client.health();
System.out.println(status.isOk() + " " + status.isReachable() + " " + status.getKeyValid() + " " + status.getLatencyMs());
if (!status.isOk()) System.out.println(status.getError().getMessage()); // the DNS, connection, proxy or key problem, in words
```

It does not count toward the monthly allowance.

## Response shapes

- Methods that take optional parameters accept an options object, such as `new GetChartOptions().timeframe("1Y")`, or `null`. Most have a shorter overload without it.
- Endpoints that serve a shorter preview on the free plan return `PreviewResponse<T>`: read the payload from `getData()`, and `getIsPreview()`, `getPreviewReason()` and `getTotalCount()` beside it. A missing `totalCount` means the endpoint returned everything.
- Every field can be absent or `null`. A field the API adds after this release is still readable through `getAdditionalProperties()`.
- Timestamps are epoch seconds or epoch milliseconds; each getter's Javadoc names the unit. Calendar dates are `"YYYY-MM-DD"` strings.

The behaviour shared by every SentiSense SDK (previews, paging, retries, errors, units) is described in [the SDK guide](https://sentisense.ai/docs/support/using-the-python-and-node-sdks/).

## API reference

Each area is reached from the client, such as `client.stocks()` or `client.insider()`. Each section lists the calls and links to the API docs page that explains every field.

### Stocks

```java
client.stocks().list()                                      // every ticker we cover
client.stocks().listDetailed()                              // the same, with names and entity ids
client.stocks().listPopular()                               // the most-followed tickers
client.stocks().listPopularDetailed()                       // the same, with names
client.stocks().getPrice("AAPL")                            // latest price, delayed 15 minutes
client.stocks().getPrices(List.of("AAPL", "NVDA"))          // several at once
client.stocks().getQuote("AAPL")                            // day range, 52-week range, market cap, P/E
client.stocks().getProfile("AAPL")                          // company profile
client.stocks().getChart("AAPL", new GetChartOptions().timeframe("6M"))  // price bars
client.stocks().getMarketStatus()                           // is the market open
client.stocks().getSimilar("AAPL")                          // peers
client.stocks().getEtfs("NVDA", new GetStockEtfsOptions().limit(5))      // ETFs that hold it, heaviest weight first
client.stocks().getGraph("AAPL")                            // people, products and peers
client.stocks().getEntities("AAPL")                         // entities linked to the stock
client.stocks().getSentiment("AAPL")                        // the headline sentiment picture
client.stocks().getMetricsBreakdown("AAPL", "mentions")     // a metric split by entity
client.stocks().getAISummary("AAPL", new GetAISummaryOptions().depth("deep"))  // our research report
client.stocks().getFundamentals("AAPL")                     // statements, as filed
client.stocks().getFundamentalsHistory("AAPL")              // up to 40 quarters or 20 years
client.stocks().getFundamentalsPe("AAPL", new GetFundamentalsPeOptions().interval("annual").range("10Y"))  // trailing and forward P/E, P/E over time
client.stocks().getFundamentalsPeriods("AAPL")              // the fiscal periods available
client.stocks().getCurrentFundamentals("AAPL")              // trailing-twelve-month ratios
client.stocks().getHistoricalRevenue("AAPL")                // revenue, profit and EPS per recent period
client.stocks().getShortInterest("GME", new GetShortInterestOptions().limit(12))  // short interest by settlement date
client.stocks().getShortVolume("GME")                       // daily short volume
client.stocks().getFloat("GME")                             // shares available to trade
client.stocks().getImages(List.of("AAPL"))                  // logos
client.stocks().getDescriptions(List.of("AAPL"))            // company profiles by ticker
client.stocks().getKpis("TSLA")                             // company KPIs from earnings filings
client.stocks().listKpiCoverage()                           // tickers with KPIs
client.stocks().getKpiTypes("TSLA")                         // the KPIs a ticker has
```

For a fund, use `etfs().quote()`. Statement figures are in the company's own currency (`getReportedCurrency()`). Free keys get full KPI series for the sample companies and a preview for the rest. [Stocks API docs](https://sentisense.ai/docs/api/stocks/)

### SentiSense Rating

```java
client.stocks().getRating("AAPL")                           // the daily A to F grade
```

`getRating` returns a `StockRating` or a `StockNotRated`; branch on `getRated()`. [Rating API docs](https://sentisense.ai/docs/api/sentisense-rating/)

### Documents and news

```java
client.documents().getByTicker("AAPL", new GetByTickerOptions().source("news").days(3))  // news and social posts about a stock
client.documents().getByTickerRange("AAPL", new GetByTickerRangeOptions("2026-11-01", "2026-11-07"))
client.documents().getByEntity("Nancy-Pelosi")              // posts about an entity
client.documents().getBySource("reddit")                    // the latest from one source
client.documents().search("NVDA earnings", new SearchDocumentsOptions().days(7).limit(20))  // plain-language search
client.documents().getStories(new GetStoriesOptions().limit(10))  // today's stories
client.documents().getStoriesByTicker("AAPL")               // stories about one stock
client.documents().searchStories(new SearchStoriesOptions("fed decision").days(30))
client.documents().getStoryDetail("cluster_abc123")         // one story in full
```

Documents carry sentiment, entities and a link, not the article text. `getStoryDetail` returns a `StoryDetail`, with its `timeline` typed as `StoryTimelineEntry`. [Documents API docs](https://sentisense.ai/docs/api/documents/)

### Entity metrics

```java
client.entityMetrics().getMetrics("AAPL", new MetricsOptions().metricType("sentiment"))  // one metric over time
client.entityMetrics().getDistribution("AAPL", "mentions", new MetricDistributionOptions().dimension("source"))
client.entityMetrics().getSlices("AAPL", "mentions")        // today only the entity's type marker
client.entityMetrics().getMeanBy("AAPL", "sentiment", "source", new MetricMeanByOptions().weighting("mentions"))  // mean per source
client.entityMetrics().getBaselines("AAPL", "mentions")     // weekly historical and peer baselines
```

Sentiment runs from -1 to 1. The SentiSense Score is sentiment weighted by attention and has no fixed range. `startTime` and `endTime` are epoch milliseconds. [Metrics API docs](https://sentisense.ai/docs/api/metrics/)

### News signals

```java
client.newsSignals().getEventCounts("NVDA", new NewsSignalsOptions().days(7))  // what its headlines were about, per day and category
client.newsSignals().getMarketEventCounts(new NewsSignalsOptions().from("2026-11-01").to("2026-11-22"))
client.newsSignals().getHeadlineScores("NVDA")              // headlines scored for uncertainty, promotion, resolution
client.newsSignals().getMarketHeadlineScores()              // the same over every news headline
```

Pass `days` (1 to 90, default 30), or `from` and `to` as `"YYYY-MM-DD"`. These are counts over closed US Eastern days, not the SentiSense Score; a free key receives the last 7 days. [News signals API docs](https://sentisense.ai/docs/api/news-signals/)

### Insights

```java
client.insights().stock("AAPL")                             // signals for one stock
client.insights().stockRange("AAPL", new GetStockInsightsRangeOptions("2026-11-01", "2026-11-30"))
client.insights().market()                                  // market-wide signals
client.insights().latest()                                  // the newest across every stock; free keys get the top 5
client.insights().types("AAPL")                             // which signal types exist for a stock
```

[Insights API docs](https://sentisense.ai/docs/api/insights/)

### Insider trading (Form 4)

```java
client.insider().getTrades("NVDA", new GetInsiderTradesOptions().lookbackDays(90))  // each filed trade in one stock
client.insider().getActivity()                              // buying and selling across the market
client.insider().getClusterBuys()                           // three or more insiders buying the same stock
```

Count real buying and selling by `transactionCode` (`P` and `S` are open-market trades). [Insider trading API docs](https://sentisense.ai/docs/api/insider-trading/)

### Options

```java
client.options().getOverview()                              // where options activity is unusual today
client.stocks().getOptionsSummary("NVDA")                   // one stock's options picture
client.stocks().getOptionsHistory("NVDA")                   // the same readings as a daily series
client.stocks().getOptionsIntradayHistory("NVDA")           // every 15-minute reading from one session (PRO)
```

[Options API docs](https://sentisense.ai/docs/api/options/)

### Congressional trading

```java
client.politicians().getActivity(new GetPoliticianActivityOptions().lookbackDays(30))  // recent STOCK Act disclosures
client.politicians().getFilings("NVDA")                     // disclosures for one stock
client.politicians().getDirectory()                         // the member directory
client.politicians().getMembers()                           // members with trades
client.politicians().getMember("nancy-pelosi")              // one member's profile and trades
```

[Congressional trading API docs](https://sentisense.ai/docs/api/politicians/)

### Institutional flows (13F)

```java
client.institutional().getQuarters()                        // the 13F quarters we hold, newest first
client.institutional().getFlows()                           // the latest quarter's biggest inflows and outflows
client.institutional().getHolders("AAPL")                   // who holds a stock
client.institutional().getHoldersHistory("AAPL")            // ownership by quarter
client.institutional().getActivists("2026-06-30")           // activist positions for a quarter
client.institutional().getBondFlows("2026-06-30")           // convertible bonds institutions hold, by issuer
client.institutional().getOptionFlows("2026-06-30")         // calls and puts institutions report, by stock
client.institutional().listInstitutions(new ListInstitutionsOptions().q("berkshire"))  // find funds by name
client.institutional().getInstitutionDetail("Berkshire-Hathaway")  // one filer's holdings, option legs and successor
client.institutional().getInstitutionHistory("Renaissance-Technologies")  // its book quarter by quarter
```

[Institutional flows API docs](https://sentisense.ai/docs/api/institutional-flows/)

### Analyst ratings

```java
client.analyst().consensus("AAPL")                          // price target range, analyst count, upside
client.analyst().consensusHistory("AAPL")                   // the consensus day by day
client.analyst().calledIt("AAPL")                           // which analysts called the stock's big moves
client.analyst().actions("AAPL", new GetAnalystActionsOptions().lookbackDays(30))  // upgrades and downgrades, with price targets
client.analyst().estimates("AAPL")                          // EPS estimates and past surprises
client.analyst().marketActivity()                           // analyst actions across every stock
client.analyst().coverage("NVDA")                           // who covers a stock and what they said last
client.analyst().profile("gil-luria")                       // one analyst and the stocks they cover
client.analyst().calls("gil-luria")                         // their price target notes, newest first
```

[Analyst ratings API docs](https://sentisense.ai/docs/api/analyst-ratings/)

### Earnings

```java
client.earnings().getSummaries("AAPL")                      // what the company reported, by quarter
client.earnings().getRecent(new GetRecentEarningsOptions().days(7))  // who just reported
client.earnings().getReactions("AAPL")                      // how the price moved on each report
client.earnings().getStatistics()                           // the market-wide beat rate
client.earnings().getRanked()                               // the reports that matter most
client.calendar().getEarnings(new GetEarningsCalendarOptions().ticker("AAPL"))  // upcoming dates
client.calendar().list()                                    // the calendars available
```

[Earnings API docs](https://sentisense.ai/docs/api/earnings/), [calendar API docs](https://sentisense.ai/docs/api/calendar/)

### ETFs

```java
client.etfs().list()                                        // the funds we cover
client.etfs().quote("SPY")                                  // AUM, NAV, expense ratio and price
client.etfs().holdings("SPY")                               // what the fund holds
client.etfs().analystAggregate("SPY")                       // holdings-weighted analyst view
client.etfs().insiderAggregate("SPY")                       // holdings-weighted insider activity
client.etfs().sentimentAggregate("SPY")                     // holdings-weighted sentiment
```

[ETFs API docs](https://sentisense.ai/docs/api/etfs/)

### Screener

```java
client.screener().fields()                                  // what you can filter and sort on
client.screener().screens()                                 // ready-made screens
client.screener().run(new ScreenerExecuteOptions(new ScreenerPlan().universe("STOCK")).limit(25))
client.screener().runEtfs(new ScreenerExecuteOptions(new ScreenerPlan().universe("ETF")).limit(25))
```

[Screener API docs](https://sentisense.ai/docs/api/screener/)

### Market mood

```java
client.marketMood().get()                                   // the fear to greed market mood
client.marketMood().getSentimentSectors()                   // sentiment by sector, with each sector's Score shifts
client.marketMood().getSentimentBreadth()                   // how many stocks lean bullish or bearish
client.marketSummary().get()                                // our written market summary
```

[Market mood API docs](https://sentisense.ai/docs/api/market-mood/), [market summary API docs](https://sentisense.ai/docs/api/market-summary/)

### Indexes and trackers

```java
client.indexes().list()                                     // the composite indexes
client.indexes().get("ai-sentiment")                        // one index now
client.indexes().history("ai-sentiment", 90)                // its last 90 days
client.trackers().list()                                    // the trackers
client.trackers().get("data-center-moratoriums")            // one tracker's snapshot; render by its viewType
```

[Indexes API docs](https://sentisense.ai/docs/api/indexes/), [trackers API docs](https://sentisense.ai/docs/api/trackers/)

### Ontology

```java
client.ontology().searchEntities("Tesla", new SearchEntitiesOptions().type("company").limit(5))  // turn a name into a ticker and slug
client.ontology().getPopularEntities()                      // the most-followed people, products and companies
```

`searchEntities` returns a plain list, empty when nothing matches. [Ontology API docs](https://sentisense.ai/docs/api/ontology/)

## Error handling

Every exception is unchecked and extends `SentiSenseException`, which carries `getStatus()`, `getCode()` (the body's `error` field) and the parsed `getBody()`.

```java
try {
    client.stocks().getQuote("AAPL");
} catch (NotFoundException e) {
    System.out.println("not covered: " + e.getCode());
} catch (NetworkException e) {
    System.out.println("could not reach the API: " + e.getCode() + " " + e.getMessage());
} catch (SentiSenseException e) {
    System.out.println(e.getStatus() + " " + e.getMessage());
}
```

| What happened | Exception |
|---|---|
| Missing or invalid key | `AuthenticationException` |
| Unknown or uncovered ticker | `NotFoundException` |
| Rate limit or monthly allowance | `RateLimitException` (`getRetryAfter()`) |
| Long chart still building | `DeepHistoryUnavailableException` |
| Server busy for longer than the client will wait | `TemporarilyUnavailableException` (`getRetryAfter()`) |
| No response arrived: DNS, a refused or dropped connection, a proxy, TLS or a timeout | `NetworkException` (`getCode()` is `"timeout"`, `"ENOTFOUND"`, `"ECONNREFUSED"`, ...) |
| Anything else | `ApiException` |

The client retries the per-minute 429, server errors and network failures three times, honouring `Retry-After`, and never retries `quota_exceeded`. When the server asks for a wait longer than 120 seconds, the exception comes back at once with the server's figure in `getRetryAfter()`. An empty, `"."` or `".."` path argument is refused before any request, with the code `"invalid_argument"`.

## Links

- API docs: [sentisense.ai/docs/api](https://sentisense.ai/docs/api/)
- Help with keys, limits and previews: [sentisense.ai/docs/support](https://sentisense.ai/docs/support/)
- Changelog: [CHANGELOG.md](CHANGELOG.md)

SentiSense provides research data for informational and educational purposes, not investment advice.

## License

MIT. See [LICENSE](LICENSE).
