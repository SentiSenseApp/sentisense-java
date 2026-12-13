package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * The payload of {@code analyst().calledIt(...)}: the moves recorded for one ticker, newest first.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystCalledIt extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("count")
    private Integer count;
    @JsonProperty("moves")
    private List<AnalystCalledItMove> moves;

    /**
     * The ticker the moves belong to.
     *
     * @return the ticker
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * How many moves are returned.
     *
     * @return the count
     */
    public Integer getCount() {
        return count;
    }

    /**
     * The recorded moves, newest first.
     *
     * @return the moves
     */
    public List<AnalystCalledItMove> getMoves() {
        return moves;
    }
}
