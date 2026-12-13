package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * The <code>data</code> payload of the member discovery directory.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PoliticianDirectory extends ApiObject {
    @JsonProperty("totalCount")
    private Integer totalCount;
    @JsonProperty("members")
    private List<PoliticianDirectoryEntry> members;

    /**
     * Total members matching the filter, before pagination.
     */
    public Integer getTotalCount() {
        return totalCount;
    }

    /**
     * The <code>members</code> field.
     */
    public List<PoliticianDirectoryEntry> getMembers() {
        return members;
    }
}
