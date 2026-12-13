package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One ticker's intraday options series for one session, from
 * <code>client.stocks().getOptionsIntradayHistory()</code>, oldest cycle first.
 *
 * <p>The board is rebuilt every 15 minutes from 15-minute delayed chains, from 09:45 to 16:15 ET, so
 * a full session holds 27 cycles. A ticker appears only on the cycles where it was on the board,
 * so <code>series</code> can be shorter than <code>cycles</code> and the gaps show in each point's
 * <code>cycle</code> and <code>asOf</code>.
 *
 * <p><b>No data is an empty <code>series</code>, not a null payload.</b> A weekend, a holiday, a
 * session from before the history was kept, a ticker outside the board and an unknown symbol all
 * answer with this object and nothing in <code>series</code>. The payload is <code>null</code>
 * only on a FREE key's <code>PRO_REQUIRED</code> preview.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsIntradayHistory extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("session")
    private String session;
    @JsonProperty("live")
    private Boolean live;
    @JsonProperty("delayMinutes")
    private Integer delayMinutes;
    @JsonProperty("cycles")
    private Integer cycles;
    @JsonProperty("missingCycles")
    private List<Integer> missingCycles;
    @JsonProperty("series")
    private List<OptionsIntradayPoint> series;

    /**
     * Canonical ticker.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * The trading session served, ISO date (Eastern).
     */
    public String getSession() {
        return session;
    }

    /**
     * <code>true</code> while that session's board is still updating (today, before the close);
     * <code>false</code> for a completed or past session.
     */
    public Boolean getLive() {
        return live;
    }

    /**
     * How far the chain data behind each point trails the market, in minutes.
     */
    public Integer getDelayMinutes() {
        return delayMinutes;
    }

    /**
     * Number of stored cycles in the session. <code>series</code> has fewer points when the ticker was
     * not on the intraday board for some of them.
     */
    public Integer getCycles() {
        return cycles;
    }

    /**
     * Cycles of the session with no stored history, ascending: a cycle that published no board, or one
     * whose history was lost. This ticker's numbers at those cycles are unknown, not zero. Omitted
     * when there are none.
     */
    public List<Integer> getMissingCycles() {
        return missingCycles;
    }

    /**
     * One point per cycle that carried this ticker, oldest first.
     */
    public List<OptionsIntradayPoint> getSeries() {
        return series;
    }
}
