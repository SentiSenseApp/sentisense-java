package ai.sentisense;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

import ai.sentisense.http.TransportRequest;
import ai.sentisense.models.ScreenerFilter;
import ai.sentisense.models.ScreenerPlan;
import ai.sentisense.models.ScreenerSort;
import ai.sentisense.models.StockDetail;
import ai.sentisense.models.StockNotRated;
import ai.sentisense.models.StockRating;
import ai.sentisense.models.StockRatingResponse;
import ai.sentisense.params.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

/**
 * Every method sends the method, path, encoded path parameters and query string the API
 * expects, including the defaults.
 */
class RequestShapeTest {
    private static final ObjectMapper JSON = new ObjectMapper();

    /** Every public method, by resource accessor and method name. */
    static final Set<String> ALL_METHODS = new TreeSet<>(Arrays.asList(
            "analyst.actions", "analyst.calledIt", "analyst.calls", "analyst.consensus",
            "analyst.consensusHistory", "analyst.coverage", "analyst.estimates",
            "analyst.marketActivity", "analyst.profile",
            "calendar.getEarnings", "calendar.list",
            "documents.getByEntity", "documents.getBySource", "documents.getByTicker",
            "documents.getByTickerRange", "documents.getStories", "documents.getStoriesByTicker",
            "documents.getStoryDetail", "documents.search", "documents.searchStories",
            "earnings.getRanked", "earnings.getReactions", "earnings.getRecent",
            "earnings.getStatistics", "earnings.getSummaries",
            "entityMetrics.getBaselines", "entityMetrics.getDistribution", "entityMetrics.getMeanBy",
            "entityMetrics.getMetrics", "entityMetrics.getSlices",
            "etfs.analystAggregate", "etfs.holdings", "etfs.insiderAggregate", "etfs.list",
            "etfs.quote", "etfs.sentimentAggregate",
            "indexes.get", "indexes.history", "indexes.list",
            "insider.getActivity", "insider.getClusterBuys", "insider.getTrades",
            "insights.latest", "insights.market", "insights.stock", "insights.stockRange",
            "insights.types", "insights.user",
            "institutional.getActivists", "institutional.getBondFlows", "institutional.getFlows",
            "institutional.getHolders", "institutional.getHoldersHistory",
            "institutional.getInstitutionDetail", "institutional.getInstitutionHistory",
            "institutional.getOptionFlows", "institutional.getQuarters",
            "institutional.listInstitutions",
            "ontology.getPopularEntities", "ontology.searchEntities",
            "marketMood.get", "marketMood.getSentimentBreadth", "marketMood.getSentimentSectors",
            "marketSummary.get",
            "newsSignals.getEventCounts", "newsSignals.getHeadlineScores",
            "newsSignals.getMarketEventCounts", "newsSignals.getMarketHeadlineScores",
            "options.getOverview",
            "politicians.getActivity", "politicians.getDirectory", "politicians.getFilings",
            "politicians.getMember", "politicians.getMembers",
            "screener.fields", "screener.run", "screener.runEtfs", "screener.screens",
            "stocks.getAISummary", "stocks.getChart", "stocks.getCurrentFundamentals",
            "stocks.getDescriptions", "stocks.getEntities", "stocks.getEtfs", "stocks.getFloat",
            "stocks.getFundamentals", "stocks.getFundamentalsHistory",
            "stocks.getFundamentalsPe", "stocks.getFundamentalsPeriods", "stocks.getGraph",
            "stocks.getHistoricalRevenue",
            "stocks.getImages", "stocks.getKpiTypes", "stocks.getKpis", "stocks.getMarketStatus",
            "stocks.getMetricsBreakdown", "stocks.getOptionsHistory",
            "stocks.getOptionsIntradayHistory", "stocks.getOptionsSummary", "stocks.getPrice",
            "stocks.getPrices", "stocks.getProfile", "stocks.getQuote", "stocks.getRating",
            "stocks.getSentiment", "stocks.getShortInterest", "stocks.getShortVolume",
            "stocks.getSimilar", "stocks.list", "stocks.listDetailed", "stocks.listKpiCoverage",
            "stocks.listPopular", "stocks.listPopularDetailed",
            "trackers.get", "trackers.list"));

    static final class Case {
        final String name;
        final Function<SentiSense, Object> call;
        final String method;
        final String path;
        final String query;
        final String response;
        final String body;

        Case(String name, Function<SentiSense, Object> call, String method, String path,
                String query, String response, String body) {
            this.name = name;
            this.call = call;
            this.method = method;
            this.path = path;
            this.query = query;
            this.response = response;
            this.body = body;
        }
    }

    private static Case get(String name, Function<SentiSense, Object> call, String path, String query) {
        return new Case(name, call, "GET", path, query, "{}", null);
    }

    private static Case getList(String name, Function<SentiSense, Object> call, String path, String query) {
        return new Case(name, call, "GET", path, query, "[]", null);
    }

    private static final String DATE = "2026-06-30";

