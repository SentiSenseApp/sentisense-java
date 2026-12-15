package ai.sentisense;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

import ai.sentisense.models.*;
import ai.sentisense.params.NewsSignalsOptions;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

/**
 * Recorded API responses decode into the typed models. Each fixture also makes a round trip:
 * decoded, then written back out, it must equal the original JSON, so no typed field drops or
 * truncates a value (an integer type on a fractional field would fail here) and undeclared fields
 * survive.
 */
class FixturesDecodeTest {
    private static final ObjectMapper MAPPER = HttpCore.MAPPER;

    static JsonNode fixture(String name) {
        try (InputStream in = FixturesDecodeTest.class.getResourceAsStream("/fixtures/" + name)) {
            assertNotNull(in, name);
            return MAPPER.readTree(in);
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    static <T> T decode(JsonNode node, JavaType type) {
        try {
            return MAPPER.readValue(MAPPER.treeAsTokens(node), type);
        } catch (IOException e) {
            throw new AssertionError("decode failed: " + e.getMessage(), e);
        }
    }

    private static final class RoundTrip {
        final String name;
        final JsonNode json;
        final JavaType type;

        RoundTrip(String name, JsonNode json, JavaType type) {
            this.name = name;
            this.json = json;
            this.type = type;
        }
    }

    private static List<RoundTrip> roundTrips() {
        List<RoundTrip> out = new ArrayList<>();
        out.add(new RoundTrip("calendar_list_live", fixture("calendar_list_live.json"), Types.of(CalendarListResponse.class)));
        out.add(new RoundTrip("etf_quote_qqq_live", fixture("etf_quote_qqq_live.json"), Types.of(EtfQuote.class)));
        out.add(new RoundTrip("etf_quote_spy_live", fixture("etf_quote_spy_live.json"), Types.of(EtfQuote.class)));
        out.add(new RoundTrip("holders_history_live", fixture("holders_history_live.json"), Types.preview(HoldersHistory.class)));
        out.add(new RoundTrip("institutional_bonds", fixture("institutional_bonds.json"), Types.previewList(InstitutionalBondFlow.class)));
        out.add(new RoundTrip("institutional_options", fixture("institutional_options.json"), Types.previewList(InstitutionalOptionFlow.class)));
        out.add(new RoundTrip("metric_baselines", fixture("metric_baselines.json"), Types.of(MetricBaselines.class)));
        out.add(new RoundTrip("metric_baselines_empty", fixture("metric_baselines_empty.json"), Types.of(MetricBaselines.class)));
        out.add(new RoundTrip("metric_slices", fixture("metric_slices.json"), Types.list(MetricSlice.class)));
        out.add(new RoundTrip("options_history_live", fixture("options_history_live.json"), Types.preview(OptionsHistory.class)));
        out.add(new RoundTrip("options_intraday_history", fixture("options_intraday_history.json"), Types.preview(OptionsIntradayHistory.class)));
        out.add(new RoundTrip("options_overview_live", fixture("options_overview_live.json"), Types.preview(OptionsOverview.class)));
        out.add(new RoundTrip("options_summary_live", fixture("options_summary_live.json"), Types.preview(OptionsSummary.class)));
        out.add(new RoundTrip("sentiment_breadth", fixture("sentiment_breadth.json"), Types.of(SentimentBreadth.class)));
        out.add(new RoundTrip("sentiment_sectors", fixture("sentiment_sectors.json"), Types.of(SentimentSectors.class)));
        out.add(new RoundTrip("stock_graph_aapl_live", fixture("stock_graph_aapl_live.json"), Types.of(StockGraph.class)));
        JsonNode pe = fixture("fundamentals_pe.json");
        for (String key : List.of("quarterly", "weekly_free_key", "fund")) {
            out.add(new RoundTrip("fundamentals_pe." + key, pe.get(key), Types.of(FundamentalsPe.class)));
        }
        out.add(new RoundTrip("typed.storyDetail", json(STORY_DETAIL), Types.of(StoryDetail.class)));
        out.add(new RoundTrip("typed.historicalRevenue", json(HISTORICAL_REVENUE), Types.of(HistoricalRevenue.class)));
        out.add(new RoundTrip("typed.institutionDetail", json(INSTITUTION_DETAIL), Types.preview(InstitutionDetail.class)));
        out.add(new RoundTrip("typed.screenerRow", json(SCREENER_ROW), Types.of(ScreenerRow.class)));
        for (String name : List.of("news_entity_event_counts", "news_market_event_counts")) {
            out.add(new RoundTrip(name, fixture(name + ".json"), Types.preview(EventCounts.class)));
        }
        for (String name : List.of("news_entity_headline_scores", "news_market_headline_scores")) {
            out.add(new RoundTrip(name, fixture(name + ".json"), Types.preview(HeadlineScores.class)));
        }

        JsonNode additions = fixture("response_additions.json");
        for (String key : List.of("optionsAllowanceFull", "optionsAllowancePreview", "optionsAllowanceSample",
                "optionsDelisted", "optionsDelistedUnknownDate", "optionsListed")) {
            out.add(new RoundTrip("response_additions." + key, additions.get(key), Types.preview(OptionsSummary.class)));
        }
        for (String key : List.of("estimates", "estimatesLegacy")) {
            out.add(new RoundTrip("response_additions." + key, additions.get(key), Types.preview(AnalystEstimatesResponse.class)));
        }
        for (String key : List.of("earningsSummaries", "earningsSummariesEmpty", "earningsSummariesLegacy")) {
            out.add(new RoundTrip("response_additions." + key, additions.get(key), Types.of(EarningsSummariesResponse.class)));
        }
        out.add(new RoundTrip("response_additions.institutionDetail", additions.get("institutionDetail"), Types.preview(InstitutionDetail.class)));
        out.add(new RoundTrip("response_additions.stockGraph", additions.get("stockGraph"), Types.of(StockGraph.class)));
        for (String key : List.of("analystActions", "analystActionsPreview", "analystActionsLegacy")) {
            out.add(new RoundTrip("response_additions." + key, additions.get(key), Types.previewList(AnalystAction.class)));
        }

        JsonNode shareClasses = fixture("share_classes_live.json");
        for (String key : List.of("profileBrkA", "profileGoog", "profileAapl")) {
            out.add(new RoundTrip("share_classes." + key, shareClasses.get(key), Types.of(StockProfile.class)));
        }
        out.add(new RoundTrip("share_classes.detailedRows", shareClasses.get("detailedRows"), Types.list(StockDetail.class)));
        for (String key : List.of("estimatesBrkA", "estimatesLegacy")) {
            out.add(new RoundTrip("share_classes." + key, shareClasses.get(key), Types.preview(AnalystEstimatesResponse.class)));
        }
        for (String key : List.of("earningsSummariesBrkA", "earningsSummariesGoog", "earningsSummariesLegacy")) {
            out.add(new RoundTrip("share_classes." + key, shareClasses.get(key), Types.of(EarningsSummariesResponse.class)));
        }
        return out;
    }

    @TestFactory
    Stream<DynamicTest> everyFixtureRoundTripsWithoutLoss() {
        return roundTrips().stream().map(rt -> dynamicTest(rt.name, () -> {
            assertNotNull(rt.json, rt.name);
            Object decoded = decode(rt.json, rt.type);
            JsonNode back = MAPPER.valueToTree(decoded);
            List<String> diffs = new ArrayList<>();
            compare("$", rt.json, back, diffs);
            if (!diffs.isEmpty()) {
                fail(rt.name + " lost or changed values:\n  " + String.join("\n  ", diffs));
            }
        }));
    }

    /** Equality with null == absent and numbers compared by value. */
    static void compare(String path, JsonNode expected, JsonNode actual, List<String> diffs) {
        boolean expectedMissing = expected == null || expected.isNull() || expected.isMissingNode();
        boolean actualMissing = actual == null || actual.isNull() || actual.isMissingNode();
        if (expectedMissing || actualMissing) {
            if (expectedMissing != actualMissing) {
                diffs.add(path + ": expected " + expected + " but was " + actual);
            }
            return;
        }
        if (expected.isNumber() && actual.isNumber()) {
            if (expected.decimalValue().compareTo(actual.decimalValue()) != 0) {
                diffs.add(path + ": expected " + expected + " but was " + actual);
            }
            return;
        }
        if (expected.isObject() && actual.isObject()) {
            Iterator<Map.Entry<String, JsonNode>> it = expected.fields();
            while (it.hasNext()) {
                Map.Entry<String, JsonNode> e = it.next();
                compare(path + "." + e.getKey(), e.getValue(), actual.get(e.getKey()), diffs);
            }
            Iterator<String> names = actual.fieldNames();
            while (names.hasNext()) {
                String n = names.next();
                if (!expected.has(n)) {
                    compare(path + "." + n, null, actual.get(n), diffs);
                }
            }
            return;
        }
        if (expected.isArray() && actual.isArray()) {
            if (expected.size() != actual.size()) {
                diffs.add(path + ": expected " + expected.size() + " items but was " + actual.size());
                return;
            }
            for (int i = 0; i < expected.size(); i++) {
                compare(path + "[" + i + "]", expected.get(i), actual.get(i), diffs);
            }
            return;
        }
        if (!expected.equals(actual)) {
            diffs.add(path + ": expected " + expected + " but was " + actual);
        }
    }

    // ── Typed spot checks ────────────────────────────────────────

    @Test
    void etfQuote() {
        EtfQuote spy = decode(fixture("etf_quote_spy_live.json"), Types.of(EtfQuote.class));
        assertEquals("SPY", spy.getTicker());
        assertEquals(762.63, spy.getCurrentPrice());
        assertEquals(0.0009, spy.getExpenseRatio());
        assertEquals(818687280000.0, spy.getAum());
        assertNotNull(spy.getTimestamp());
    }

    @Test
    void holdersHistoryEnvelope() {
        PreviewResponse<HoldersHistory> r = decode(fixture("holders_history_live.json"), Types.preview(HoldersHistory.class));
        assertNotNull(r.getIsPreview());
        assertEquals("CRM", r.getData().getTicker());
        HoldersHistoryQuarter q = r.getData().getQuarters().get(0);
        assertEquals("2026-09-30", q.getReportDate());
        assertEquals(767, q.getHolderCount());
        assertEquals(2.57, q.getInstitutionalOwnershipPct());
        assertTrue(q.getPending());
    }

    @Test
    void institutionDetailComesBackTypedThroughTheClient() throws Exception {
        TestClients.Wired w = TestClients.wired();
        JsonNode recorded = fixture("response_additions.json").get("institutionDetail");
        w.transport.respond(200, MAPPER.writeValueAsString(recorded));
        PreviewResponse<InstitutionDetail> detail =
                w.client.institutional().getInstitutionDetail("Berkshire-Hathaway");
        assertEquals(Boolean.FALSE, detail.getIsPreview());
        assertEquals("Berkshire Hathaway", detail.getData().getDisplayName());
        assertEquals("AAPL", detail.getData().getHoldings().get(0).getTicker());
        assertEquals("/api/v1/institutional/institution/Berkshire-Hathaway",
                w.transport.last().getUri().getPath());
    }

    @Test
    void institutionalBondsAndOptions() {
        PreviewResponse<List<InstitutionalBondFlow>> bonds =
                decode(fixture("institutional_bonds.json"), Types.previewList(InstitutionalBondFlow.class));
        assertEquals("EXMP", bonds.getData().get(0).getBaseTicker());
        assertEquals(24, bonds.getData().get(0).getPositionCount());
        PreviewResponse<List<InstitutionalOptionFlow>> options =
                decode(fixture("institutional_options.json"), Types.previewList(InstitutionalOptionFlow.class));
        assertEquals(2400000000.0, options.getData().get(0).getCallValue());
        assertEquals(156, options.getData().get(0).getCallPositions());
    }

    @Test
    void optionsSummaryAndOverview() {
        PreviewResponse<OptionsSummary> summary =
                decode(fixture("options_summary_live.json"), Types.preview(OptionsSummary.class));
        assertEquals("2026-09-29", summary.getData().getAsOf());
        assertEquals(25, summary.getData().getLargePrintCount());
        assertNotNull(summary.getData().getLatest());
        assertNotNull(summary.getData().getOiWalls());

        PreviewResponse<OptionsOverview> overview =
                decode(fixture("options_overview_live.json"), Types.preview(OptionsOverview.class));
        assertEquals(1790765542L, overview.getData().getBuiltAt());
        assertEquals(1039, overview.getData().getCoverageCount());
        assertFalse(overview.getData().getRows().isEmpty());
    }

    @Test
    void optionsIntradayHistory() {
        PreviewResponse<OptionsIntradayHistory> r =
                decode(fixture("options_intraday_history.json"), Types.preview(OptionsIntradayHistory.class));
        assertEquals("NVDA", r.getData().getTicker());
        assertEquals(15, r.getData().getDelayMinutes());
        assertEquals(4, r.getData().getCycles());
    }

    @Test
    void dossierAllowanceAndPreviewEnvelope() {
        JsonNode additions = fixture("response_additions.json");
        PreviewResponse<OptionsSummary> preview =
                decode(additions.get("optionsAllowancePreview"), Types.preview(OptionsSummary.class));
        assertTrue(preview.getIsPreview());
        assertEquals("PRO_REQUIRED", preview.getPreviewReason());
        assertEquals("PRO", preview.getUpgrade().getPlan());
        assertEquals(10, preview.getDossierAllowance().getLimit());
        assertEquals(0, preview.getDossierAllowance().getRemaining());
        assertEquals(1793505600L, preview.getDossierAllowance().getResetsAt());
        // The headline preview's readings arrive flat on the payload.
        assertEquals(45.0, preview.getData().getIvRank1y());
        assertEquals(150.0, preview.getData().getMaxPain());

        PreviewResponse<OptionsSummary> delisted =
                decode(additions.get("optionsDelisted"), Types.preview(OptionsSummary.class));
        assertEquals("DELISTED", delisted.getData().getListingStatus());
        PreviewResponse<OptionsSummary> listed =
                decode(additions.get("optionsListed"), Types.preview(OptionsSummary.class));
        assertNull(listed.getData().getListingStatus());
    }

    @Test
    void sentimentRollups() {
        SentimentBreadth breadth = decode(fixture("sentiment_breadth.json"), Types.of(SentimentBreadth.class));
        assertEquals(500, breadth.getLatest().getCoveredStocks());
        assertEquals(60.0, breadth.getLatest().getBullishPct());
        SentimentSectors sectors = decode(fixture("sentiment_sectors.json"), Types.of(SentimentSectors.class));
        assertEquals("Energy", sectors.getSectors().get(0).getSector());
        assertEquals("Hotter than market", sectors.getSectors().get(0).getConsensusLabel());
        assertEquals(1400, sectors.getSectors().get(0).getBullMentions());

        SentimentSectorRow energy = sectors.getSectors().get(0);
        List<String> shifts = new ArrayList<>();
        for (SentimentSectorScoreShift shift : energy.getScoreShifts()) {
            shifts.add(shift.getTicker() + ":" + shift.getCategory());
        }
        assertEquals(List.of("EXMP:improving", "ENRG:improving", "SMPL:deteriorating", "OILX:deteriorating"), shifts);
        SentimentSectorScoreShift top = energy.getScoreShifts().get(0);
        assertEquals(4.1, top.getScore30d());
        assertEquals("Neutral", top.getScore30dLabel());
        assertEquals(41.1, top.getScore7d());
        assertEquals("Strong Bullish", top.getScore7dLabel());
        assertEquals(37.0, top.getScoreChange7d());
        assertEquals(628, top.getMentions7d());
        List<String> mentioned = new ArrayList<>();
        for (SentimentSectorMostMentioned m : energy.getMostMentioned()) {
            mentioned.add(m.getTicker());
        }
        assertEquals(List.of("EXMP", "SMPL", "NRGY"), mentioned);
        assertEquals(0.157, energy.getMostMentioned().get(0).getMentionShare());
    }

    // ── Responses that used to come back as JSON trees ───────────

    static JsonNode json(String text) {
        try {
            return MAPPER.readTree(text);
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    static final String STORY_DETAIL = "{\"id\":\"c1\",\"createdAt\":1764000000000,\"lastUpdatedAt\":null,"
            + "\"title\":\"Example story\",\"summarizedContent\":\"Summary\",\"narrativeBody\":\"Body [doc1]\","
            + "\"bullishView\":\"\",\"bearishView\":\"Risk\",\"citationLinks\":{\"doc1\":\"https://example.com/a\"},"
            + "\"aspectPerspectives\":[{\"aspectName\":\"Guidance\",\"aspectType\":\"PRIMARY\","
            + "\"bullishView\":{\"hook\":\"h\",\"risksOrCatalysts\":[\"c\"],\"conclusion\":\"k\",\"confidence\":0.7},"
            + "\"bearishView\":{\"hook\":\"\",\"risksOrCatalysts\":[],\"conclusion\":\"\",\"confidence\":0}}],"
            + "\"averageSentiment\":0.25,\"momentumScore\":null,\"aiConfidence\":0.8,\"clusterSize\":4,"
            + "\"sourcesList\":[\"NEWS\"],\"primaryCategory\":null,\"primaryEventType\":\"EARNINGS\","
            + "\"eventTypes\":[{\"type\":\"EARNINGS\",\"share\":0.6}],\"publishersList\":[\"Example Wire\"],"
            + "\"primaryPublisher\":null,\"topPublishers\":[],\"tickers\":[\"EXMP\"],"
            + "\"displayTickers\":[\"Example Inc (EXMP)\"],\"primaryEntityNames\":[\"Example Inc\"],"
            + "\"relatedEntities\":[{\"entityId\":\"e1\",\"name\":\"Example\",\"ticker\":null,\"type\":\"PERSON\","
            + "\"isPrimary\":false,\"frequency\":null}],\"archived\":false,\"totalDocuments\":4,"
            + "\"storySource\":\"AI\",\"isLive\":false,"
            + "\"timeline\":[{\"publishedAt\":1764000000000,\"updateType\":\"INITIAL\",\"content\":\"First\"}]}";

    static final String HISTORICAL_REVENUE = "{\"ticker\":\"AAPL\",\"timeframe\":\"quarterly\",\"count\":1,"
            + "\"reason\":null,\"dataSource\":\"\",\"dataPoints\":[{\"fiscalPeriod\":\"Q4\",\"fiscalYear\":\"2026\","
            + "\"endDate\":\"2026-09-26\",\"filingDate\":\"2026-10-30\",\"revenue\":1000,\"grossProfit\":400,"
            + "\"operatingIncome\":300,\"netIncome\":250,\"eps\":1.5,\"reportedCurrency\":\"USD\"}]}";

    static final String INSTITUTION_DETAIL = "{\"isPreview\":false,\"previewReason\":null,\"data\":{"
            + "\"filerCik\":\"0000000001\",\"displayName\":\"Example Capital\",\"positionsHeld\":2,"
            + "\"holdings\":[{\"ticker\":\"AAA\",\"valueUsd\":100,\"portfolioWeight\":60}],"
            + "\"optionPositions\":[{\"ticker\":\"BBB\",\"companyName\":\"Bbb Corp\",\"putCall\":\"PUT\","
            + "\"valueUsd\":50,\"shares\":10,\"changeType\":\"NEW\"}],"
            + "\"successor\":{\"filerCik\":\"0000000002\",\"displayName\":\"Example Holdings\","
            + "\"urlSlug\":\"Example-Holdings\"},"
            + "\"predecessors\":[{\"filerCik\":\"0000000003\",\"displayName\":\"Old Example\",\"urlSlug\":null}]}}";

    static final String SCREENER_ROW = "{\"ticker\":\"EXMP\",\"mentionVelocity\":1.5,\"mentionsLast3D\":30,"
            + "\"mentionsPrior3D\":20}";

    @Test
    void storyDetailComesBackTypedThroughTheClient() {
        TestClients.Wired w = TestClients.wired();
        w.transport.respond(200, STORY_DETAIL);
        StoryDetail story = w.client.documents().getStoryDetail("c1");
        assertEquals("Example story", story.getTitle());
        assertEquals(1764000000000L, story.getCreatedAt());
        assertNull(story.getLastUpdatedAt());
        assertEquals("https://example.com/a", story.getCitationLinks().get("doc1"));
        assertEquals("h", story.getAspectPerspectives().get(0).getBullishView().getHook());
        assertEquals(List.of("c"), story.getAspectPerspectives().get(0).getBullishView().getRisksOrCatalysts());
        assertEquals(0.6, story.getEventTypes().get(0).getShare());
        assertEquals("EARNINGS", story.getPrimaryEventType());
        assertNull(story.getRelatedEntities().get(0).getTicker());
        assertEquals(Boolean.FALSE, story.getRelatedEntities().get(0).getIsPrimary());
        assertNull(story.getRelatedEntities().get(0).getFrequency());
        assertNull(story.getPrimaryCategory());
        assertNull(story.getPrimaryPublisher());
        assertEquals("", story.getBullishView());
        assertEquals("AI", story.getStorySource());
        assertEquals(Boolean.FALSE, story.getIsLive());
        assertEquals(1764000000000L, story.getTimeline().get(0).getPublishedAt());
        assertEquals("/api/v1/documents/stories/c1", w.transport.last().getUri().getPath());
    }

    @Test
    void historicalRevenueComesBackTyped() {
        TestClients.Wired w = TestClients.wired();
        w.transport.respond(200, HISTORICAL_REVENUE);
        HistoricalRevenue series = w.client.stocks().getHistoricalRevenue("AAPL");
        HistoricalRevenuePoint point = series.getDataPoints().get(0);
        assertEquals(1, series.getCount());
        assertEquals(1000.0, point.getRevenue());
        assertEquals(1.5, point.getEps());
        assertEquals("2026-09-26", point.getEndDate());
        assertEquals("USD", point.getReportedCurrency());
        assertNull(series.getReason());
        assertEquals("", series.getAdditionalProperty("dataSource"));
        assertEquals("ticker=AAPL", w.transport.last().getUri().getRawQuery());
    }

    @Test
    void institutionDetailTypesItsSuccessorPredecessorsAndOptionLegs() {
        TestClients.Wired w = TestClients.wired();
        w.transport.respond(200, INSTITUTION_DETAIL);
        PreviewResponse<InstitutionDetail> result =
                w.client.institutional().getInstitutionDetail("Example-Capital");
        InstitutionDetail d = result.getData();
        assertEquals(Boolean.FALSE, result.getIsPreview());
        assertEquals(2, d.getPositionsHeld());
        assertEquals("AAA", d.getHoldings().get(0).getTicker());
        InstitutionOptionPosition leg = d.getOptionPositions().get(0);
        assertEquals("PUT", leg.getPutCall());
        assertEquals(50.0, leg.getValueUsd());
        assertEquals(10.0, leg.getShares());
        assertEquals("NEW", leg.getChangeType());
        assertEquals("Example-Holdings", d.getSuccessor().getUrlSlug());
        assertEquals("Old Example", d.getPredecessors().get(0).getDisplayName());
        assertNull(d.getPredecessors().get(0).getUrlSlug());
    }

    @Test
    void screenerRowsCarryTheThreeDayMentionCounts() {
        ScreenerRow row = decode(json(SCREENER_ROW), Types.of(ScreenerRow.class));
        assertEquals(30, row.getMentionsLast3D());
        assertEquals(20, row.getMentionsPrior3D());
        ScreenerRow older = decode(json("{\"ticker\":\"EXMP\"}"), Types.of(ScreenerRow.class));
        assertNull(older.getMentionsLast3D());
    }

    @Test
    void fundamentalsPeThroughTheClient() throws Exception {
        JsonNode fixtures = fixture("fundamentals_pe.json");
        TestClients.Wired w = TestClients.wired();
        w.transport.respond(200, MAPPER.writeValueAsString(fixtures.get("quarterly")));
        FundamentalsPe pe = w.client.stocks().getFundamentalsPe("EXMP");
        assertEquals("ticker=EXMP", w.transport.last().getUri().getRawQuery());
        assertEquals(30.0, pe.getTrailing().getPeRatio());
        assertEquals(1770150600000L, pe.getTrailing().getPriceAsOf());
        assertEquals(Boolean.TRUE, pe.getTrailing().getQ4Derived());
        assertEquals(7.8, pe.getForward().getFy1().getEstimateMean());
        assertEquals("2025-09-27", pe.getHistory().getPoints().get(0).getPeriodEndDate());
        assertNull(pe.getHistory().getPoints().get(1).getFilingDate());

        w.transport.respond(200, MAPPER.writeValueAsString(fixtures.get("weekly_free_key")));
        FundamentalsPe free = w.client.stocks().getFundamentalsPe("EXMPL");
        assertNull(free.getForward().getFy1());
        assertNull(free.getForward().getFy2());
        assertEquals(Boolean.TRUE, free.getTrailing().getNotMeaningful());
        assertNull(free.getTrailing().getPeRatio());
        assertNull(free.getHistory().getRange());
        for (FundamentalsPePoint point : free.getHistory().getPoints()) {
            assertNull(point.getFiscalYear());
            assertNull(point.getFiscalPeriod());
            assertNull(point.getPeriodEndDate());
            assertNull(point.getFilingDate());
            assertNull(point.getQ4Derived());
        }

        w.transport.respond(200, MAPPER.writeValueAsString(fixtures.get("fund")));
        FundamentalsPe fund = w.client.stocks().getFundamentalsPe("EXMPF");
        assertEquals("NO_STATEMENTS", fund.getTrailing().getUnavailableReason());
        assertEquals("NO_ESTIMATES", fund.getForward().getUnavailableReason());
        assertTrue(fund.getHistory().getPoints().isEmpty());
        assertNull(fund.getHistory().getFirstDate());
    }

    @Test
    void stockGraph() {
        StockGraph g = decode(fixture("stock_graph_aapl_live.json"), Types.of(StockGraph.class));
        assertEquals("AAPL", g.getTicker());
        assertEquals("Apple-Inc", g.getRoot());
        assertEquals(1, g.getDepth());
        assertEquals(75, g.getCap());
        assertFalse(g.getNodes().isEmpty());
        assertFalse(g.getEdges().isEmpty());
    }

    @Test
    void metricBaselinesDecodeEveryDeclaredField() {
        MetricBaselines b = decode(fixture("metric_baselines.json"), Types.of(MetricBaselines.class));
        assertEquals("sentiment", b.getMetricType());
        assertEquals(List.of("HISTORICAL_WEEKLY", "PEER_WEEKLY"), b.getAvailableBaselines());
        assertEquals("HISTORICAL_WEEKLY", b.getDefaultBaseline());
        assertEquals(Boolean.TRUE, b.getShowByDefault());
        MetricBaseline hist = b.getBaselines().get("HISTORICAL_WEEKLY");
        MetricBaseline peer = b.getBaselines().get("PEER_WEEKLY");
        assertEquals("HISTORICAL_WEEKLY", hist.getBaselineType());
        assertNull(hist.getPeerGroup());
        assertEquals("peers", peer.getPeerGroup());
        assertEquals("PEER_WEEKLY", peer.getBaselineType());
        assertNotNull(peer.getMetricType());
        assertEquals(1796924572547L, peer.getLastUpdated());
        // ttlDays is sent but left undeclared on purpose, as in the Python and Node SDKs.
        assertTrue(hist.getAdditionalProperties().containsKey("ttlDays"));
        MetricBaselineWeek week = hist.getWeeklyData().get(0);
        assertEquals("2026-W49", week.getWeekOf());
        assertNotNull(week.getAverageValue());
        assertNotNull(week.getDataPoints());
        assertNotNull(week.getWeekStartTimestamp());
        MetricBaselineDay day = week.getDailyData().get(0);
        assertEquals("SATURDAY", day.getDayOfWeek());
        assertEquals(0.3524205756337426, day.getBaselineValue());
        assertEquals(33, day.getDataPoints());
        assertEquals(Boolean.TRUE, day.getHasReliableData());
        // dayName repeats dayOfWeek and is left undeclared on purpose, as in the Python and Node SDKs.
        assertTrue(day.getAdditionalProperties().containsKey("dayName"));
    }

    @Test
    void metricBaselinesEmptyAndMeanBySource() {
        MetricBaselines empty = decode(fixture("metric_baselines_empty.json"), Types.of(MetricBaselines.class));
        assertTrue(empty.getBaselines().isEmpty());
        assertTrue(empty.getAvailableBaselines().isEmpty());
        Map<String, Double> mean = decode(fixture("metric_mean_by_source.json"), Types.map(Double.class));
        assertEquals(6, mean.size());
        assertEquals(0.2928704629117996, mean.get("News"));
        assertEquals(-0.2968253968253968, mean.get("Hacker News"));
    }

    @Test
    void metricSlicesAndCalendarList() {
        List<MetricSlice> slices = decode(fixture("metric_slices.json"), Types.list(MetricSlice.class));
        assertEquals("mentions", slices.get(0).getMetricType());
        assertEquals("source", slices.get(0).getDimension());
        CalendarListResponse calendars = decode(fixture("calendar_list_live.json"), Types.of(CalendarListResponse.class));
        assertEquals("/api/v1/calendar/earnings", calendars.getCalendars().get(0).getPath());
    }

    @Test
    void eventCountsThroughTheClient() {
        for (String name : List.of("news_entity_event_counts", "news_market_event_counts")) {
            JsonNode body = fixture(name + ".json");
            TestClients.Wired w = TestClients.wired(0);
            w.transport.respond(200, body.toString());
            PreviewResponse<EventCounts> r = name.contains("market")
                    ? w.client.newsSignals().getMarketEventCounts()
                    : w.client.newsSignals().getEventCounts("NVDA");
            assertFalse(r.getIsPreview(), name);
            assertNull(r.getPreviewReason(), name);
            EventCounts d = r.getData();
            assertEquals(body.at("/data/entity").asText(), d.getEntity());
            assertEquals("2026-11-21", d.getFrom());
            assertEquals("2026-11-23", d.getTo());
            assertEquals("2026-11-23", d.getAsOf());
            assertEquals("America/New_York", d.getTimezone());
            assertNull(d.getCoverageStart());
            assertEquals(7, d.getCategories().size());
            assertEquals("DEALS", d.getCategories().get(3).getKey());
            assertEquals(List.of("MA", "DEAL", "FINANCING"), d.getCategories().get(3).getEventTypes());
            assertEquals(2, d.getDays().size());
            for (EventCountsDay day : d.getDays()) {
                // Every category key is present, in display order, and they add up to withEvent.
                List<String> keys = new ArrayList<>(day.getCategories().keySet());
                List<String> order = new ArrayList<>();
                d.getCategories().forEach(c -> order.add(c.getKey()));
                assertEquals(order, keys, name + " " + day.getDate());
                int sum = day.getCategories().values().stream().mapToInt(Integer::intValue).sum();
                assertEquals(day.getWithEvent(), sum, name + " " + day.getDate());
                assertEquals(day.getClassified() - day.getNoEvent(), (int) day.getWithEvent());
            }
        }
    }

    @Test
    void headlineScoresThroughTheClient() {
        for (String name : List.of("news_entity_headline_scores", "news_market_headline_scores")) {
            JsonNode body = fixture(name + ".json");
            TestClients.Wired w = TestClients.wired(0);
            w.transport.respond(200, body.toString());
            PreviewResponse<HeadlineScores> r = name.contains("market")
                    ? w.client.newsSignals().getMarketHeadlineScores()
                    : w.client.newsSignals().getHeadlineScores("NVDA");
            HeadlineScores d = r.getData();
            assertEquals(body.at("/data/entity").asText(), d.getEntity());
            assertEquals(3, d.getScores().size());
            HeadlineScore resolution = d.getScores().get(2);
            assertEquals("RESOLUTION", resolution.getKey());
            assertEquals(70.0, resolution.getStrongFrom());
            assertEquals("agreed with conditions or final", resolution.getStrongLabel());
            assertFalse(resolution.getLevels().get(0).getStrong());
            assertEquals(40.0, resolution.getLevels().get(0).getFrom());
            assertEquals(70.0, resolution.getLevels().get(0).getTo());
            assertNull(resolution.getLevels().get(2).getTo(), "the top level has no upper bound");
            for (HeadlineScoresDay day : d.getDays()) {
                assertTrue(day.getRated() <= day.getHeadlines());
                for (HeadlineScore score : d.getScores()) {
                    HeadlineScoreCounts counts = day.getScores().get(score.getKey());
                    assertNotNull(counts, name + " " + day.getDate() + " " + score.getKey());
                    assertEquals(score.getLevels().size(), counts.getLevels().size());
                    int strong = 0;
                    for (int i = 0; i < counts.getLevels().size(); i++) {
                        if (score.getLevels().get(i).getStrong()) {
                            strong += counts.getLevels().get(i);
                        }
                    }
                    assertEquals(counts.getStrong(), strong, name + " " + day.getDate() + " " + score.getKey());
                }
            }
        }
    }

    @Test
    void newsSignalsFreePreview() {
        ObjectNode body = (ObjectNode) fixture("news_entity_event_counts.json").deepCopy();
        body.put("isPreview", true).put("previewReason", "PRO_REQUIRED");
        body.putObject("upgrade").put("plan", "PRO").put("message", "Upgrade for any window up to 366 days")
                .put("url", "https://sentisense.ai/pricing");
        TestClients.Wired w = TestClients.wired(0);
        w.transport.respond(200, body.toString());
        PreviewResponse<EventCounts> r =
                w.client.newsSignals().getEventCounts("NVDA", new NewsSignalsOptions().days(90));
        assertTrue(r.getIsPreview());
        assertEquals("PRO_REQUIRED", r.getPreviewReason());
        assertEquals("PRO", r.getUpgrade().getPlan());
        assertEquals(2, r.getData().getDays().size(), "the payload keeps the same shape");
        assertEquals("days=90", w.transport.last().getUri().getRawQuery());
    }

    @Test
    void shareClassesAndEstimates() {
        JsonNode sc = fixture("share_classes_live.json");
        StockProfile brkA = decode(sc.get("profileBrkA"), Types.of(StockProfile.class));
        assertEquals("BRK.A", brkA.getTicker());
        assertEquals("BRK.B", brkA.getShareClasses().get(0).getTicker());
        assertTrue(brkA.getShareClasses().get(0).getPrimary());
        PreviewResponse<AnalystEstimatesResponse> est =
                decode(sc.get("estimatesBrkA"), Types.preview(AnalystEstimatesResponse.class));
        assertEquals("BRK.B", est.getData().getTicker());
        AnalystEstimate first = est.getData().getEstimates().get(0);
        assertEquals("CURRENT_QUARTER", first.getPeriodType());
        assertEquals(5.8842, first.getEstimateMean());
        assertEquals(2, first.getNumberOfAnalysts());
        EarningsSummariesResponse goog = decode(sc.get("earningsSummariesGoog"), Types.of(EarningsSummariesResponse.class));
        assertEquals("GOOGL", goog.getTicker());
        assertNotNull(goog.getData());
    }

    @Test
    void analystActionsCarryPriceTargets() {
        PreviewResponse<List<AnalystAction>> r =
                decode(fixture("response_additions.json").get("analystActions"), Types.previewList(AnalystAction.class));
        AnalystAction a = r.getData().get(0);
        assertEquals("NVDA", a.getTicker());
        assertEquals("REITERATE", a.getActionType());
        assertEquals(210.0, a.getPriceTarget());
        assertNull(a.getPriorPriceTarget());
    }

    /**
     * Fields the API never sends have no getter, so no caller reads a value that is always null.
     * Should one arrive anyway, it stays readable as an additional property.
     */
    @Test
    void fieldsTheApiNeverSendsAreNotTyped() {
        Object[][] cases = {
            {Entity.class, "entityId", "getEntityId"},
            {Entity.class, "name", "getName"},
            {StockEntity.class, "entityId", "getEntityId"},
            {StockEntity.class, "name", "getName"},
            {SimilarStock.class, "kbEntityId", "getKbEntityId"},
            {Fundamentals.class, "timeframe", "getTimeframe"},
        };
        for (Object[] c : cases) {
            Class<?> type = (Class<?>) c[0];
            String key = (String) c[1];
            String getter = (String) c[2];
            for (java.lang.reflect.Method m : type.getMethods()) {
                assertFalse(m.getName().equals(getter), type.getSimpleName() + "." + getter + " is back");
            }
            ApiObject decoded = (ApiObject) decode(MAPPER.createObjectNode().put(key, "sent anyway"), Types.of(type));
            assertEquals("sent anyway", decoded.getAdditionalProperty(key), type.getSimpleName() + "." + key);
        }
    }

    @Test
    void unknownFieldsNeverFailAndStayReadable() {
        JsonNode node = MAPPER.createObjectNode()
                .put("ticker", "AAPL")
                .put("currentPrice", 1.5)
                .put("brandNewField", "hello")
                .set("nested", MAPPER.createObjectNode().put("x", 1));
        StockQuote quote = decode(node, Types.of(StockQuote.class));
        assertEquals("AAPL", quote.getTicker());
        assertEquals("hello", quote.getAdditionalProperty("brandNewField"));
        assertEquals(Map.of("x", 1), quote.getAdditionalProperties().get("nested"));
        assertTrue(quote.toString().contains("brandNewField"));
    }
}
