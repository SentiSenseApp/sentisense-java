package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * A server-side shortlist of the quarter's significant position changes, so a caller paging
 * through thousands of rows does not have to fetch them all to find the movers.
 *
 * <p>Scoped to the whole ticker, not to the page you asked for: the same values come back whatever
 * <code>limit</code> and <code>offset</code> you send. The server picks both the threshold behind
 * <code>count</code> and the ranking behind <code>top</code>, and neither is part of the API
 * contract, so treat this as a display aid and re-derive anything you need to sort or filter on
 * from <code>holders</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class HolderNotableChanges extends ApiObject {
    @JsonProperty("count")
    private Integer count;
    @JsonProperty("top")
    private List<Holder> top;

    /**
     * How many holders the server judged to have changed significantly this quarter.
     */
    public Integer getCount() {
        return count;
    }

    /**
     * The shortlist itself, already ranked. Same row shape as <code>holders</code>.
     */
    public List<Holder> getTop() {
        return top;
    }
}