    static List<Case> cases() {
        Map<String, String> filter = new LinkedHashMap<>();
        filter.put("state", "TX");
        filter.put("category", "local");
        ScreenerPlan plan = new ScreenerPlan()
                .universe("STOCK")
                .filters(List.of(new ScreenerFilter().fieldName("sentisenseScore").op("GTE").value(50.0)))
                .sort(new ScreenerSort().fieldName("sentisenseScore").dir("DESC"));
        String planJson = "{\"plan\":{\"universe\":\"STOCK\",\"filters\":[{\"fieldName\":\"sentisenseScore\","
                + "\"op\":\"GTE\",\"value\":50.0}],\"sort\":{\"fieldName\":\"sentisenseScore\",\"dir\":\"DESC\"}},"
                + "\"tickers\":[\"AAPL\"],\"limit\":10}";

        return List.of(
                // stocks
                getList("stocks.list", c -> c.stocks().list(), "/api/v1/stocks", null),
                getList("stocks.listDetailed", c -> c.stocks().listDetailed(), "/api/v1/stocks/detailed", null),
                getList("stocks.listPopular", c -> c.stocks().listPopular(), "/api/v1/stocks/popular", null),
                getList("stocks.listPopularDetailed", c -> c.stocks().listPopularDetailed(),
                        "/api/v1/stocks/popular/detailed", null),
                get("stocks.getPrice", c -> c.stocks().getPrice("AAPL"), "/api/v1/stocks/price", "ticker=AAPL"),
                get("stocks.getQuote", c -> c.stocks().getQuote("brk.b"), "/api/v1/stocks/brk.b/quote", null),
                getList("stocks.getPrices", c -> c.stocks().getPrices(List.of("AAPL", "MSFT")),
                        "/api/v1/stocks/prices", "tickers=AAPL%2CMSFT"),
                get("stocks.getImages",
                        c -> c.stocks().getImages(List.of("AAPL", "MSFT"), new GetImagesOptions().forced(true)),
                        "/api/v1/stocks/images", "tickers=AAPL%2CMSFT&forced=true"),
                get("stocks.getDescriptions", c -> c.stocks().getDescriptions(List.of("AAPL"), null),
                        "/api/v1/stocks/descriptions", "tickers=AAPL"),
                getList("stocks.getSimilar", c -> c.stocks().getSimilar("AAPL", new GetSimilarOptions().limit(5)),
                        "/api/v1/stocks/AAPL/similar", "limit=5"),
                getList("stocks.getEtfs", c -> c.stocks().getEtfs("nvda", new GetStockEtfsOptions().limit(3)),
                        "/api/v1/stocks/nvda/etfs", "limit=3"),
                get("stocks.getProfile", c -> c.stocks().getProfile("AAPL", new GetProfileOptions().forced(false)),
                        "/api/v1/stocks/AAPL/profile", "forced=false"),
                get("stocks.getSentiment", c -> c.stocks().getSentiment("AAPL"), "/api/v1/stocks/AAPL/sentiment", null),
                getList("stocks.getEntities", c -> c.stocks().getEntities("AAPL"), "/api/v1/stocks/AAPL/entities", null),
                get("stocks.getGraph", c -> c.stocks().getGraph("aapl", new GetStockGraphOptions().depth(2).cap(10)),
                        "/api/v1/stocks/AAPL/graph", "depth=2&cap=10"),
                get("stocks.getAISummary",
                        c -> c.stocks().getAISummary("AAPL", new GetAISummaryOptions().depth("deep")),
                        "/api/v1/stocks/AAPL/ai-summary", "depth=deep"),
                get("stocks.getMetricsBreakdown",
                        c -> c.stocks().getMetricsBreakdown("AAPL", "sentiment",
                                new GetMetricsBreakdownOptions().startTime(1700000000000L).endTime(1700086400000L)),
                        "/api/v1/stocks/AAPL/metrics/sentiment/breakdown",
                        "startTime=1700000000000&endTime=1700086400000"),
                getList("stocks.getChart", c -> c.stocks().getChart("AAPL", null), "/api/v1/stocks/chart", "ticker=AAPL"),
                getList("stocks.getChart#timeframe",
                        c -> c.stocks().getChart("AAPL", new GetChartOptions().timeframe("1Y")),
                        "/api/v1/stocks/chart", "ticker=AAPL&timeframe=1Y"),
                get("stocks.getMarketStatus", c -> c.stocks().getMarketStatus(), "/api/v1/stocks/market-status", null),
                get("stocks.getFundamentals",
                        c -> c.stocks().getFundamentals("AAPL",
                                new GetFundamentalsOptions().timeframe("annual").fiscalPeriod("FY").fiscalYear(2025)),
                        "/api/v1/stocks/fundamentals", "ticker=AAPL&timeframe=annual&fiscalPeriod=FY&fiscalYear=2025"),
                get("stocks.getFundamentalsHistory",
                        c -> c.stocks().getFundamentalsHistory("AAPL",
                                new GetFundamentalsHistoryOptions().timeframe("quarterly").limit(8)),
                        "/api/v1/stocks/fundamentals/history", "ticker=AAPL&timeframe=quarterly&limit=8"),
                get("stocks.getFundamentalsPe", c -> c.stocks().getFundamentalsPe("AAPL"),
                        "/api/v1/stocks/fundamentals/pe", "ticker=AAPL"),
                get("stocks.getFundamentalsPe#intervalRange",
                        c -> c.stocks().getFundamentalsPe("AAPL",
                                new GetFundamentalsPeOptions().interval("annual").range("10Y")),
                        "/api/v1/stocks/fundamentals/pe", "ticker=AAPL&interval=annual&range=10Y"),
                get("stocks.getFundamentalsPe#window",
                        c -> c.stocks().getFundamentalsPe("AAPL",
                                new GetFundamentalsPeOptions().interval("weekly").from("2026-11-01").to("2026-11-28")),
                        "/api/v1/stocks/fundamentals/pe", "ticker=AAPL&interval=weekly&from=2026-11-01&to=2026-11-28"),
                get("stocks.getFundamentalsPeriods", c -> c.stocks().getFundamentalsPeriods("AAPL"),
                        "/api/v1/stocks/fundamentals/periods", "ticker=AAPL"),
                get("stocks.getCurrentFundamentals", c -> c.stocks().getCurrentFundamentals("AAPL"),
                        "/api/v1/stocks/fundamentals/current", "ticker=AAPL"),
                get("stocks.getHistoricalRevenue", c -> c.stocks().getHistoricalRevenue("AAPL"),
                        "/api/v1/stocks/fundamentals/historical/revenue", "ticker=AAPL"),
                get("stocks.getShortInterest",
                        c -> c.stocks().getShortInterest("AAPL", new GetShortInterestOptions().limit(12)),
                        "/api/v1/stocks/short-interest", "ticker=AAPL&limit=12"),
                get("stocks.getFloat", c -> c.stocks().getFloat("AAPL"), "/api/v1/stocks/float", "ticker=AAPL"),
                get("stocks.getShortVolume", c -> c.stocks().getShortVolume("AAPL", null),
                        "/api/v1/stocks/short-volume", "ticker=AAPL"),
                get("stocks.getKpis", c -> c.stocks().getKpis("aapl"), "/api/v1/stocks/AAPL/kpis", null),
                get("stocks.listKpiCoverage", c -> c.stocks().listKpiCoverage(), "/api/v1/stocks/with-kpis", null),
                getList("stocks.getKpiTypes", c -> c.stocks().getKpiTypes("tsla"), "/api/v1/stocks/TSLA/kpis/types", null),
                get("stocks.getOptionsSummary", c -> c.stocks().getOptionsSummary("nvda"),
                        "/api/v1/stocks/NVDA/options/summary", null),
                get("stocks.getOptionsHistory",
                        c -> c.stocks().getOptionsHistory("nvda", new GetOptionsHistoryOptions().window("2y")),
                        "/api/v1/stocks/NVDA/options/history", "window=2y"),
                get("stocks.getOptionsIntradayHistory",
                        c -> c.stocks().getOptionsIntradayHistory("nvda",
                                new GetOptionsIntradayHistoryOptions().session("2026-10-14")),
                        "/api/v1/stocks/NVDA/options/intraday-history", "session=2026-10-14"),
                get("stocks.getRating", c -> c.stocks().getRating("aapl"), "/api/v1/rating/AAPL", null),

                // documents
                get("documents.getByTicker",
                        c -> c.documents().getByTicker("AAPL",
                                new GetByTickerOptions().source("news").days(3).hours(12).limit(5)),
                        "/api/v1/documents/ticker/AAPL", "source=news&days=3&hours=12&limit=5"),
                get("documents.getByTickerRange",
                        c -> c.documents().getByTickerRange("AAPL",
                                new GetByTickerRangeOptions("2026-01-01", "2026-01-31").limit(10)),
                        "/api/v1/documents/ticker/AAPL/range", "startDate=2026-01-01&endDate=2026-01-31&limit=10"),
                get("documents.getByEntity", c -> c.documents().getByEntity("elon-musk", null),
                        "/api/v1/documents/entity/elon-musk", null),
                get("documents.search",
                        c -> c.documents().search("apple earnings", new SearchDocumentsOptions().days(7)),
                        "/api/v1/documents/search", "query=apple+earnings&days=7"),
                get("documents.getBySource",
                        c -> c.documents().getBySource("reddit", new GetBySourceOptions().sort("top")),
                        "/api/v1/documents/source/reddit", "sort=top"),
                getList("documents.getStories",
                        c -> c.documents().getStories(new GetStoriesOptions().limit(5).offset(10)),
                        "/api/v1/documents/stories", "limit=5&offset=10"),
                get("documents.getStoryDetail", c -> c.documents().getStoryDetail("abc 123"),
                        "/api/v1/documents/stories/abc%20123", null),
                getList("documents.searchStories",
                        c -> c.documents().searchStories(new SearchStoriesOptions("fed rate cut").days(3)),
                        "/api/v1/documents/stories/search", "query=fed+rate+cut&days=3"),
                getList("documents.getStoriesByTicker",
                        c -> c.documents().getStoriesByTicker("AAPL", new GetStoriesByTickerOptions().limit(2)),
                        "/api/v1/documents/stories/ticker/AAPL", "limit=2"),

                // etfs
                getList("etfs.list", c -> c.etfs().list(), "/api/v1/etfs", null),
                get("etfs.quote", c -> c.etfs().quote("spy"), "/api/v1/etfs/SPY/quote", null),
                get("etfs.holdings", c -> c.etfs().holdings("qqq"), "/api/v1/etfs/QQQ/holdings", null),
                get("etfs.analystAggregate", c -> c.etfs().analystAggregate("spy"),
                        "/api/v1/etfs/SPY/aggregates/analyst", null),
                get("etfs.insiderAggregate",
                        c -> c.etfs().insiderAggregate("spy", new GetEtfInsiderAggregateOptions().lookbackDays(90)),
                        "/api/v1/etfs/SPY/aggregates/insider", "lookbackDays=90"),
                get("etfs.sentimentAggregate", c -> c.etfs().sentimentAggregate("spy"),
                        "/api/v1/etfs/SPY/aggregates/sentiment", null),

                // institutional
                getList("institutional.getQuarters", c -> c.institutional().getQuarters(),
                        "/api/v1/institutional/quarters", null),
                get("institutional.getFlows",
                        c -> c.institutional().getFlows(DATE, new GetFlowsOptions().limit(50)),
                        "/api/v1/institutional/flows", "reportDate=2026-06-30&limit=50"),
                get("institutional.getFlows#latest", c -> c.institutional().getFlows(),
                        "/api/v1/institutional/flows", null),
                get("institutional.getHolders",
                        c -> c.institutional().getHolders("AAPL", null,
                                new GetHoldersOptions().limit(20).offset(40).sortBy("valueUsd").sortDir("desc")),
                        "/api/v1/institutional/holders/AAPL", "limit=20&offset=40&sortBy=valueUsd&sortDir=desc"),
                get("institutional.getHolders#date", c -> c.institutional().getHolders("AAPL", DATE),
                        "/api/v1/institutional/holders/AAPL", "reportDate=2026-06-30"),
                get("institutional.getHoldersHistory",
                        c -> c.institutional().getHoldersHistory("crm", new GetHoldersHistoryOptions().quarters(4)),
                        "/api/v1/institutional/holders/crm/history", "quarters=4"),
                get("institutional.getActivists", c -> c.institutional().getActivists(DATE),
                        "/api/v1/institutional/activist", "reportDate=2026-06-30"),
                get("institutional.getBondFlows", c -> c.institutional().getBondFlows(DATE),
                        "/api/v1/institutional/bonds", "reportDate=2026-06-30"),
                get("institutional.getOptionFlows", c -> c.institutional().getOptionFlows(DATE),
                        "/api/v1/institutional/options", "reportDate=2026-06-30"),
                new Case("institutional.listInstitutions",
                        c -> c.institutional().listInstitutions(
                                new ListInstitutionsOptions().category("hedge_fund").minAumUsd(1e9).limit(20)),
                        "GET", "/api/v1/institutional/institutions", "category=hedge_fund&minAumUsd=1000000000&limit=20",
                        "{\"isPreview\":false,\"data\":{}}", null),
                new Case("institutional.listInstitutions#q",
                        c -> c.institutional().listInstitutions(
                                new ListInstitutionsOptions().q("berkshire").sort("nameAsc")),
                        "GET", "/api/v1/institutional/institutions", "q=berkshire&sort=nameAsc",
                        "{\"isPreview\":false,\"data\":{}}", null),
                get("institutional.getInstitutionDetail",
                        c -> c.institutional().getInstitutionDetail("berkshire-hathaway",
                                new GetInstitutionDetailOptions().limit(10).changeType("NEW", "INCREASED")),
                        "/api/v1/institutional/institution/berkshire-hathaway", "limit=10&changeType=NEW%2CINCREASED"),
                get("institutional.getInstitutionDetail#emptyFilter",
                        c -> c.institutional().getInstitutionDetail("berkshire-hathaway",
                                new GetInstitutionDetailOptions().changeType(List.of())),
                        "/api/v1/institutional/institution/berkshire-hathaway", null),
                get("institutional.getInstitutionHistory",
                        c -> c.institutional().getInstitutionHistory("0001067983",
                                new GetInstitutionHistoryOptions().quarters(8).tickers("AAPL", "KO")),
                        "/api/v1/institutional/institution/0001067983/history", "quarters=8&tickers=AAPL%2CKO"),

                // insider
                get("insider.getActivity", c -> c.insider().getActivity(new GetInsiderOptions().lookbackDays(30)),
                        "/api/v1/insider/activity", "lookbackDays=30"),
                get("insider.getTrades",
                        c -> c.insider().getTrades("aapl", new GetInsiderTradesOptions().lookbackDays(60).limit(5)),
                        "/api/v1/insider/trades/AAPL", "lookbackDays=60&limit=5"),
                get("insider.getClusterBuys", c -> c.insider().getClusterBuys(null), "/api/v1/insider/cluster-buys", null),

                // politicians
                get("politicians.getActivity",
                        c -> c.politicians().getActivity(
                                new GetPoliticianActivityOptions().lookbackDays(30).limit(20).offset(40)),
                        "/api/v1/politicians/activity", "lookbackDays=30&limit=20&offset=40"),
                get("politicians.getFilings",
                        c -> c.politicians().getFilings("nvda", new GetPoliticiansOptions().lookbackDays(365)),
                        "/api/v1/politicians/filings/NVDA", "lookbackDays=365"),
                new Case("politicians.getDirectory",
                        c -> c.politicians().getDirectory(new GetPoliticianDirectoryOptions().q("pelosi").limit(5)),
                        "GET", "/api/v1/politicians/directory", "q=pelosi&limit=5",
                        "{\"isPreview\":false,\"data\":{}}", null),
                get("politicians.getMembers", c -> c.politicians().getMembers(), "/api/v1/politicians/members", null),
                get("politicians.getMember",
                        c -> c.politicians().getMember("nancy-pelosi", new GetPoliticianMemberOptions().limit(10)),
                        "/api/v1/politicians/member/nancy-pelosi", "limit=10"),

                // insights
                get("insights.stock", c -> c.insights().stock("aapl", new GetInsightsOptions().urgency("high")),
                        "/api/v1/insights/stock/AAPL", "urgency=high"),
                get("insights.stockRange",
                        c -> c.insights().stockRange("aapl",
                                new GetStockInsightsRangeOptions("2026-01-01", "2026-02-01").insightType("earnings_pulse")),
                        "/api/v1/insights/stock/AAPL/range",
                        "startDate=2026-01-01&endDate=2026-02-01&insightType=earnings_pulse"),
                get("insights.market", c -> c.insights().market(), "/api/v1/insights/market", null),
                get("insights.latest", c -> c.insights().latest(new GetLatestInsightsOptions().limit(5).urgency("low")),
                        "/api/v1/insights/latest", "limit=5&urgency=low"),
                get("insights.user", c -> c.insights().user(new GetUserInsightsOptions().category("watchlist")),
                        "/api/v1/insights/user", "category=watchlist"),
                getList("insights.types", c -> c.insights().types("aapl"), "/api/v1/insights/stock/AAPL/types", null),

                // analyst
                get("analyst.consensus", c -> c.analyst().consensus("aapl"), "/api/v1/analyst/AAPL/consensus", null),
                get("analyst.consensusHistory",
                        c -> c.analyst().consensusHistory("aapl",
                                new GetAnalystConsensusHistoryOptions().from("2026-01-01").to("2026-02-01").limit(30)),
                        "/api/v1/analyst/AAPL/consensus/history", "from=2026-01-01&to=2026-02-01&limit=30"),
                get("analyst.calledIt", c -> c.analyst().calledIt("smci", new GetAnalystCalledItOptions().limit(3)),
                        "/api/v1/analyst/SMCI/called-it", "limit=3"),
                get("analyst.actions", c -> c.analyst().actions("aapl", new GetAnalystActionsOptions().lookbackDays(90)),
                        "/api/v1/analyst/AAPL/actions", "lookbackDays=90"),
                get("analyst.estimates", c -> c.analyst().estimates("aapl"), "/api/v1/analyst/AAPL/estimates", null),
                get("analyst.marketActivity",
                        c -> c.analyst().marketActivity(new GetAnalystMarketActivityOptions().lookbackDays(7)),
                        "/api/v1/analyst/activity", "lookbackDays=7"),
                get("analyst.coverage",
                        c -> c.analyst().coverage("aapl", new GetAnalystCoverageOptions().lookbackDays(365)),
                        "/api/v1/analyst/AAPL/coverage", "lookbackDays=365"),
                get("analyst.profile", c -> c.analyst().profile("jane-doe"), "/api/v1/analyst/people/jane-doe", null),
                get("analyst.calls", c -> c.analyst().calls("jane-doe", new GetAnalystCallsOptions().limit(25).offset(50)),
                        "/api/v1/analyst/people/jane-doe/calls", "limit=25&offset=50"),

                // entity metrics
                getList("entityMetrics.getMetrics", c -> c.entityMetrics().getMetrics("AAPL", null),
                        "/api/v2/metrics/entity/AAPL/metric/sentiment", null),
                getList("entityMetrics.getMetrics#options",
                        c -> c.entityMetrics().getMetrics("elon-musk",
                                new MetricsOptions().metricType("mentions").startTime(1L).endTime(2L).maxDataPoints(50)),
                        "/api/v2/metrics/entity/elon-musk/metric/mentions", "startTime=1&endTime=2&maxDataPoints=50"),
                get("entityMetrics.getDistribution", c -> c.entityMetrics().getDistribution("AAPL", "mentions", null),
                        "/api/v2/metrics/entity/AAPL/distribution/mentions", "dimension=source"),
                get("entityMetrics.getDistribution#options",
                        c -> c.entityMetrics().getDistribution("AAPL", "mentions",
                                new MetricDistributionOptions().dimension("entity").startTime(1L)),
                        "/api/v2/metrics/entity/AAPL/distribution/mentions", "dimension=entity&startTime=1"),
                getList("entityMetrics.getSlices", c -> c.entityMetrics().getSlices("AAPL", "mentions"),
                        "/api/v2/metrics/entity/AAPL/metric/mentions/slices", null),

                get("entityMetrics.getMeanBy", c -> c.entityMetrics().getMeanBy("AAPL", "sentiment", "source"),
                        "/api/v2/metrics/entity/AAPL/metric/sentiment/mean-by/source", null),
                get("entityMetrics.getMeanBy#options",
                        c -> c.entityMetrics().getMeanBy("AAPL", "sentiment", "source",
                                new MetricMeanByOptions().startTime(1L).endTime(2L).weighting("mentions")),
                        "/api/v2/metrics/entity/AAPL/metric/sentiment/mean-by/source",
                        "startTime=1&endTime=2&weighting=mentions"),
                get("entityMetrics.getBaselines", c -> c.entityMetrics().getBaselines("AAPL", "mentions"),
                        "/api/v2/metrics/entity/AAPL/baselines/mentions", null),

                // news signals
                get("newsSignals.getEventCounts", c -> c.newsSignals().getEventCounts("AAPL"),
                        "/api/v2/metrics/entity/AAPL/event-counts", null),
                get("newsSignals.getEventCounts#days",
                        c -> c.newsSignals().getEventCounts("Jensen-Huang", new NewsSignalsOptions().days(7)),
                        "/api/v2/metrics/entity/Jensen-Huang/event-counts", "days=7"),
                get("newsSignals.getMarketEventCounts", c -> c.newsSignals().getMarketEventCounts(),
                        "/api/v2/metrics/market/event-counts", null),
                get("newsSignals.getMarketEventCounts#window",
                        c -> c.newsSignals().getMarketEventCounts(
                                new NewsSignalsOptions().from("2026-11-01").to("2026-11-22")),
                        "/api/v2/metrics/market/event-counts", "from=2026-11-01&to=2026-11-22"),
                get("newsSignals.getHeadlineScores", c -> c.newsSignals().getHeadlineScores("brk/b", null),
                        "/api/v2/metrics/entity/brk%2Fb/headline-scores", null),
                get("newsSignals.getHeadlineScores#window",
                        c -> c.newsSignals().getHeadlineScores("NVDA",
                                new NewsSignalsOptions().from("2026-10-07").to("2026-11-23")),
                        "/api/v2/metrics/entity/NVDA/headline-scores", "from=2026-10-07&to=2026-11-23"),
                get("newsSignals.getMarketHeadlineScores", c -> c.newsSignals().getMarketHeadlineScores(),
                        "/api/v2/metrics/market/headline-scores", null),
                get("newsSignals.getMarketHeadlineScores#days",
                        c -> c.newsSignals().getMarketHeadlineScores(new NewsSignalsOptions().days(30)),
                        "/api/v2/metrics/market/headline-scores", "days=30"),

                // market mood and summary
                get("marketMood.get", c -> c.marketMood().get(), "/api/v2/market-mood", null),
                get("marketMood.get#days", c -> c.marketMood().get(new MarketMoodOptions().days(30)),
                        "/api/v2/market-mood", "days=30"),
                get("marketMood.getSentimentSectors", c -> c.marketMood().getSentimentSectors(),
                        "/api/v1/sentiment/sectors", null),
                get("marketMood.getSentimentBreadth", c -> c.marketMood().getSentimentBreadth(),
                        "/api/v1/sentiment/breadth", null),
                get("marketSummary.get", c -> c.marketSummary().get(), "/api/v1/market-summary", null),

                // ontology
                getList("ontology.getPopularEntities", c -> c.ontology().getPopularEntities(),
                        "/api/v1/ontology/entities/popular", null),
                getList("ontology.searchEntities",
                        c -> c.ontology().searchEntities("tim cook", new SearchEntitiesOptions().type("person").limit(5)),
                        "/api/v1/ontology/entities/search", "q=tim+cook&type=person&limit=5"),

                // indexes and trackers
                get("indexes.list", c -> c.indexes().list(), "/api/v1/indexes", null),
                get("indexes.get", c -> c.indexes().get("market-mood"), "/api/v1/indexes/market-mood", null),
                get("indexes.history", c -> c.indexes().history("market-mood", 30),
                        "/api/v1/indexes/market-mood/history", "days=30"),
                get("indexes.history#default", c -> c.indexes().history("market-mood"),
                        "/api/v1/indexes/market-mood/history", null),
                get("trackers.list", c -> c.trackers().list(), "/api/v1/trackers", null),
                get("trackers.get",
                        c -> c.trackers().get("state-ai-laws",
                                new TrackerGetParams().scope("all").filter(filter).category("").param("year", 2026)),
                        "/api/v1/trackers/state-ai-laws", "scope=all&filter=state%3ATX%2Ccategory%3Alocal&category=&year=2026"),
                get("trackers.get#wireFilter",
                        c -> c.trackers().get("state-ai-laws", new TrackerGetParams().filter("state:TX")),
                        "/api/v1/trackers/state-ai-laws", "filter=state%3ATX"),

                // calendar and earnings
                get("calendar.list", c -> c.calendar().list(), "/api/v1/calendar", null),
                get("calendar.getEarnings",
                        c -> c.calendar().getEarnings(new GetEarningsCalendarOptions().ticker("AAPL").week("next")
                                .confirmed(true).time("after_close")),
                        "/api/v1/calendar/earnings", "ticker=AAPL&week=next&confirmed=true&time=after_close"),
                get("earnings.getSummaries", c -> c.earnings().getSummaries("goog", new GetEarningsSummariesOptions().limit(4)),
                        "/api/v1/stocks/GOOG/earnings-summaries", "limit=4"),
                get("earnings.getRecent", c -> c.earnings().getRecent(new GetRecentEarningsOptions().days(7).limit(20)),
                        "/api/v1/earnings/recent", "days=7&limit=20"),
                get("earnings.getReactions", c -> c.earnings().getReactions("aapl"),
                        "/api/v1/stocks/AAPL/earnings/reactions", null),
                get("earnings.getStatistics",
                        c -> c.earnings().getStatistics(new GetEarningsStatisticsOptions().window("trailing_52w")),
                        "/api/v1/earnings/statistics", "window=trailing_52w"),
                get("earnings.getRanked",
                        c -> c.earnings().getRanked(new GetRankedEarningsOptions().reportedDays(14).upcomingLimit(5)),
                        "/api/v1/earnings/ranked", "reportedDays=14&upcomingLimit=5"),

                // screener and options
                get("screener.fields", c -> c.screener().fields(), "/api/v1/screener/fields", null),
                get("screener.screens", c -> c.screener().screens(), "/api/v1/screener/screens", null),
                new Case("screener.run",
                        c -> c.screener().run(new ScreenerExecuteOptions(plan).tickers(List.of("AAPL")).limit(10)),
                        "POST", "/api/v1/screener/execute", null, "{\"results\":[],\"matched\":0,\"limit\":10}", planJson),
                new Case("screener.runEtfs",
                        c -> c.screener().runEtfs(new ScreenerExecuteOptions(plan).tickers(List.of("AAPL")).limit(10)),
                        "POST", "/api/v1/screener/etfs/execute", null, "{\"results\":[],\"matched\":0,\"limit\":10}",
                        planJson),
                get("options.getOverview", c -> c.options().getOverview(), "/api/v1/options/overview", null));
    }

