package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Sort spec. Nulls sort last regardless of direction.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ScreenerSort extends ApiObject {
    @JsonProperty("fieldName")
    private String fieldName;
    @JsonProperty("field")
    private String field;
    @JsonProperty("dir")
    private String dir;

    /** Creates an empty ScreenerSort to fill with the setters below. */
    public ScreenerSort() {
    }

    /**
     * The <code>fieldName</code> field.
     */
    public String getFieldName() {
        return fieldName;
    }

    /**
     * Sets <code>fieldName</code>.
     *
     * @param fieldName the new value
     * @return this object, for chaining
     */
    public ScreenerSort fieldName(String fieldName) {
        this.fieldName = fieldName;
        return this;
    }

    /**
     * Legacy field key, as emitted by the curated screens.
     */
    public String getField() {
        return field;
    }

    /**
     * Sets <code>field</code>.
     *
     * @param field the new value
     * @return this object, for chaining
     */
    public ScreenerSort field(String field) {
        this.field = field;
        return this;
    }

    /**
     * The <code>dir</code> field.
     */
    public String getDir() {
        return dir;
    }

    /**
     * Sets <code>dir</code>.
     *
     * @param dir the new value
     * @return this object, for chaining
     */
    public ScreenerSort dir(String dir) {
        this.dir = dir;
        return this;
    }
}
