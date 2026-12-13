package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/**
 * One period of filed financial statement data from <code>stocks().getFundamentals()</code>.
 *
 * <p>The index signature is deliberate: the response carries the full income statement, balance
 * sheet, and cash flow line items, and more are added over time, so every field is reachable
 * whether or not it is typed here. The cash-flow block below is typed because its sign and
 * relationships are easy to get wrong.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Fundamentals extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("reportedCurrency")
    private String reportedCurrency;
    @JsonProperty("operatingCashFlow")
    private Double operatingCashFlow;
    @JsonProperty("investingCashFlow")
    private Double investingCashFlow;
    @JsonProperty("financingCashFlow")
    private Double financingCashFlow;
    @JsonProperty("capitalExpenditure")
    private Double capitalExpenditure;
    @JsonProperty("freeCashFlow")
    private Double freeCashFlow;
    @JsonProperty("epsBasic")
    private Double epsBasic;
    @JsonProperty("epsDiluted")
    private Double epsDiluted;
    @JsonProperty("epsBasisRepair")
    private EpsBasisRepair epsBasisRepair;
    @JsonProperty("bottomLineNetIncome")
    private Double bottomLineNetIncome;
    @JsonProperty("weightedAverageSharesBasic")
    private Double weightedAverageSharesBasic;
    @JsonProperty("weightedAverageSharesDiluted")
    private Double weightedAverageSharesDiluted;
    @JsonProperty("sharesOutstanding")
    private Double sharesOutstanding;
    @JsonProperty("source")
    private String source;
    @JsonProperty("sourceRef")
    private String sourceRef;
    @JsonProperty("secFiled")
    private String secFiled;
    @JsonProperty("lineSources")
    private Map<String, FundamentalsLineSource> lineSources;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The currency the filer reports in ("USD", "KRW", "EUR", ...). Statement figures are as reported
     * in this currency and are never converted to US dollars: foreign companies listed as ADRs file in
     * their home currency while their listed share price is in USD. Absent means the currency is
     * unknown, not implicitly USD. For non-USD filers the API serves <code>peRatio</code>,
     * <code>psRatio</code>, and <code>pbRatio</code> as <code>null</code> on purpose (a USD price over
     * a home-currency per-share figure is a unit mismatch); do not recompute them client-side.
     */
    public String getReportedCurrency() {
        return reportedCurrency;
    }

    /**
     * Net cash from operating activities, in the reporting currency (see
     * <code>reportedCurrency</code>).
     */
    public Double getOperatingCashFlow() {
        return operatingCashFlow;
    }

    /**
     * Net cash from investing activities, in the reporting currency.
     */
    public Double getInvestingCashFlow() {
        return investingCashFlow;
    }

    /**
     * Net cash from financing activities, in the reporting currency.
     */
    public Double getFinancingCashFlow() {
        return financingCashFlow;
    }

    /**
     * Capital expenditure, in the reporting currency, signed as filed: normally NEGATIVE, because it
     * is an outflow. Take the absolute value before treating it as a magnitude.
     */
    public Double getCapitalExpenditure() {
        return capitalExpenditure;
    }

    /**
     * Free cash flow, in the reporting currency: <code>operatingCashFlow -
     * Math.abs(capitalExpenditure)</code>.
     *
     * <p><code>null</code> rather than a guess when the period's capital expenditure is not available, so
     * a screen for positive free cash flow can never match on a fabricated number. Do not substitute
     * <code>operatingCashFlow + investingCashFlow</code>: investing cash flow also carries
     * marketable-securities and acquisition activity, which for a company holding a large securities
     * portfolio is wrong by billions and can flip the sign.
     */
    public Double getFreeCashFlow() {
        return freeCashFlow;
    }

    /**
     * Basic earnings per share. Always the basic figure, on every data source, unlike
     * <code>eps</code>, whose basis depends on which source served the row.
     */
    public Double getEpsBasic() {
        return epsBasic;
    }

    /**
     * Diluted earnings per share. <code>null</code> when the provider reports no diluted figure.
     */
    public Double getEpsDiluted() {
        return epsDiluted;
    }

    /**
     * Present when this row's EPS was restated, and <code>null</code> on almost every row.
     *
     * <p>Per-period EPS is served as the provider reports it, and is restated for a small list of named
     * issuers and nowhere else. A provider that restates a company's share counts for a split but
     * leaves some older rows' EPS on the pre-split basis produces rows that contradict themselves;
     * where that has been checked against the company's own filing, the EPS on the affected rows is
     * divided by the split ratio so it agrees with the share count beside it. Share counts and net
     * income are never changed.
     *
     * <p><code>null</code> means no EPS repair was applied to this row. It does NOT mean the row's EPS
     * and share count are known to be on the same basis: an unlisted issuer, a row whose figures did
     * not qualify, and a row whose split history could not be read all carry <code>null</code>.
     *
     * <p>This marker describes per-period EPS only. The repair never changes <code>epsTTM</code> or the
     * other trailing-twelve-month figures, and the marker never describes a trailing adjustment: those
     * are assembled separately, and whether they carry a split adjustment of their own depends on
     * which source served them.
     */
    public EpsBasisRepair getEpsBasisRepair() {
        return epsBasisRepair;
    }

    /**
     * The provider's bottom-line income line, which can differ from <code>netIncome</code> in size and
     * in sign. Published as the provider states it; it is not promised to reconcile with either EPS
     * field, and neither is <code>netIncome</code>.
     */
    public Double getBottomLineNetIncome() {
        return bottomLineNetIncome;
    }

    /**
     * Basic weighted-average shares for the period. An average ACROSS the period, not a count at
     * period end, so it is not a correct input to a market capitalisation or a book value per share.
     * <code>null</code> when the provider reports none.
     */
    public Double getWeightedAverageSharesBasic() {
        return weightedAverageSharesBasic;
    }

    /**
     * Diluted weighted-average shares for the period. Same caveat as the basic count: it is an average
     * across the period, not a period-end count. <code>null</code> when the provider reports none.
     */
    public Double getWeightedAverageSharesDiluted() {
        return weightedAverageSharesDiluted;
    }

    /**
     * Use <code>weightedAverageSharesDiluted</code> or <code>weightedAverageSharesBasic</code>, and
     * handle <code>null</code>, which now means the provider did not report that count instead of
     * silently substituting the other one. Reading <code>weightedAverageSharesDiluted</code> and
     * falling back to <code>weightedAverageSharesBasic</code> when null reproduces the
     * statement-history form of the old field, which is what most callers were reading; it does not
     * reproduce the rows that carried no value, nor the market-capitalisation-derived estimate on the
     * latest snapshot.
     * @deprecated Stops being populated on 2026-12-15. Despite the name this is never a period-end shares-outstanding count, and it means different things on different rows: a diluted weighted average, a basic weighted average where no diluted figure exists, or an estimate derived from market capitalisation. It is being retired rather than redefined because no single definition would be true of every row it has already served.
     */
    @Deprecated
    public Double getSharesOutstanding() {
        return sharesOutstanding;
    }

    /**
     * Where the period's statement lines came from: <code>"SEC"</code> when at least one line comes
     * from the company's own SEC filing, <code>"CURATED"</code> when a reviewed correction set the
     * row, and <code>""</code> (an empty string) when no line comes from the company's SEC filing.
     *
     * <p>This and the three fields below are present only on a period served from an SEC-backed record,
     * and absent (not null) on every other period. A period that carries them today may not tomorrow.
     * When they are absent the row does not say which source served it.
     */
    public String getSource() {
        return source;
    }

    /**
     * SEC accession number (<code>0000000000-00-000000</code>) of the newest filing behind the
     * period's SEC-sourced lines. Present only when <code>lineSources</code> is.
     */
    public String getSourceRef() {
        return sourceRef;
    }

    /**
     * ISO date <code>"YYYY-MM-DD"</code> the <code>sourceRef</code> filing was filed. Present only
     * when <code>lineSources</code> is.
     */
    public String getSecFiled() {
        return secFiled;
    }

    /**
     * The statement lines read from the company's SEC filing, keyed by field name, for example
     * <code>lineSources.revenue</code>. A line not listed came from the data provider. Absent when no
     * line on the period is SEC-sourced. Where two sources disagree on a line, prefer the SEC-sourced
     * one. Lines read from the filing are served as filed, in whole units.
     */
    public Map<String, FundamentalsLineSource> getLineSources() {
        return lineSources;
    }
}
