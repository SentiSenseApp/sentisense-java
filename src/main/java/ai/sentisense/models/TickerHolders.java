package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Institutional ownership for one ticker: the <code>data</code> payload of
 * <code>institutional().getHolders()</code>, which returns
 * <code>PreviewResponse&lt;TickerHolders&gt;</code>. The holder rows are in <code>holders</code>,
 * so read them as <code>result.data.holders</code> (two levels down), alongside ticker-level
 * totals like <code>holderCount</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TickerHolders extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("reportDate")
    private String reportDate;
    @JsonProperty("selection")
    private OwnershipSelection selection;
    @JsonProperty("earlyFilersStatus")
    private String earlyFilersStatus;
    @JsonProperty("earlyFilers")
    private EarlyFilers earlyFilers;
    @JsonProperty("totalInstitutionalShares")
    private Double totalInstitutionalShares;
    @JsonProperty("totalInstitutionalValue")
    private Double totalInstitutionalValue;
    @JsonProperty("holderCount")
    private Integer holderCount;
    @JsonProperty("holders")
    private List<Holder> holders;
    @JsonProperty("returnedCount")
    private Integer returnedCount;
    @JsonProperty("offset")
    private Integer offset;
    @JsonProperty("notableChanges")
    private HolderNotableChanges notableChanges;
    @JsonProperty("notableHolders")
    private List<NotableHolder> notableHolders;
    @JsonProperty("notableHoldersScope")
    private String notableHoldersScope;
    @JsonProperty("comparisonReportDate")
    private String comparisonReportDate;
    @JsonProperty("comparisonStatus")
    private String comparisonStatus;

    /**
     * The security this roster is for, per share class, in SentiSense's spelling. 13F filings report
     * each share class under its own CUSIP, so <code>GOOG</code> is Alphabet's Class C roster and
     * <code>GOOGL</code> its Class A roster. It can differ from the ticker you requested:
     * <code>BRKB</code> gives <code>BRK.B</code>, and a recognized former ticker gives the company's
     * current one. It is not the raw 13F key the filings are recorded under. The rosters of two share
     * classes are separate and must not be added together as the issuer's holders.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The <code>companyName</code> field.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * The quarter actually served (ISO date).
     */
    public String getReportDate() {
        return reportDate;
    }

    /**
     * How the quarter was chosen, and whether it trails the market's newest eligible one.
     */
    public OwnershipSelection getSelection() {
        return selection;
    }

    /**
     * <code>AVAILABLE</code> when <code>earlyFilers</code> is present, <code>NONE</code> when no newer
     * filing quarter is observed, <code>UNAVAILABLE</code> when that supplementary read failed. The
     * selected quarter's holders are served either way.
     */
    public String getEarlyFilersStatus() {
        return earlyFilersStatus;
    }

    /**
     * A newer quarter still filing for this ticker. Sent only when <code>earlyFilersStatus</code> is
     * <code>AVAILABLE</code>.
     */
    public EarlyFilers getEarlyFilers() {
        return earlyFilers;
    }

    /**
     * The <code>totalInstitutionalShares</code> field.
     */
    public Double getTotalInstitutionalShares() {
        return totalInstitutionalShares;
    }

    /**
     * The <code>totalInstitutionalValue</code> field.
     */
    public Double getTotalInstitutionalValue() {
        return totalInstitutionalValue;
    }

    /**
     * Every institutional holder of this ticker for the quarter, ignoring any paging.
     */
    public Integer getHolderCount() {
        return holderCount;
    }

    /**
     * The <code>holders</code> field.
     */
    public List<Holder> getHolders() {
        return holders;
    }

    /**
     * Rows actually returned in <code>holders</code>. Sent only when you passed <code>limit</code>, so
     * use <code>holders.length</code> if you need a count that is always there. On the last page it is
     * smaller than the <code>limit</code> you asked for, which is how you know to stop.
     */
    public Integer getReturnedCount() {
        return returnedCount;
    }

    /**
     * Row offset these <code>holders</code> start at, echoing the request. Sent only when you passed
     * <code>limit</code>; the unpaged response omits it rather than sending 0.
     */
    public Integer getOffset() {
        return offset;
    }

    /**
     * Ticker-wide summary of the quarter's biggest position changes. Sent only when you passed
     * <code>limit</code>, since it exists to spare a paging caller a full scan.
     */
    public HolderNotableChanges getNotableChanges() {
        return notableChanges;
    }

    /**
     * Well-known institutions holding a positive position, matched against the selected quarter's full
     * roster rather than the returned page. Free keys get up to five names and identifiers; it does
     * not expand the <code>holders</code> preview. Omitted when the full-roster lookup is unavailable;
     * an empty array means a verified search found none.
     */
    public List<NotableHolder> getNotableHolders() {
        return notableHolders;
    }

    /**
     * <code>full_roster</code> when <code>notableHolders</code> was checked against the quarter's full
     * roster.
     */
    public String getNotableHoldersScope() {
        return notableHoldersScope;
    }

    /**
     * The immediately preceding calendar quarter targeted for share-change comparisons (ISO date). Can
     * be present while <code>comparisonStatus</code> reads unavailable or incomplete.
     */
    public String getComparisonReportDate() {
        return comparisonReportDate;
    }

    /**
     * Conservative summary across the whole response. A holder can still carry valid changes while
     * this reads incomplete, so check each row's <code>Holder.comparisonStatus</code>.
     */
    public String getComparisonStatus() {
        return comparisonStatus;
    }
}
