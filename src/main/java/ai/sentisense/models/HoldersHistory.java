package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * A stock's 13F ownership by quarter, newest first: the <code>data</code> payload of
 * <code>institutional().getHoldersHistory()</code>, which returns
 * <code>PreviewResponse&lt;HoldersHistory&gt;</code>.
 *
 * <p>Quarters with no holdings for the security, such as those before it listed, are omitted, so
 * <code>quarters</code> can be shorter than the window you asked for and is empty for a ticker
 * with no 13F coverage.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class HoldersHistory extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("quarters")
    private List<HoldersHistoryQuarter> quarters;

    /**
     * The security answered for, per share class, in SentiSense's spelling (<code>BRK.B</code>,
     * <code>GOOG</code>). 13F filings report each share class under its own CUSIP, so
     * <code>GOOG</code> is Alphabet's Class C and <code>GOOGL</code> its Class A. It can differ from
     * the ticker you requested: <code>BRKB</code> gives <code>BRK.B</code>, and a recognized former
     * ticker gives the company's current one. It is not the raw 13F key the filings are recorded
     * under. The histories of two share classes are separate and must not be added together as the
     * issuer's holders.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>quarters</code> field.
     */
    public List<HoldersHistoryQuarter> getQuarters() {
        return quarters;
    }
}
