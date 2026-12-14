package ai.sentisense;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ai.sentisense.http.TransportRequest;
import ai.sentisense.models.ChartData;
import ai.sentisense.models.StockQuote;
import ai.sentisense.params.GetChartOptions;
import java.io.IOException;
import java.net.ConnectException;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ClientBehaviourTest {
    private static final String QUOTE = "{\"ticker\":\"AAPL\",\"currentPrice\":190.5}";

    @Nested
    class Construction {
        @Test
        void sendsKeyAcceptAndUserAgentHeaders() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(200, QUOTE);
            StockQuote quote = w.client.stocks().getQuote("AAPL");
            assertEquals("AAPL", quote.getTicker());
            TransportRequest r = w.transport.last();
            assertEquals("GET", r.getMethod());
            assertEquals(TestClients.KEY, r.getHeader("X-SentiSense-API-Key"));
            assertEquals("application/json", r.getHeader("Accept"));
            assertEquals("sentisense-java/" + Version.VERSION, r.getHeader("User-Agent"));
            assertEquals(Duration.ofSeconds(30), r.getTimeout());
            assertEquals("https://app.sentisense.ai/api/v1/stocks/AAPL/quote", r.getUri().toString());
        }

        @Test
        void userAgentHasTheShapeTheServerRecognizes() {
            // The server's client telemetry matches sentisense-(python|node|go|java|...)/<version>.
            Pattern sdkUa = Pattern.compile("^sentisense-java/\\d+\\.\\d+\\.\\d+$");
            assertTrue(sdkUa.matcher(SentiSense.userAgent(null)).matches());
            assertEquals("sentisense-java/0.2.0", SentiSense.userAgent(null));
        }

        @Test
        void appendsTheUserAgentSuffix() {
            assertEquals("sentisense-java/0.2.0 my-bot/1.4", SentiSense.userAgent("my-bot/1.4"));
            assertEquals("sentisense-java/0.2.0", SentiSense.userAgent("   "));
            assertEquals("sentisense-java/0.2.0 a b", SentiSense.userAgent("a\r\nb\n"));
            SentiSense client = SentiSense.builder().apiKey("k").userAgentSuffix("agent/desk")
                    .transport(new FakeTransport()).build();
            assertEquals("sentisense-java/0.2.0 agent/desk", client.getUserAgent());
        }

        @Test
        void appendsTheSuffixOnPostsToo() {
            FakeTransport t = new FakeTransport().respond(200, "{\"results\":[],\"matched\":0,\"limit\":100}");
            SentiSense client = SentiSense.builder().apiKey("k").userAgentSuffix("my-bot/2")
                    .transport(t).build();
            client.screener().run(new ai.sentisense.params.ScreenerExecuteOptions(
                    new ai.sentisense.models.ScreenerPlan()));
            assertEquals("sentisense-java/0.2.0 my-bot/2", t.last().getHeader("User-Agent"));
            assertEquals("application/json", t.last().getHeader("Content-Type"));
        }

        @Test
        void usesACustomBaseUrlAndTimeout() {
            FakeTransport t = new FakeTransport().respond(200, QUOTE);
            SentiSense client = SentiSense.builder().apiKey("k").baseUrl("http://localhost:8080/")
                    .timeout(Duration.ofSeconds(5)).transport(t).build();
            client.stocks().getQuote("AAPL");
            assertEquals("http://localhost:8080/api/v1/stocks/AAPL/quote", t.last().getUri().toString());
            assertEquals(Duration.ofSeconds(5), t.last().getTimeout());
        }

        @Test
        void missingKeyFailsFastBeforeAnyRequest() {
            FakeTransport t = new FakeTransport();
            AuthenticationException e = assertThrows(AuthenticationException.class,
                    () -> SentiSense.builder().env(name -> null).transport(t).build());
            assertTrue(e.getMessage().contains("SENTISENSE_API_KEY"));
            assertTrue(e.getMessage().contains("https://app.sentisense.ai/get-api-key"));
            assertNull(e.getStatus());
            assertTrue(t.requests.isEmpty());
            assertThrows(AuthenticationException.class,
                    () -> SentiSense.builder().apiKey("   ").env(name -> "").transport(t).build());
        }

        @Test
        void readsTheKeyFromTheEnvironment() {
            FakeTransport t = new FakeTransport().respond(200, QUOTE);
            SentiSense client = SentiSense.builder()
                    .env(name -> name.equals("SENTISENSE_API_KEY") ? "  env-key \n" : null)
                    .transport(t).build();
            client.stocks().getQuote("AAPL");
            assertEquals("env-key", t.last().getHeader("X-SentiSense-API-Key"));
        }

        @Test
        void aKeyThatCannotBeAHeaderFailsWithoutEchoingTheKey() {
            List<String> malformed = List.of(
                    "ss_live_SECRETHALF\nOTHERHALF",
                    "ss_live_SECRETHALF\rOTHERHALF",
                    "ss_live_SECRETHALF OTHERHALF",
                    "ss_live_SECRETHALF\tOTHERHALF",
                    "ss_live_SECRETHALF\u0000OTHERHALF",
                    "ss_live_SECRETHALFéOTHERHALF");
            for (String key : malformed) {
                FakeTransport t = new FakeTransport();
                AuthenticationException explicit = assertThrows(AuthenticationException.class,
                        () -> SentiSense.builder().apiKey(key).env(name -> null).transport(t).build());
                AuthenticationException fromEnv = assertThrows(AuthenticationException.class,
                        () -> SentiSense.builder().env(name -> key).transport(t).build());
                for (AuthenticationException e : List.of(explicit, fromEnv)) {
                    assertFalse(e.getMessage().contains("SECRETHALF"), e.getMessage());
                    assertFalse(e.getMessage().contains("OTHERHALF"), e.getMessage());
                    assertNull(e.getCause());
                    assertNull(e.getStatus());
                }
                assertTrue(t.requests.isEmpty());
            }
        }

        @Test
        void prefersAnExplicitKeyAndTreatsABlankOneAsOmitted() {
            assertEquals("explicit", SentiSense.resolveApiKey("explicit", name -> "env"));
            assertEquals("env", SentiSense.resolveApiKey("", name -> "env"));
            assertEquals("env", SentiSense.resolveApiKey(null, name -> "env"));
            assertNull(SentiSense.resolveApiKey(null, name -> {
                throw new SecurityException("no env");
            }));
        }

        @Test
        void rejectsNegativeRetriesAndNonPositiveTimeouts() {
            assertThrows(IllegalArgumentException.class, () -> SentiSense.builder().maxRetries(-1));
            assertThrows(IllegalArgumentException.class, () -> SentiSense.builder().timeout(Duration.ZERO));
        }
    }

    @Nested
    class RequestPaths {
        @Test
        void encodesPathSegmentsLikeEncodeUriComponent() {
            TestClients.Wired w = TestClients.wired();
            w.transport.always(200, "{}");
            w.client.stocks().getQuote("BRK/B x");
            assertEquals("/api/v1/stocks/BRK%2FB%20x/quote", w.transport.last().getUri().getRawPath());
            w.client.analyst().profile("jane-doe.(x)!*~'");
            assertEquals("/api/v1/analyst/people/jane-doe.(x)!*~'", w.transport.last().getUri().getRawPath());
            w.client.stocks().getQuote("é?#&");
            assertEquals("/api/v1/stocks/%C3%A9%3F%23%26/quote", w.transport.last().getUri().getRawPath());
        }

        @Test
        void anIdCannotClimbOutOfApi() {
            TestClients.Wired w = TestClients.wired();
            w.transport.always(200, "{}");
            // The id is encoded into one segment, so it never resolves outside /api/.
            w.client.trackers().get("../../../admin", null);
            assertEquals("/api/v1/trackers/..%2F..%2F..%2Fadmin", w.transport.last().getUri().getRawPath());
        }

        @Test
        void refusesPathsOutsideApi() {
            TestClients.Wired w = TestClients.wired();
            HttpCore core = coreOf(w.client);
            assertThrows(SentiSenseException.class, () -> core.buildUri("/admin", null));
            assertThrows(SentiSenseException.class, () -> core.buildUri("https://evil.example/api/x", null));
            assertThrows(SentiSenseException.class, () -> core.buildUri("/api/v1/../../x", null));
            SentiSenseException e = assertThrows(SentiSenseException.class,
                    () -> core.buildUri("/x" + "a".repeat(500), null));
            assertTrue(e.getMessage().length() < 160, e.getMessage());
            assertEquals("https://app.sentisense.ai/api/v1/x", core.buildUri("/api/v1/x", null).toString());
        }

        @Test
        void dotSegmentsInPathParamsAreRefusedBeforeTheRequest() {
            TestClients.Wired w = TestClients.wired();
            w.transport.always(200, "[]");
            SentiSenseException e = assertThrows(SentiSenseException.class, () -> w.client.indexes().get(".."));
            assertEquals("invalid_argument", e.getCode());
            assertNull(e.getStatus());
            assertEquals("invalid_argument",
                    assertThrows(SentiSenseException.class, () -> w.client.stocks().getQuote("  ")).getCode());
            assertTrue(w.transport.requests.isEmpty());
        }

        @Test
        void meanByAndBaselinesRefuseBadPathArgumentsBeforeTheRequest() {
            TestClients.Wired w = TestClients.wired();
            w.transport.always(200, "{}");
            for (String bad : new String[] {"", "..", "."}) {
                assertTrue(assertThrows(SentiSenseException.class,
                        () -> w.client.entityMetrics().getMeanBy(bad, "sentiment", "source")).getMessage().startsWith("entityMetrics."));
                assertTrue(assertThrows(SentiSenseException.class,
                        () -> w.client.entityMetrics().getMeanBy("AAPL", bad, "source")).getMessage().startsWith("entityMetrics."));
                assertTrue(assertThrows(SentiSenseException.class,
                        () -> w.client.entityMetrics().getMeanBy("AAPL", "sentiment", bad, null)).getMessage().startsWith("entityMetrics."));
                assertTrue(assertThrows(SentiSenseException.class,
                        () -> w.client.entityMetrics().getBaselines(bad, "mentions")).getMessage().startsWith("entityMetrics."));
                assertTrue(assertThrows(SentiSenseException.class,
                        () -> w.client.entityMetrics().getBaselines("AAPL", bad)).getMessage().startsWith("entityMetrics."));
            }
            assertTrue(w.transport.requests.isEmpty());
        }

        @Test
        void queryValuesAreFormEncodedAndNullsDropped() {
            HttpCore core = coreOf(TestClients.wired().client);
            Map<String, Object> q = new java.util.LinkedHashMap<>();
            q.put("query", "apple earnings & guidance");
            q.put("tickers", "AAPL,MSFT");
            q.put("skip", null);
            q.put("limit", 10);
            q.put("minWeight", 2.0);
            q.put("ratio", 0.25);
            q.put("flag", true);
            q.put("category", "");
            assertEquals(
                    "query=apple+earnings+%26+guidance&tickers=AAPL%2CMSFT&limit=10&minWeight=2"
                            + "&ratio=0.25&flag=true&category=",
                    core.buildUri("/api/v1/x", q).getRawQuery());
        }
    }

    @Nested
    class Errors {
        @Test
        void mapsStatusesToExceptions() {
            TestClients.Wired w = TestClients.wired(0);
            w.transport.respond(401, "{\"error\":\"invalid_api_key\",\"message\":\"Bad key\"}");
            AuthenticationException auth = assertThrows(AuthenticationException.class,
                    () -> w.client.stocks().getQuote("AAPL"));
            assertEquals(401, auth.getStatus());
            assertEquals("invalid_api_key", auth.getCode());
            assertEquals("Bad key", auth.getMessage());

            w.transport.respond(403, "{\"error\":\"forbidden\",\"message\":\"No\"}");
            assertEquals(403, assertThrows(AuthenticationException.class,
                    () -> w.client.stocks().getQuote("AAPL")).getStatus());

            w.transport.respond(404, "{\"error\":\"no_coverage\",\"message\":\"We don't cover XYZQ yet.\"}");
            NotFoundException nf = assertThrows(NotFoundException.class,
                    () -> w.client.stocks().getQuote("XYZQ"));
            assertEquals(404, nf.getStatus());
            assertEquals("no_coverage", nf.getCode());

            w.transport.respond(429, "{\"error\":\"rate_limit_exceeded\",\"message\":\"Slow down\"}",
                    "Retry-After", "7");
            RateLimitException rl = assertThrows(RateLimitException.class,
                    () -> w.client.stocks().getQuote("AAPL"));
            assertEquals(429, rl.getStatus());
            assertEquals(7.0, rl.getRetryAfter());

            w.transport.respond(400, "{\"error\":\"invalid_session\",\"message\":\"Bad session\"}");
            ApiException api = assertThrows(ApiException.class, () -> w.client.stocks().getQuote("AAPL"));
            assertEquals(400, api.getStatus());
            assertEquals("invalid_session", api.getCode());

            w.transport.respond(500, "<html>oops</html>");
            ApiException html = assertThrows(ApiException.class, () -> w.client.stocks().getQuote("AAPL"));
            assertEquals("HTTP 500", html.getMessage());
            assertNull(html.getBody());
            assertNull(html.getCode());
        }

        @Test
        void keepsTheErrorBody() {
            TestClients.Wired w = TestClients.wired(0);
            w.transport.respond(404, "{\"error\":\"not_found\",\"message\":\"No stock\","
                    + "\"suggestions\":[{\"name\":\"Berkshire\",\"urlSlug\":\"berkshire\",\"ticker\":\"BRK.B\"}],"
                    + "\"coverage\":{\"message\":\"We don't cover BRK/B.\",\"didYouMean\":\"BRK.B\","
                    + "\"coveredTickersUrl\":\"/api/v1/stocks\"},\"extra\":1}");
            NotFoundException e = assertThrows(NotFoundException.class,
                    () -> w.client.stocks().getQuote("BRK/B"));
            assertEquals("BRK.B", e.getBody().getCoverage().getDidYouMean());
            assertEquals("BRK.B", e.getBody().getSuggestions().get(0).getTicker());
            assertEquals(1, e.getBody().getAdditionalProperty("extra"));

            w.transport.respond(429, "{\"error\":\"rate_limit_exceeded\",\"message\":\"m\","
                    + "\"upgrade\":{\"plan\":\"PRO\",\"requestsPerMinute\":300}}");
            RateLimitException rl = assertThrows(RateLimitException.class,
                    () -> w.client.stocks().getQuote("AAPL"));
            assertEquals("PRO", rl.getBody().getUpgrade().getPlan());
            assertEquals(300, rl.getBody().getUpgrade().getRequestsPerMinute());
        }

        @Test
        void timeoutsAndNetworkFailuresAreNetworkExceptionsNamingTheHost() {
            TestClients.Wired w = TestClients.wired(0);
            w.transport.fail(new HttpTimeoutException("timed out"));
            NetworkException timeout = assertThrows(NetworkException.class,
                    () -> w.client.stocks().getQuote("AAPL"));
            assertEquals("Request to app.sentisense.ai timed out after 30000ms", timeout.getMessage());
            assertEquals("timeout", timeout.getCode());
            assertNull(timeout.getStatus());
            assertInstanceOf(HttpTimeoutException.class, timeout.getCause());

            w.transport.fail(new ConnectException("Connection refused"));
            NetworkException net = assertThrows(NetworkException.class,
                    () -> w.client.stocks().getQuote("AAPL"));
            assertEquals("Could not reach app.sentisense.ai: Connection refused", net.getMessage());
            assertEquals("ECONNREFUSED", net.getCode());
            assertInstanceOf(IOException.class, net.getCause());
            assertEquals(2, w.transport.requests.size());
        }

        @Test
        void aBodyThatIsNotJsonFailsClearly() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(200, "not json");
            SentiSenseException e = assertThrows(SentiSenseException.class,
                    () -> w.client.stocks().getQuote("AAPL"));
            assertTrue(e.getMessage().startsWith("Could not decode the response from /api/v1/stocks/AAPL/quote"));
            w.transport.respond(200, "");
            assertThrows(SentiSenseException.class, () -> w.client.stocks().getQuote("AAPL"));
        }

        @Test
        void exceptionsCanBeBuiltByHand() {
            assertEquals(404, new NotFoundException("m", "c", null).getStatus());
            assertEquals(202, new DeepHistoryUnavailableException("m", 3.0).getStatus());
            assertEquals(503, new TemporarilyUnavailableException("m", 200.0, null, null).getStatus());
            assertEquals(429, new RateLimitException("m", "quota_exceeded", null, null).getStatus());
            assertEquals(418, new ApiException("m", 418, null, null).getStatus());
            assertNull(new SentiSenseException("m").getStatus());
        }
    }

    @Nested
    class Retries {
        @Test
        void retriesAPerMinute429AfterRetryAfter() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(429, "{\"error\":\"rate_limit_exceeded\"}", "Retry-After", "2");
            w.transport.respond(200, QUOTE);
            assertEquals("AAPL", w.client.stocks().getQuote("AAPL").getTicker());
            assertEquals(List.of(2000L), w.sleeps);
            assertEquals(2, w.transport.requests.size());
        }

        @Test
        void throwsAPerMinute429OnceRetriesAreUsedUp() {
            TestClients.Wired w = TestClients.wired(2);
            w.transport.always(429, "{\"error\":\"rate_limit_exceeded\",\"message\":\"slow\"}", "Retry-After", "1");
            RateLimitException e = assertThrows(RateLimitException.class,
                    () -> w.client.stocks().getQuote("AAPL"));
            assertEquals("rate_limit_exceeded", e.getCode());
            assertEquals(3, w.transport.requests.size());
            assertEquals(List.of(1000L, 1000L), w.sleeps);
        }

        @Test
        void neverRetriesQuotaExceededEvenWithRetryAfter() {
            TestClients.Wired w = TestClients.wired();
            w.transport.always(429, "{\"error\":\"quota_exceeded\",\"message\":\"Resets on Dec 1\"}",
                    "Retry-After", "1");
            RateLimitException e = assertThrows(RateLimitException.class,
                    () -> w.client.stocks().getQuote("AAPL"));
            assertEquals("quota_exceeded", e.getCode());
            assertEquals("Resets on Dec 1", e.getMessage());
            assertEquals(1, w.transport.requests.size());
            assertTrue(w.sleeps.isEmpty());
            assertNotNull(e.getBody());
        }

        @Test
        void neverRetriesATemporaryKeysLimit() {
            TestClients.Wired w = TestClients.wired();
            w.transport.always(429, "{\"error\":\"key_limit_reached\",\"message\":\"Daily cap\"}");
            assertEquals("key_limit_reached", assertThrows(RateLimitException.class,
                    () -> w.client.stocks().getQuote("AAPL")).getCode());
            assertEquals(1, w.transport.requests.size());
        }

        @Test
        void keepsRetryingA429WhoseBodyIsNotJson() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(429, "Too Many Requests", "Retry-After", "1");
            w.transport.respond(200, QUOTE);
            w.client.stocks().getQuote("AAPL");
            assertEquals(2, w.transport.requests.size());
        }

        @Test
        void a429WithoutRetryAfterWaitsTheFallbackMinute() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(429, "{\"error\":\"rate_limit_exceeded\"}");
            w.transport.respond(200, QUOTE);
            w.client.stocks().getQuote("AAPL");
            assertEquals(List.of(60_000L), w.sleeps);
        }

        @Test
        void retriesServerErrorsWithExponentialBackoffAndJitter() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(500, "{}");
            w.transport.respond(502, "{}");
            w.transport.respond(504, "{}");
            w.transport.respond(200, QUOTE);
            w.client.stocks().getQuote("AAPL");
            // min(1000 * 2^attempt, 60000) + random * 1000, with random fixed at 0.5.
            assertEquals(List.of(1500L, 2500L, 4500L), w.sleeps);
        }

        @Test
        void a500ThatOutlastsRetriesIsAnApiException() {
            TestClients.Wired w = TestClients.wired(1);
            w.transport.always(500, "{\"error\":\"internal\",\"message\":\"boom\"}");
            ApiException e = assertThrows(ApiException.class, () -> w.client.stocks().getQuote("AAPL"));
            assertEquals(500, e.getStatus());
            assertEquals(2, w.transport.requests.size());
        }

        @Test
        void maxRetriesZeroDoesNotRetry() {
            TestClients.Wired w = TestClients.wired(0);
            w.transport.always(503, "{}", "Retry-After", "1");
            assertThrows(TemporarilyUnavailableException.class, () -> w.client.stocks().getQuote("AAPL"));
            assertEquals(1, w.transport.requests.size());
            assertTrue(w.sleeps.isEmpty());
        }

        @Test
        void postsRetryServerErrorsLikeGets() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(503, "{}", "Retry-After", "2");
            w.transport.respond(500, "{\"error\":\"internal\"}");
            w.transport.respond(200, "{\"rows\":[]}");
            w.client.screener().run(
                    new ai.sentisense.params.ScreenerExecuteOptions(new ai.sentisense.models.ScreenerPlan()));
            assertEquals(3, w.transport.requests.size());
            assertEquals("POST", w.transport.last().getMethod());
            assertEquals(List.of(2000L, 2500L), w.sleeps);
        }

        @Test
        void aPostThatOutlastsRetriesIsAnApiException() {
            TestClients.Wired w = TestClients.wired(1);
            w.transport.always(500, "{\"error\":\"internal\"}");
            assertThrows(ApiException.class, () -> w.client.screener().run(
                    new ai.sentisense.params.ScreenerExecuteOptions(new ai.sentisense.models.ScreenerPlan())));
            assertEquals(2, w.transport.requests.size());
        }

        @Test
        void aPostNeverRetriesQuotaExceeded() {
            TestClients.Wired w = TestClients.wired();
            w.transport.always(429, "{\"error\":\"quota_exceeded\"}", "Retry-After", "1");
            assertThrows(RateLimitException.class, () -> w.client.screener().runEtfs(
                    new ai.sentisense.params.ScreenerExecuteOptions(new ai.sentisense.models.ScreenerPlan())));
            assertEquals(1, w.transport.requests.size());
        }
    }

    @Nested
    class NetworkFailures {
        @Test
        void aDroppedConnectionIsRetriedWithBackoffThenSucceeds() {
            TestClients.Wired w = TestClients.wired();
            w.transport.fail(new IOException("Connection reset"));
            w.transport.fail(new HttpTimeoutException("request timed out"));
            w.transport.respond(200, QUOTE);
            StockQuote q = w.client.stocks().getQuote("AAPL");
            assertEquals("AAPL", q.getTicker());
            assertEquals(3, w.transport.requests.size());
            assertEquals(List.of(1500L, 2500L), w.sleeps);
        }

        @Test
        void givesUpAfterEveryAttemptAndSaysHowMany() {
            TestClients.Wired w = TestClients.wired();
            for (int i = 0; i < 4; i++) {
                w.transport.fail(new java.net.UnknownHostException("app.sentisense.ai"));
            }
            NetworkException e = assertThrows(NetworkException.class,
                    () -> w.client.stocks().getQuote("AAPL"));
            assertEquals("ENOTFOUND", e.getCode());
            assertEquals("Could not reach app.sentisense.ai: could not resolve the host name (gave up after 4 attempts)",
                    e.getMessage());
            assertEquals(4, w.transport.requests.size());
            assertEquals(List.of(1500L, 2500L, 4500L), w.sleeps);
        }

        @Test
        void aTimeoutThatOutlastsRetriesSaysSo() {
            TestClients.Wired w = TestClients.wired(1);
            w.transport.fail(new HttpTimeoutException("request timed out"));
            w.transport.fail(new HttpTimeoutException("request timed out"));
            NetworkException e = assertThrows(NetworkException.class,
                    () -> w.client.stocks().getQuote("AAPL"));
            assertEquals("Request to app.sentisense.ai timed out after 30000ms (gave up after 2 attempts)",
                    e.getMessage());
        }

        @Test
        void aPortInTheBaseUrlIsPartOfTheHost() {
            FakeTransport transport = new FakeTransport();
            SentiSense client = SentiSense.builder().apiKey("k").baseUrl("http://localhost:8080")
                    .transport(transport).maxRetries(0).env(name -> null).sleeper(ms -> { }).build();
            transport.fail(new ConnectException("Connection refused"));
            NetworkException e = assertThrows(NetworkException.class, () -> client.stocks().getQuote("AAPL"));
            assertEquals("Could not reach localhost:8080: Connection refused", e.getMessage());
        }

        @Test
        void classifiesFailuresInTheSharedVocabulary() {
            assertEquals("timeout", HttpCore.networkCode(new java.net.http.HttpConnectTimeoutException("x")));
            assertEquals("timeout", HttpCore.networkCode(new java.net.SocketTimeoutException("Read timed out")));
            assertEquals("ENOTFOUND", HttpCore.networkCode(
                    new ConnectException(null) {
                        {
                            initCause(new java.nio.channels.UnresolvedAddressException());
                        }
                    }));
            assertEquals("ssl_error", HttpCore.networkCode(
                    new IOException("handshake", new javax.net.ssl.SSLHandshakeException("PKIX path"))));
            assertEquals("proxy_error", HttpCore.networkCode(
                    new IOException("Unable to tunnel through proxy. Proxy returns \"HTTP/1.1 407\"")));
            assertEquals("ECONNREFUSED", HttpCore.networkCode(
                    new ConnectException(null) {
                        {
                            initCause(new ConnectException("Connection refused"));
                        }
                    }));
            assertEquals("ECONNREFUSED", HttpCore.networkCode(
                    new ConnectException(null) {
                        {
                            initCause(new java.nio.channels.ClosedChannelException());
                        }
                    }));
            assertEquals("EHOSTUNREACH", HttpCore.networkCode(new java.net.NoRouteToHostException("No route to host")));
            assertEquals("ECONNRESET", HttpCore.networkCode(new java.net.SocketException("Connection reset")));
            assertEquals("network_error", HttpCore.networkCode(new IOException("closed")));
        }

        @Test
        void theJdksBareRefusedConnectionReadsAsRefused() {
            TestClients.Wired w = TestClients.wired(0);
            ConnectException refused = new ConnectException();
            refused.initCause(new java.nio.channels.ClosedChannelException());
            w.transport.fail(refused);
            NetworkException e = assertThrows(NetworkException.class, () -> w.client.stocks().getQuote("AAPL"));
            assertEquals("ECONNREFUSED", e.getCode());
            assertEquals("Could not reach app.sentisense.ai: connection refused", e.getMessage());
        }

        @Test
        void aTlsFailureGivesTheHandshakeReason() {
            TestClients.Wired w = TestClients.wired(0);
            w.transport.fail(new javax.net.ssl.SSLHandshakeException("(certificate_expired) PKIX path validation failed"));
            NetworkException e = assertThrows(NetworkException.class, () -> w.client.stocks().getQuote("AAPL"));
            assertEquals("ssl_error", e.getCode());
            assertEquals("Could not reach app.sentisense.ai: (certificate_expired) PKIX path validation failed",
                    e.getMessage());
        }

        @Test
        void aConnectTimeoutSaysConnecting() {
            TestClients.Wired w = TestClients.wired(0);
            w.transport.fail(new java.net.http.HttpConnectTimeoutException("HTTP connect timed out"));
            NetworkException e = assertThrows(NetworkException.class, () -> w.client.stocks().getQuote("AAPL"));
            assertEquals("Connecting to app.sentisense.ai timed out", e.getMessage());
            assertEquals("timeout", e.getCode());
        }
    }

    @Nested
    class Health {
        @Test
        void okWhenTheApiAnswersAndTakesTheKey() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(200, "{\"status\":\"ok\"}");
            HealthStatus h = w.client.health();
            assertTrue(h.isOk());
            assertTrue(h.isReachable());
            assertEquals(Boolean.TRUE, h.getKeyValid());
            assertEquals(200, h.getStatus());
            assertNull(h.getError());
            assertTrue(h.getLatencyMs() >= 0);
            TransportRequest r = w.transport.last();
            assertEquals("GET", r.getMethod());
            assertEquals("/api/v1", r.getUri().getRawPath());
            assertNull(r.getUri().getRawQuery());
            assertEquals(TestClients.KEY, r.getHeaders().get("X-SentiSense-API-Key"));
        }

        @Test
        void aRefusedKeyIsReachableButNotValid() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(401, "{\"error\":\"invalid_api_key\",\"message\":\"Invalid API key\"}");
            HealthStatus h = w.client.health();
            assertFalse(h.isOk());
            assertTrue(h.isReachable());
            assertEquals(Boolean.FALSE, h.getKeyValid());
            assertEquals(401, h.getStatus());
            assertInstanceOf(AuthenticationException.class, h.getError());
        }

        @Test
        void neverRetriesAndSaysNothingAboutTheKeyOnA429OrA500() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(429, "{\"error\":\"rate_limit_exceeded\"}", "Retry-After", "1");
            HealthStatus limited = w.client.health();
            assertFalse(limited.isOk());
            assertNull(limited.getKeyValid());
            assertEquals(429, limited.getStatus());
            assertInstanceOf(RateLimitException.class, limited.getError());

            w.transport.respond(500, "{}");
            HealthStatus down = w.client.health();
            assertNull(down.getKeyValid());
            assertInstanceOf(ApiException.class, down.getError());
            assertEquals(2, w.transport.requests.size());
            assertTrue(w.sleeps.isEmpty());
        }

        @Test
        void unreachableWhenNoResponseArrives() {
            TestClients.Wired w = TestClients.wired();
            w.transport.fail(new ConnectException("Connection refused"));
            HealthStatus h = w.client.health();
            assertFalse(h.isOk());
            assertFalse(h.isReachable());
            assertNull(h.getStatus());
            assertNull(h.getKeyValid());
            assertInstanceOf(NetworkException.class, h.getError());
            assertEquals("ECONNREFUSED", h.getError().getCode());
            assertEquals(1, w.transport.requests.size());
        }

        @Test
        void aSuccessThatIsNotJsonIsNotOk() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(200, "<html>captive portal</html>");
            HealthStatus h = w.client.health();
            assertFalse(h.isOk());
            assertTrue(h.isReachable());
            assertNull(h.getKeyValid());
            assertEquals(200, h.getStatus());
        }
    }

    @Nested
    class ServiceUnavailable {
        @Test
        void waitsExactlyAsLongAsTheServerAskedThenSucceeds() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(503, "{}", "Retry-After", "17");
            w.transport.respond(200, QUOTE);
            w.client.stocks().getQuote("AAPL");
            assertEquals(List.of(17_000L), w.sleeps);
        }

        @Test
        void handsTheCallerTheServersFigureWhenItExceedsTheBudget() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(503, "{\"error\":\"maintenance\",\"message\":\"Back soon\"}",
                    "Retry-After", "900");
            TemporarilyUnavailableException e = assertThrows(TemporarilyUnavailableException.class,
                    () -> w.client.stocks().getQuote("AAPL"));
            assertEquals(900.0, e.getRetryAfter());
            assertEquals(503, e.getStatus());
            assertEquals("maintenance", e.getCode());
            assertEquals("Back soon", e.getBody().getMessage());
            assertTrue(e.getMessage().contains("900s wait"));
            assertEquals(1, w.transport.requests.size());
            assertTrue(w.sleeps.isEmpty());
        }

        @Test
        void aLongRateLimitStaysARateLimitWithTheServersFigure() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(429, "{\"error\":\"rate_limit_exceeded\",\"message\":\"Slow down\"}",
                    "Retry-After", "900");
            RateLimitException e = assertThrows(RateLimitException.class,
                    () -> w.client.stocks().getQuote("AAPL"));
            assertEquals(429, e.getStatus());
            assertEquals(900.0, e.getRetryAfter());
            assertEquals("rate_limit_exceeded", e.getCode());
            assertEquals("Slow down", e.getMessage());
            assertEquals(1, w.transport.requests.size());
            assertTrue(w.sleeps.isEmpty());
        }

        @Test
        void a503ThatOutlastsRetriesIsTemporarilyUnavailable() {
            TestClients.Wired w = TestClients.wired(2);
            w.transport.always(503, "{\"error\":\"busy\",\"message\":\"Busy\"}", "Retry-After", "5");
            TemporarilyUnavailableException e = assertThrows(TemporarilyUnavailableException.class,
                    () -> w.client.stocks().getQuote("AAPL"));
            assertEquals(5.0, e.getRetryAfter());
            assertEquals("busy", e.getCode());
            assertEquals(3, w.transport.requests.size());
            assertEquals(List.of(5000L, 5000L), w.sleeps);
        }
    }

    @Nested
    class RetryAfter {
        @Test
        void clampsToTheFloorAndCeiling() {
            assertEquals(5.0, HttpCore.clampRetryAfter("5", 120));
            assertEquals(120.0, HttpCore.clampRetryAfter("99999", 120));
            assertEquals(0.5, HttpCore.clampRetryAfter("0", 120));
            assertEquals(0.5, HttpCore.clampRetryAfter("-3", 120));
            assertEquals(2.5, HttpCore.clampRetryAfter(" 2.5 ", 120));
        }

        @Test
        void isNullNeverNanForAnHttpDateOrGarbage() {
            assertNull(HttpCore.clampRetryAfter("Wed, 21 Oct 2026 07:28:00 GMT", 120));
            assertNull(HttpCore.clampRetryAfter("NaN", 120));
            assertNull(HttpCore.clampRetryAfter("Infinity", 120));
            assertNull(HttpCore.clampRetryAfter("", 120));
            assertNull(HttpCore.clampRetryAfter(null, 120));
        }

        @Test
        void rateLimitRetryAfterHasAFloorButKeepsTheServersFullWait() {
            assertEquals(100_000.0, rateLimitRetryAfter("100000"));
            assertEquals(900.0, rateLimitRetryAfter("900"));
            assertEquals(0.5, rateLimitRetryAfter("0"));
            assertEquals(30.0, rateLimitRetryAfter("30"));
            assertNull(rateLimitRetryAfter("Wed, 21 Oct 2026 07:28:00 GMT"));
            assertNull(rateLimitRetryAfter(null));
        }

        private Double rateLimitRetryAfter(String header) {
            TestClients.Wired w = TestClients.wired(0);
            if (header == null) {
                w.transport.respond(429, "{\"error\":\"rate_limit_exceeded\"}");
            } else {
                w.transport.respond(429, "{\"error\":\"rate_limit_exceeded\"}", "Retry-After", header);
            }
            return assertThrows(RateLimitException.class, () -> w.client.stocks().getQuote("AAPL"))
                    .getRetryAfter();
        }

        @Test
        void anHttpDateFallsBackInsteadOfABusyLoop() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(429, "{\"error\":\"rate_limit_exceeded\"}",
                    "Retry-After", "Wed, 21 Oct 2026 07:28:00 GMT");
            w.transport.respond(200, QUOTE);
            w.client.stocks().getQuote("AAPL");
            assertEquals(List.of(60_000L), w.sleeps);
        }
    }

    @Nested
    class DeepHistory {
        private static final String POINTS = "[{\"timestamp\":1700000000000,\"open\":1,\"high\":2,"
                + "\"low\":0.5,\"close\":1.5,\"volume\":100}]";

        @Test
        void waitsOutA202ThenReturnsTheRequestedRange() {
            TestClients.Wired w = TestClients.wired();
            w.transport.respond(202, "", "Retry-After", "4");
            w.transport.respond(200, POINTS);
            ChartData chart = w.client.stocks().getChart("AAPL", new GetChartOptions().timeframe("10Y"));
            assertEquals("10Y", chart.getTimeframe());
            assertEquals("AAPL", chart.getTicker());
            assertEquals(1, chart.getData().size());
            assertEquals(1.5, chart.getData().get(0).getClose());
            assertEquals(List.of(4000L), w.sleeps);
        }

        @Test
        void throwsDeepHistoryUnavailableOnceRetriesAreUsedUp() {
            TestClients.Wired w = TestClients.wired(2);
            w.transport.always(202, "");
            DeepHistoryUnavailableException e = assertThrows(DeepHistoryUnavailableException.class,
                    () -> w.client.stocks().getChart("AAPL", new GetChartOptions().timeframe("MAX")));
            assertEquals(3.0, e.getRetryAfter());
            assertEquals(202, e.getStatus());
            assertEquals(3, w.transport.requests.size());
            assertEquals(List.of(3000L, 3000L), w.sleeps);
        }

        @Test
        void capsAnOversizedRetryAfterOnA202() {
            TestClients.Wired w = TestClients.wired(1);
            w.transport.always(202, "", "Retry-After", "86400");
            DeepHistoryUnavailableException e = assertThrows(DeepHistoryUnavailableException.class,
                    () -> w.client.stocks().getChart("AAPL", null));
            assertEquals(30.0, e.getRetryAfter());
            assertEquals(List.of(30_000L), w.sleeps);
        }
    }

    static HttpCore coreOf(SentiSense client) {
        try {
            java.lang.reflect.Field f = SentiSense.class.getDeclaredField("core");
            f.setAccessible(true);
            return (HttpCore) f.get(client);
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(e);
        }
    }
}
