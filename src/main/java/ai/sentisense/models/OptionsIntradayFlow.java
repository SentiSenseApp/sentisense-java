package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A ticker's row on today's intraday options board, reduced to counts and the board's own clock.
 * It carries no contract symbol, strike, price or premium.
 *
 * <p>The board is rebuilt every 15 minutes during the session from 15-minute delayed chains; the
 * contract-level board itself is in the SentiSense app, not the API.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsIntradayFlow extends ApiObject {
    @JsonProperty("unusualCount")
    private Integer unusualCount;
    @JsonProperty("firstSeenEt")
    private String firstSeenEt;
    @JsonProperty("firstSeenAt")
    private Long firstSeenAt;
    @JsonProperty("flowPctl1y")
    private Double flowPctl1y;
    @JsonProperty("asOfEt")
    private String asOfEt;
    @JsonProperty("asOf")
    private Long asOf;
    @JsonProperty("live")
    private Boolean live;
    @JsonProperty("delayMinutes")
    private Integer delayMinutes;

    /**
     * Contracts on the ticker's row passing the unusual rule so far this session, up to 5.
     */
    public Integer getUnusualCount() {
        return unusualCount;
    }

    /**
     * Earliest board cycle that flagged one of them, <code>"HH:mm ET"</code>. Absent when none.
     */
    public String getFirstSeenEt() {
        return firstSeenEt;
    }

    /**
     * <code>firstSeenEt</code> as Unix epoch seconds.
     */
    public Long getFirstSeenAt() {
        return firstSeenAt;
    }

    /**
     * Percentile (0-100) of the ticker's intraday highlight contract against its own history. Present
     * only for highlighted tickers, and absent while that history holds fewer than 60 sessions.
     */
    public Double getFlowPctl1y() {
        return flowPctl1y;
    }

    /**
     * The board's snapshot time, <code>"HH:mm ET"</code>.
     */
    public String getAsOfEt() {
        return asOfEt;
    }

    /**
     * The same instant as Unix epoch seconds. Unlike the dossier's own <code>asOf</code>, which is an
     * ISO date, this one is a timestamp.
     */
    public Long getAsOf() {
        return asOf;
    }

    /**
     * <code>true</code> while the board updates during the session, <code>false</code> once it has
     * stopped.
     */
    public Boolean getLive() {
        return live;
    }

    /**
     * How far the board's chain data trails the market, in minutes.
     */
    public Integer getDelayMinutes() {
        return delayMinutes;
    }
}