    @TestFactory
    Stream<DynamicTest> everyMethodSendsTheExpectedRequest() {
        return cases().stream().map(tc -> dynamicTest(tc.name, () -> {
            TestClients.Wired w = TestClients.wired(0);
            w.transport.respond(200, tc.response);
            tc.call.apply(w.client);
            assertEquals(1, w.transport.requests.size());
            TransportRequest r = w.transport.last();
            assertEquals(tc.method, r.getMethod());
            assertEquals("app.sentisense.ai", r.getUri().getHost());
            assertEquals(tc.path, r.getUri().getRawPath());
            assertEquals(tc.query, r.getUri().getRawQuery());
            assertEquals(TestClients.KEY, r.getHeader("X-SentiSense-API-Key"));
            if (tc.body == null) {
                assertNull(r.getBody());
            } else {
                JsonNode sent = JSON.readTree(new String(r.getBody(), StandardCharsets.UTF_8));
                assertEquals(JSON.readTree(tc.body), sent);
            }
        }));
    }

    @Test
    void theCasesCoverEveryMethodExactlyTheOnesTheSdkHas() {
        Set<String> covered = cases().stream()
                .map(c -> c.name.contains("#") ? c.name.substring(0, c.name.indexOf('#')) : c.name)
                .collect(Collectors.toCollection(TreeSet::new));
        assertEquals(ALL_METHODS, covered);
        assertEquals(115, ALL_METHODS.size());
    }

