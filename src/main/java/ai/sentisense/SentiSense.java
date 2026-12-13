package ai.sentisense;

import ai.sentisense.http.JdkHttpTransport;
import ai.sentisense.http.Transport;
import java.net.URI;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.DoubleSupplier;
import java.util.function.Function;

/**
 * The SentiSense API client.
 *
 * <pre>{@code
 * SentiSense client = new SentiSense();          // reads SENTISENSE_API_KEY
 * StockQuote quote = client.stocks().getQuote("AAPL");
 * }</pre>
 *
 * <p>Each area of the API is a resource reached from an accessor, such as {@link #stocks()},
 * {@link #insider()} or {@link #analyst()}. Endpoints that serve a shorter preview on the free
 * plan return a {@link ai.sentisense.models.PreviewResponse} envelope: read the payload from
 * {@code getData()}.
 *
 * <p>The client retries the per-minute 429, server errors and network failures (three times by
 * default), honouring {@code Retry-After}, and never retries {@code quota_exceeded}. A client is
 * immutable and thread-safe: build one and share it. {@link #health()} checks the key and the
 * connection without throwing.
 */
public final class SentiSense {
    /** The production API host. */
    public static final String DEFAULT_BASE_URL = "https://app.sentisense.ai";

    static final String API_KEY_ENV = "SENTISENSE_API_KEY";
    static final String MISSING_KEY_MESSAGE =
            "No API key provided. Pass one to SentiSense.builder().apiKey(...) or set the "
                    + "SENTISENSE_API_KEY environment variable. Get a free key at "
                    + "https://app.sentisense.ai/get-api-key";
    /** Never quotes the key: this message ends up in logs. */
    static final String MALFORMED_KEY_MESSAGE =
            "The API key contains a character an HTTP header cannot carry, such as a line break, "
                    + "a space or a non-ASCII letter. Check how the key was copied or stored.";

    private final HttpCore core;
    private final StocksResource stocks;
    private final DocumentsResource documents;
    private final EtfsResource etfs;
    private final InstitutionalResource institutional;
    private final InsiderResource insider;
    private final PoliticiansResource politicians;
    private final InsightsResource insights;
    private final AnalystResource analyst;
    private final EntityMetricsResource entityMetrics;
    private final NewsSignalsResource newsSignals;
    private final MarketMoodResource marketMood;
    private final MarketSummaryResource marketSummary;
    private final OntologyResource ontology;
    private final IndexesResource indexes;
    private final TrackersResource trackers;
    private final CalendarResource calendar;
    private final EarningsResource earnings;
    private final ScreenerResource screener;
    private final OptionsResource options;

    /**
     * Creates a client with the key from the {@code SENTISENSE_API_KEY} environment variable and
     * default settings.
     *
     * @throws AuthenticationException when the variable is unset or blank, or the key holds a
     *     character an HTTP header cannot carry
     */
    public SentiSense() {
        this(builder());
    }

    /**
     * Creates a client with the given key and default settings.
     *
     * @param apiKey the API key; when {@code null} or blank, {@code SENTISENSE_API_KEY} is used
     * @throws AuthenticationException when no key is available, or the key holds a character an
     *     HTTP header cannot carry
     */
    public SentiSense(String apiKey) {
        this(builder().apiKey(apiKey));
    }

