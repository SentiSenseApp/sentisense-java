package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A named analyst, as referenced from a note.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalystRef extends ApiObject {
    @JsonProperty("slug")
    private String slug;
    @JsonProperty("name")
    private String name;

    /**
     * Addresses <code>analyst().profile(slug)</code> and <code>analyst().calls(slug)</code>.
     * <code>null</code> when we hold no profile for the named analyst; the <code>name</code> is still
     * returned.
     */
    public String getSlug() {
        return slug;
    }

    /**
     * The <code>name</code> field.
     */
    public String getName() {
        return name;
    }
}
