package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * The options dossier for one stock or ETF, from <code>client.stocks().getOptionsSummary()</code>.
 *
 * <p>End of day, not live: it describes the latest completed session and refreshes the following
 * morning. The exception is the intraday session fields (<code>intradayFlow</code>,
 * <code>largePrintCount</code>, <code>largestPrintPctl</code>, <code>capabilities</code>), which
 * are the same on every tier, previews included, and are omitted when their source is absent:
 * <code>intradayFlow</code> before the day's first board or when the ticker has no row on it.
 *
 * <p>A FREE key that has spent its monthly dossier allowance receives the headline preview instead
 * (<code>isPreview</code> true): <code>asOf</code>, <code>sentiment</code> and six flat readings,
 * <code>ivRank1y</code>, <code>atmIv</code>, <code>expectedMove1d</code>, <code>pcVol</code>,
 * <code>pcVolPctl1y</code> and <code>maxPain</code>, with no <code>latest</code>,
 * <code>context</code>, <code>oiWalls</code> or <code>unusual</code>. On a full dossier the six
 * flat fields are absent and the same readings live in the nested objects.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsSummary extends ApiObject {
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("sentiment")
    private Double sentiment;
    @JsonProperty("latest")
    private OptionsAggregate latest;
    @JsonProperty("context")
    private OptionsContext context;
    @JsonProperty("oiWalls")
    private OptionsOiWalls oiWalls;
    @JsonProperty("unusual")
    private List<OptionsUnusualContract> unusual;
    @JsonProperty("intradayFlow")
    private OptionsIntradayFlow intradayFlow;
    @JsonProperty("largePrintCount")
    private Integer largePrintCount;
    @JsonProperty("largestPrintPctl")
    private Double largestPrintPctl;
    @JsonProperty("capabilities")
    private OptionsCapabilities capabilities;
    @JsonProperty("listingStatus")
    private String listingStatus;
    @JsonProperty("delistedDate")
    private String delistedDate;
    @JsonProperty("ivRank1y")
    private Double ivRank1y;
    @JsonProperty("atmIv")
    private Double atmIv;
    @JsonProperty("expectedMove1d")
    private Double expectedMove1d;
    @JsonProperty("pcVol")
    private Double pcVol;
    @JsonProperty("pcVolPctl1y")
    private Double pcVolPctl1y;
    @JsonProperty("maxPain")
    private Double maxPain;

    /**
     * Session the dossier describes, ISO calendar day.
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * Positioning lean for the session, roughly -1 to 1, negative for put-heavy.
     *
     * <p>A number on the wire, not a label. Sampled across several tickers to confirm that, because the
     * field name reads like it could carry a word.
     */
    public Double getSentiment() {
        return sentiment;
    }

    /**
     * Today's aggregate.
     */
    public OptionsAggregate getLatest() {
        return latest;
    }

    /**
     * Percentiles of <code>latest</code> against this ticker's own history.
     */
    public OptionsContext getContext() {
        return context;
    }

    /**
     * The <code>oiWalls</code> field.
     */
    public OptionsOiWalls getOiWalls() {
        return oiWalls;
    }

    /**
     * Top contracts by premium.
     */
    public List<OptionsUnusualContract> getUnusual() {
        return unusual;
    }

    /**
     * The ticker's row on today's intraday board.
     */
    public OptionsIntradayFlow getIntradayFlow() {
        return intradayFlow;
    }

    /**
     * Large prints for the ticker (one contract's fills clustered into a single order after the close)
     * in the latest published prints session, up to 25; <code>0</code> when it has none.
     */
    public Integer getLargePrintCount() {
        return largePrintCount;
    }

    /**
     * Highest percentile (0-100) among those prints, each print's premium against the ticker's own
     * trailing prints. Absent when none is scored.
     */
    public Double getLargestPrintPctl() {
        return largestPrintPctl;
    }

    /**
     * Where the intraday board lives and who can open it.
     */
    public OptionsCapabilities getCapabilities() {
        return capabilities;
    }

    /**
     * DELISTED marks a frozen last dossier; absent for listed or pending symbols.
     */
    public String getListingStatus() {
        return listingStatus;
    }

    /**
     * ISO day (YYYY-MM-DD) trading stopped; absent when the date is unknown.
     */
    public String getDelistedDate() {
        return delistedDate;
    }

    /**
     * Headline preview only: <code>context.ivRank1y</code> on a full dossier.
     */
    public Double getIvRank1y() {
        return ivRank1y;
    }

    /**
     * Headline preview only: <code>latest.atmIv</code> on a full dossier.
     */
    public Double getAtmIv() {
        return atmIv;
    }

    /**
     * Headline preview only: <code>latest.expectedMove1d</code> on a full dossier.
     */
    public Double getExpectedMove1d() {
        return expectedMove1d;
    }

    /**
     * Headline preview only: <code>latest.pcVol</code> on a full dossier.
     */
    public Double getPcVol() {
        return pcVol;
    }

    /**
     * Headline preview only: <code>context.pcVolPctl1y</code> on a full dossier.
     */
    public Double getPcVolPctl1y() {
        return pcVolPctl1y;
    }

    /**
     * Headline preview only: <code>oiWalls.maxPain</code> on a full dossier.
     */
    public Double getMaxPain() {
        return maxPain;
    }
}