    private SentiSense(Builder b) {
        String key = resolveApiKey(b.apiKey, b.env);
        if (key == null) {
            throw new AuthenticationException(MISSING_KEY_MESSAGE, null, null, null);
        }
        if (!isHeaderSafe(key)) {
            // Checked here because the JDK's own header check quotes the whole value in its
            // message, which would put the key in any log that records the exception.
            throw new AuthenticationException(MALFORMED_KEY_MESSAGE, null, null, null);
        }
        String base = b.baseUrl == null ? DEFAULT_BASE_URL : b.baseUrl.trim();
        while (base.endsWith("/")) {
            base = base.substring(0, base.length() - 1);
        }
        URI baseUri;
        try {
            baseUri = URI.create(base);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid baseUrl: " + b.baseUrl, e);
        }
        if (baseUri.getScheme() == null || baseUri.getRawAuthority() == null) {
            throw new IllegalArgumentException("baseUrl must be an absolute http(s) URL: " + b.baseUrl);
        }
        Transport transport = b.transport != null
                ? b.transport
                : new JdkHttpTransport(b.connectTimeout);
        this.core = new HttpCore(
                baseUri,
                key,
                b.timeout,
                b.maxRetries,
                userAgent(b.userAgentSuffix),
                transport,
                b.sleeper,
                b.random);
        this.stocks = new StocksResource(core);
        this.documents = new DocumentsResource(core);
        this.etfs = new EtfsResource(core);
        this.institutional = new InstitutionalResource(core);
        this.insider = new InsiderResource(core);
        this.politicians = new PoliticiansResource(core);
        this.insights = new InsightsResource(core);
        this.analyst = new AnalystResource(core);
        this.entityMetrics = new EntityMetricsResource(core);
        this.newsSignals = new NewsSignalsResource(core);
        this.marketMood = new MarketMoodResource(core);
        this.marketSummary = new MarketSummaryResource(core);
        this.ontology = new OntologyResource(core);
        this.indexes = new IndexesResource(core);
        this.trackers = new TrackersResource(core);
        this.calendar = new CalendarResource(core);
        this.earnings = new EarningsResource(core);
        this.screener = new ScreenerResource(core);
        this.options = new OptionsResource(core);
    }

    /**
     * Starts a client builder.
     *
     * @return a builder with default settings
     */
    public static Builder builder() {
        return new Builder();
    }

    static String resolveApiKey(String explicit, Function<String, String> env) {
        if (explicit != null && !explicit.trim().isEmpty()) {
            return explicit.trim();
        }
        String fromEnv = null;
        try {
            fromEnv = env.apply(API_KEY_ENV);
        } catch (SecurityException e) {
            // A sandboxed runtime may refuse environment access; treat it as no key.
        }
        if (fromEnv != null && !fromEnv.trim().isEmpty()) {
            return fromEnv.trim();
        }
        return null;
    }

    /** Every character is visible ASCII, so the key travels as one header value as typed. */
    static boolean isHeaderSafe(String key) {
        for (int i = 0; i < key.length(); i++) {
            char c = key.charAt(i);
            if (c < 0x21 || c > 0x7e) {
                return false;
            }
        }
        return true;
    }

    static String userAgent(String suffix) {
        String base = "sentisense-java/" + Version.VERSION;
        if (suffix == null) {
            return base;
        }
        // A header value cannot carry CR/LF, so collapse them rather than letting a caller's
        // string decide where the header block ends.
        String cleaned = suffix.replaceAll("[\\r\\n]+", " ").trim();
        return cleaned.isEmpty() ? base : base + " " + cleaned;
    }

    /**
     * The {@code User-Agent} this client sends.
     *
     * @return {@code sentisense-java/<version>}, plus the suffix when one was set
     */
    public String getUserAgent() {
        return core.userAgent();
    }

    /**
     * Checks that the API answers and accepts this client's key, without throwing.
     *
     * <p>Sends one request, with no retries, to {@code GET /api/v1}, the API's key check, using
     * this client's key, base URL, transport and timeout, and reports what happened:
     *
     * <pre>{@code
     * HealthStatus status = client.health();
     * if (!status.isOk()) System.err.println(status.getError().getMessage());
     * }</pre>
     *
     * <p>The call does not count toward the monthly allowance; the per-minute limit still applies.
     *
     * @return what the check found
     */
    public HealthStatus health() {
        long started = System.nanoTime();
        Integer[] status = {null};
        try {
            core.getTree("/api/v1", null, 0, code -> status[0] = code);
            return new HealthStatus(true, true, Boolean.TRUE, status[0], elapsedMs(started), null);
        } catch (RuntimeException e) {
            SentiSenseException failure = e instanceof SentiSenseException
                    ? (SentiSenseException) e
                    : new SentiSenseException(String.valueOf(e.getMessage()), e);
            Boolean keyValid = failure instanceof AuthenticationException && status[0] != null
                    ? Boolean.FALSE
                    : null;
            return new HealthStatus(false, status[0] != null, keyValid, status[0], elapsedMs(started), failure);
        }
    }

