package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Discovery envelope returned by <code>client.indexes().list()</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class IndexListResponse extends ApiObject {
    @JsonProperty("indexes")
    private List<IndexListing> indexes;

    /**
     * The <code>indexes</code> field.
     */
    public List<IndexListing> getIndexes() {
        return indexes;
    }
}
