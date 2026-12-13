package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One fiscal quarter of the earnings analysis report, from
 * <code>client.earnings().getSummaries()</code>.
 *
 * <p>The wire shape depends on the caller's tier, so branch on the envelope's <code>isPreview</code>
 * rather than on field presence. <code>fiscalPeriod</code>, <code>reportDate</code>,
 * <code>headline</code>, <code>hasTranscript</code>, <code>generatedAt</code> and
 * <code>source</code> arrive on both tiers.
 *
 * <p>PRO adds the bodies: <code>summaryMd</code>, the full <code>kpiHighlights</code>,
 * <code>guidance</code>, <code>transcriptSummaryMd</code>, <code>transcriptHighlights</code>,
 * <code>transcriptGeneratedAt</code> and <code>sources</code>.
 *
 * <p>The FREE preview replaces those bodies with shape: up to two <code>kpiHighlights</code> cards
 * (without <code>yoy</code>) plus <code>kpiHighlightCount</code>, the section titles in
 * <code>summaryTopics</code> and <code>transcriptTopics</code>, and <code>hasGuidance</code> with
 * <code>guidanceDirection</code> in place of the guidance language. It never carries a body, a KPI
 * history, or a guidance figure.
 *
 * <p>Absence is explicit: a quarter with no call summary sets <code>hasTranscript</code> to
 * <code>false</code> rather than dropping the concept, so a client can say "no call summary yet"
 * instead of rendering nothing.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarningsQuarter extends ApiObject {
    @JsonProperty("fiscalPeriod")
    private String fiscalPeriod;
    @JsonProperty("reportDate")
    private String reportDate;
    @JsonProperty("headline")
    private String headline;
    @JsonProperty("hasTranscript")
    private Boolean hasTranscript;
    @JsonProperty("generatedAt")
    private Long generatedAt;
    @JsonProperty("source")
    private String source;
    @JsonProperty("summaryMd")
    private String summaryMd;
    @JsonProperty("kpiHighlights")
    private List<EarningsKpiHighlight> kpiHighlights;
    @JsonProperty("guidance")
    private String guidance;
    @JsonProperty("transcriptSummaryMd")
    private String transcriptSummaryMd;
    @JsonProperty("transcriptHighlights")
    private List<EarningsKpiHighlight> transcriptHighlights;
    @JsonProperty("transcriptGeneratedAt")
    private Long transcriptGeneratedAt;
    @JsonProperty("sources")
    private List<EarningsSource> sources;
    @JsonProperty("kpiHighlightCount")
    private Integer kpiHighlightCount;
    @JsonProperty("summaryTopics")
    private List<String> summaryTopics;
    @JsonProperty("transcriptTopics")
    private List<String> transcriptTopics;
    @JsonProperty("hasGuidance")
    private Boolean hasGuidance;
    @JsonProperty("guidanceDirection")
    private String guidanceDirection;

    /**
     * Display fiscal period, e.g. <code>"Q2 FY2026"</code>.
     */
    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    /**
     * Date the results were reported, ISO calendar day <code>"YYYY-MM-DD"</code>.
     */
    public String getReportDate() {
        return reportDate;
    }

    /**
     * One-line editorial summary of the quarter.
     */
    public String getHeadline() {
        return headline;
    }

    /**
     * True when a summary of the earnings call exists for this quarter.
     */
    public Boolean getHasTranscript() {
        return hasTranscript;
    }

    /**
     * When the quarter summary was generated, epoch seconds.
     */
    public Long getGeneratedAt() {
        return generatedAt;
    }

    /**
     * Provenance of the quarter summary.
     */
    public String getSource() {
        return source;
    }

    /**
     * PRO: markdown body summarizing the reported results.
     */
    public String getSummaryMd() {
        return summaryMd;
    }

    /**
     * PRO carries the full set; a preview carries up to two cards without <code>yoy</code>.
     */
    public List<EarningsKpiHighlight> getKpiHighlights() {
        return kpiHighlights;
    }

    /**
     * PRO: forward-guidance language as reported. Absent when the quarter carries none.
     */
    public String getGuidance() {
        return guidance;
    }

    /**
     * PRO: markdown body summarizing the call. Absent when <code>hasTranscript</code> is false.
     */
    public String getTranscriptSummaryMd() {
        return transcriptSummaryMd;
    }

    /**
     * PRO: call-specific highlights. Absent when there is no call summary.
     */
    public List<EarningsKpiHighlight> getTranscriptHighlights() {
        return transcriptHighlights;
    }

    /**
     * PRO: when the call summary was generated, epoch seconds. Can post-date <code>generatedAt</code>.
     */
    public Long getTranscriptGeneratedAt() {
        return transcriptGeneratedAt;
    }

    /**
     * PRO: citations backing the quarter.
     */
    public List<EarningsSource> getSources() {
        return sources;
    }

    /**
     * Preview: how many KPI cards the full quarter carries.
     */
    public Integer getKpiHighlightCount() {
        return kpiHighlightCount;
    }

    /**
     * Preview: section titles of the summary, never body text.
     */
    public List<String> getSummaryTopics() {
        return summaryTopics;
    }

    /**
     * Preview: section titles of the call summary, never body text.
     */
    public List<String> getTranscriptTopics() {
        return transcriptTopics;
    }

    /**
     * Preview: whether the quarter carries guidance at all.
     */
    public Boolean getHasGuidance() {
        return hasGuidance;
    }

    /**
     * Preview: the direction only, in place of the guidance language.
     */
    public String getGuidanceDirection() {
        return guidanceDirection;
    }
}
