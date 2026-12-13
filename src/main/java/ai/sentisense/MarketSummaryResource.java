package ai.sentisense;

import ai.sentisense.models.MarketSummary;

/** The AI-generated market summary. */
public final class MarketSummaryResource {
    private final HttpCore core;

    MarketSummaryResource(HttpCore core) {
        this.core = core;
    }

    /**
     * Get the AI-generated market summary with headline and analysis.
     *
     * @return the decoded response
     * @throws SentiSenseException on an API error, a timeout or a network failure
     */
    public MarketSummary get() {
        return core.get("/api/v1/market-summary", null, MarketSummary.class);
    }
}
