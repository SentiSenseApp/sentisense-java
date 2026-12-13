package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The response of <code>institutional().getHolders()</code>: the usual
 * <code>PreviewResponse</code> envelope over a <code>TickerHolders</code> payload, plus envelope
 * fields saying how the ticker you passed was resolved. Read the security answered for, for
 * display and joins, at <code>data.ticker</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class HoldersResponse extends PreviewResponse<TickerHolders> {
    @JsonProperty("requestedTicker")
    private String requestedTicker;
    @JsonProperty("resolution")
    private String resolution;
    @JsonProperty("storedTicker")
    private String storedTicker;

    /**
     * The ticker as you passed it, trimmed and upper-cased.
     */
    public String getRequestedTicker() {
        return requestedTicker;
    }

    /**
     * How the ticker you passed resolved: <code>"exact"</code>; <code>"spelling"</code>, a separator
     * variant (<code>BRKB</code> for <code>BRK.B</code>); <code>"share_class"</code>, a separately
     * listed class answered with its own roster (<code>GOOG</code>, <code>BRK.A</code>); or
     * <code>"rename"</code>, a former ticker answered as the company's current one.
     */
    public String getResolution() {
        return resolution;
    }

    /**
     * The raw 13F key: the symbol the quarter's filings are recorded under, such as <code>BRKB</code>,
     * or a renamed company's old ticker. It is a lookup key, not for display or joins.
     */
    public String getStoredTicker() {
        return storedTicker;
    }
}