    private static long elapsedMs(long startedNanos) {
        return (System.nanoTime() - startedNanos) / 1_000_000;
    }

    /**
     * Stocks: prices, quotes, profiles, sentiment, charts, fundamentals, KPIs, short interest,
     * options and the SentiSense Rating.
     *
     * @return the stocks resource
     */
    public StocksResource stocks() {
        return stocks;
    }

    /**
     * Documents and AI-curated news stories.
     *
     * @return the documents resource
     */
    public DocumentsResource documents() {
        return documents;
    }

    /**
     * ETFs: discovery, quotes, holdings and holdings-weighted aggregates.
     *
     * @return the ETFs resource
     */
    public EtfsResource etfs() {
        return etfs;
    }

    /**
     * Institutional 13F holdings and flows.
     *
     * @return the institutional resource
     */
    public InstitutionalResource institutional() {
        return institutional;
    }

    /**
     * Insider (SEC Form 4) trades and cluster buys.
     *
     * @return the insider resource
     */
    public InsiderResource insider() {
        return insider;
    }

    /**
     * Congressional STOCK Act trades and members.
     *
     * @return the politicians resource
     */
    public PoliticiansResource politicians() {
        return politicians;
    }

    /**
     * AI-generated insights.
     *
     * @return the insights resource
     */
    public InsightsResource insights() {
        return insights;
    }

    /**
     * Wall Street analyst consensus, actions, estimates and coverage.
     *
     * @return the analyst resource
     */
    public AnalystResource analyst() {
        return analyst;
    }

    /**
     * Time-series metrics for any tracked entity.
     *
     * @return the entity metrics resource
     */
    public EntityMetricsResource entityMetrics() {
        return entityMetrics;
    }

    /**
     * News signals: daily counts of news headlines by event category and by headline score, per
     * stock or entity and market-wide.
     *
     * @return the news signals resource
     */
    public NewsSignalsResource newsSignals() {
        return newsSignals;
    }

    /**
     * Market Mood and the market-wide sentiment rollups.
     *
     * @return the market mood resource
     */
    public MarketMoodResource marketMood() {
        return marketMood;
    }

    /**
     * The AI-generated market summary.
     *
     * @return the market summary resource
     */
    public MarketSummaryResource marketSummary() {
        return marketSummary;
    }

    /**
     * The ontology: popular entities and entity search.
     *
     * @return the ontology resource
     */
    public OntologyResource ontology() {
        return ontology;
    }

    /**
     * Composite indexes tracked over time.
     *
     * @return the indexes resource
     */
    public IndexesResource indexes() {
        return indexes;
    }

    /**
     * Trackers: observational data products in one snapshot envelope.
     *
     * @return the trackers resource
     */
    public TrackersResource trackers() {
        return trackers;
    }

    /**
     * Calendars, such as upcoming earnings.
     *
     * @return the calendar resource
     */
    public CalendarResource calendar() {
        return calendar;
    }

    /**
     * Earnings results, reactions and statistics.
     *
     * @return the earnings resource
     */
    public EarningsResource earnings() {
        return earnings;
    }

    /**
     * The stock and ETF screener.
     *
     * @return the screener resource
     */
    public ScreenerResource screener() {
        return screener;
    }

    /**
     * Market-wide options intelligence.
     *
     * @return the options resource
     */
    public OptionsResource options() {
        return options;
    }

