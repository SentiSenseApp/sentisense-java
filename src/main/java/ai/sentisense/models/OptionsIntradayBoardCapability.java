package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Where the intraday options board lives and who can open it. Describes the board, not the data:
 * <code>apiData</code> is <code>false</code> because its rows are app-only.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OptionsIntradayBoardCapability extends ApiObject {
    @JsonProperty("available")
    private Boolean available;
    @JsonProperty("access")
    private String access;
    @JsonProperty("apiData")
    private Boolean apiData;
    @JsonProperty("delayMinutes")
    private Integer delayMinutes;
    @JsonProperty("url")
    private String url;

    /**
     * <code>true</code> when the app offers the board.
     */
    public Boolean getAvailable() {
        return available;
    }

    /**
     * Who can open the board in the app: <code>"signed_in_pro"</code> (any signed-in PRO account) or
     * <code>"power_user"</code> (an early-access group). New values may appear.
     */
    public String getAccess() {
        return access;
    }

    /**
     * <code>false</code>: the board's rows are app-only, and the API serves only the derived fields.
     */
    public Boolean getApiData() {
        return apiData;
    }

    /**
     * The board's data delay, in minutes.
     */
    public Integer getDelayMinutes() {
        return delayMinutes;
    }

    /**
     * The Options page in the app.
     */
    public String getUrl() {
        return url;
    }
}
