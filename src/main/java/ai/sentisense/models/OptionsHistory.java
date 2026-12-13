package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * The daily-aggregate time series for one stock or ETF, from
 * <code>client.stocks().getOptionsHistory()</code>.
 *
 * <p><b>Unlike <code>getOptionsSummary</code>, this never answers with a null payload.</b> A ticker
 * outside the covered universe, an unknown symbol, and a covered ticker with nothing stored yet
 * all return this object with an empty <code>series</code>, so read the array's length rather than
 * null-checking the payload.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsHistory extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("window")
    private String window;
    @JsonProperty("series")
    private List<OptionsAggregate> series;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * Window the server actually served, which is not always the one you asked for: an unrecognised
     * request clamps to <code>"1y"</code>, and so does any request on a FREE key.
     */
    public String getWindow() {
        return window;
    }

    /**
     * Ascending by date, oldest first. Same shape as the dossier's <code>latest</code> aggregate.
     */
    public List<OptionsAggregate> getSeries() {
        return series;
    }
}