    /** Configures a {@link SentiSense} client. */
    public static final class Builder {
        private String apiKey;
        private String baseUrl;
        private Duration timeout = HttpCore.DEFAULT_TIMEOUT;
        private Duration connectTimeout = HttpCore.DEFAULT_CONNECT_TIMEOUT;
        private int maxRetries = HttpCore.DEFAULT_MAX_RETRIES;
        private String userAgentSuffix;
        private Transport transport;
        private Function<String, String> env = System::getenv;
        private HttpCore.Sleeper sleeper = Thread::sleep;
        private DoubleSupplier random = () -> ThreadLocalRandom.current().nextDouble();

        private Builder() {}

        /**
         * The API key, sent as {@code X-SentiSense-API-Key}. When unset or blank, the
         * {@code SENTISENSE_API_KEY} environment variable is used; with neither,
         * {@link #build()} throws {@link AuthenticationException}. Surrounding whitespace is
         * trimmed; a key with a line break, space or non-ASCII character inside it is refused
         * with an {@link AuthenticationException} whose message does not repeat the key.
         *
         * @param apiKey the key
         * @return this builder
         */
        public Builder apiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }

        /**
         * The API host. Defaults to {@value SentiSense#DEFAULT_BASE_URL}.
         *
         * @param baseUrl an absolute URL such as {@code https://app.sentisense.ai}
         * @return this builder
         */
        public Builder baseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
            return this;
        }

        /**
         * How long to wait for each response. Defaults to 30 seconds.
         *
         * @param timeout the request timeout
         * @return this builder
         */
        public Builder timeout(Duration timeout) {
            this.timeout = requirePositive(timeout, "timeout");
            return this;
        }

        /**
         * How long to wait for a connection. Defaults to 10 seconds. Ignored when a custom
         * {@link #transport(Transport)} is set.
         *
         * @param connectTimeout the connect timeout
         * @return this builder
         */
        public Builder connectTimeout(Duration connectTimeout) {
            this.connectTimeout = requirePositive(connectTimeout, "connectTimeout");
            return this;
        }

        /**
         * How many times to retry a per-minute 429, a 5xx, or a 202 for a deep chart range.
         * Defaults to 3; set 0 to handle rate limits and server errors yourself.
         *
         * @param maxRetries zero or more
         * @return this builder
         */
        public Builder maxRetries(int maxRetries) {
            if (maxRetries < 0) {
                throw new IllegalArgumentException("maxRetries must be zero or more");
            }
            this.maxRetries = maxRetries;
            return this;
        }

        /**
         * An extra token appended to the {@code User-Agent}, after
         * {@code sentisense-java/<version>}: a tool name and version such as
         * {@code "my-bot/1.4"}, so your traffic is legible in your logs and in ours. Carriage
         * returns and newlines are collapsed to spaces, and a blank value is ignored.
         *
         * @param userAgentSuffix the suffix
         * @return this builder
         */
        public Builder userAgentSuffix(String userAgentSuffix) {
            this.userAgentSuffix = userAgentSuffix;
            return this;
        }

        /**
         * The HTTP transport. Defaults to a {@link JdkHttpTransport}.
         *
         * @param transport the transport
         * @return this builder
         */
        public Builder transport(Transport transport) {
            this.transport = Objects.requireNonNull(transport, "transport");
            return this;
        }

        Builder env(Function<String, String> env) {
            this.env = Objects.requireNonNull(env, "env");
            return this;
        }

        Builder sleeper(HttpCore.Sleeper sleeper) {
            this.sleeper = Objects.requireNonNull(sleeper, "sleeper");
            return this;
        }

        Builder random(DoubleSupplier random) {
            this.random = Objects.requireNonNull(random, "random");
            return this;
        }

        /**
         * Builds the client.
         *
         * @return a new client
         * @throws AuthenticationException when no API key was given and
         *     {@code SENTISENSE_API_KEY} is unset, or the key holds a character an HTTP header
         *     cannot carry
         */
        public SentiSense build() {
            return new SentiSense(this);
        }

        private static Duration requirePositive(Duration d, String name) {
            Objects.requireNonNull(d, name);
            if (d.isNegative() || d.isZero()) {
                throw new IllegalArgumentException(name + " must be positive");
            }
            return d;
        }
    }
}
