package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Another 13F filer named on an institution detail, in <code>successor</code> and
 * <code>predecessors</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class InstitutionFilerRef extends ApiObject {
    @JsonProperty("filerCik")
    private String filerCik;
    @JsonProperty("displayName")
    private String displayName;
    @JsonProperty("urlSlug")
    private String urlSlug;

    /**
     * The <code>filerCik</code> field.
     */
    public String getFilerCik() {
        return filerCik;
    }

    /**
     * The <code>displayName</code> field.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * The <code>urlSlug</code> field.
     */
    public String getUrlSlug() {
        return urlSlug;
    }
}