    @Test
    void theListedMethodsAreThePublicApi() throws Exception {
        Set<String> declared = new TreeSet<>();
        for (java.lang.reflect.Method accessor : SentiSense.class.getDeclaredMethods()) {
            Class<?> resource = accessor.getReturnType();
            if (!java.lang.reflect.Modifier.isPublic(accessor.getModifiers())
                    || !resource.getSimpleName().endsWith("Resource")) {
                continue;
            }
            for (java.lang.reflect.Method m : resource.getDeclaredMethods()) {
                if (java.lang.reflect.Modifier.isPublic(m.getModifiers())) {
                    declared.add(accessor.getName() + "." + m.getName());
                }
            }
        }
        assertEquals(ALL_METHODS, declared);
    }

    @Test
    void fundamentalsPeRefusesARangeWithADateBeforeAnyRequest() {
        TestClients.Wired w = TestClients.wired(0);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> w.client.stocks().getFundamentalsPe("AAPL",
                        new GetFundamentalsPeOptions().range("1Y").from("2026-01-01")));
        assertTrue(e.getMessage().contains("range"));
        assertThrows(IllegalArgumentException.class,
                () -> w.client.stocks().getFundamentalsPe("AAPL",
                        new GetFundamentalsPeOptions().range("MAX").to("2026-06-30")));
        assertTrue(w.transport.requests.isEmpty());
    }

    @Test
    void everyPublicMethodReturnsATypedModel() {
        List<String> untyped = new ArrayList<>();
        for (java.lang.reflect.Method accessor : SentiSense.class.getDeclaredMethods()) {
            Class<?> resource = accessor.getReturnType();
            if (!java.lang.reflect.Modifier.isPublic(accessor.getModifiers())
                    || !resource.getSimpleName().endsWith("Resource")) {
                continue;
            }
            for (java.lang.reflect.Method m : resource.getDeclaredMethods()) {
                if (!java.lang.reflect.Modifier.isPublic(m.getModifiers())) {
                    continue;
                }
                String type = m.getGenericReturnType().getTypeName();
                if (type.contains("JsonNode") || type.equals("java.lang.Object")
                        || type.contains("java.util.Map<java.lang.String, java.lang.Object>")) {
                    untyped.add(accessor.getName() + "." + m.getName() + ": " + type);
                }
            }
        }
        assertEquals(List.of(), untyped);
    }

    @Test
    void noOptionsOverloadsSendNoQuery() {
        List<Function<SentiSense, Object>> calls = new ArrayList<>(List.of(
                c -> c.stocks().getSimilar("AAPL"),
                c -> c.stocks().getProfile("AAPL"),
                c -> c.analyst().actions("AAPL"),
                c -> c.insider().getActivity(),
                c -> c.politicians().getActivity(),
                c -> c.earnings().getRanked(),
                c -> c.calendar().getEarnings(),
                c -> c.trackers().get("market-heatmap"),
                c -> c.institutional().getInstitutionHistory("berkshire-hathaway"),
                c -> c.newsSignals().getEventCounts("AAPL", new NewsSignalsOptions()),
                c -> c.newsSignals().getMarketHeadlineScores()));
        for (Function<SentiSense, Object> call : calls) {
            TestClients.Wired w = TestClients.wired(0);
            w.transport.always(200, "{}");
            try {
                call.apply(w.client);
            } catch (SentiSenseException e) {
                // A list endpoint answered with {} fails to decode; only the request matters here.
            }
            assertNull(w.transport.last().getUri().getRawQuery(), w.transport.last().getUri().toString());
        }
    }

    @Test
    void detailedListsBackfillTheLegacyName() {
        TestClients.Wired w = TestClients.wired(0);
        w.transport.respond(200, "[{\"ticker\":\"A\",\"simpleName\":\"Agilent\","
                + "\"companyName\":\"Agilent Technologies, Inc.\"},"
                + "{\"ticker\":\"B\",\"companyName\":\"Bee Corp\"},{\"ticker\":\"C\",\"name\":\"Kept\"},"
                + "{\"ticker\":\"D\"}]");
        @SuppressWarnings("deprecation")
        List<String> names = w.client.stocks().listDetailed().stream().map(StockDetail::getName)
                .collect(Collectors.toList());
        assertEquals(List.of("Agilent", "Bee Corp", "Kept", ""), names);
    }

    @Test
    void ratingDecodesToTheRatedOrUnratedVariant() {
        TestClients.Wired w = TestClients.wired(0);
        w.transport.respond(200, "{\"rated\":true,\"ticker\":\"AAPL\",\"score\":81.5,\"letter\":\"B\","
                + "\"percentile\":84.0,\"composite\":0.31,\"ratedCount\":1500,\"methodologyVersion\":\"v1\"}");
        StockRatingResponse rated = w.client.stocks().getRating("AAPL");
        StockRating r = assertInstanceOf(StockRating.class, rated);
        assertTrue(r.getRated());
        assertEquals("B", r.getLetter());
        assertEquals(81.5, r.getScore());
        assertEquals(1500, r.getRatedCount());

        w.transport.respond(200, "{\"rated\":false,\"ticker\":\"SPY\",\"reason\":\"not_rated_today\","
                + "\"presentDimensions\":[\"crowd\"]}");
        StockNotRated n = assertInstanceOf(StockNotRated.class, w.client.stocks().getRating("SPY"));
        assertEquals("not_rated_today", n.getReason());
        assertEquals(List.of("crowd"), n.getPresentDimensions());
    }
}
