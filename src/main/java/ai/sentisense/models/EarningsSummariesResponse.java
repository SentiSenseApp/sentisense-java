package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * The response of <code>earnings().getSummaries()</code>: the usual <code>PreviewResponse</code>
 * envelope over a quarter array, plus the envelope <code>ticker</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EarningsSummariesResponse extends PreviewResponse<List<EarningsQuarter>> {
    @JsonProperty("ticker")
    private String ticker;

    /**
     * The listing the quarters' per-share figures (such as EPS highlights) are quoted for. Summaries
     * are stored under a company's primary share class, so <code>BRK-A</code> answers
     * <code>"BRK.B"</code> and <code>GOOG</code> answers <code>"GOOGL"</code>. Absent on older
     * responses.
     */
    public String getTicker() {
        return ticker;
    }
}
