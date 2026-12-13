package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One filter leg. Filters are ANDed together; there is no OR, so run two screens and merge.
 *
 * <p>Identify the field with <code>fieldName</code>. The curated plans from
 * <code>client.screener().screens()</code> use the older <code>field</code> key instead, and both
 * are accepted on the way in, so read either when inspecting a plan you did not build yourself.
 *
 * <p>Numeric ops take <code>value</code>; <code>IN</code> / <code>NOT_IN</code> take
 * <code>values</code> and are only meaningful on the ETF universe's string fields.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ScreenerFilter extends ApiObject {
    @JsonProperty("fieldName")
    private String fieldName;
    @JsonProperty("field")
    private String field;
    @JsonProperty("op")
    private String op;
    @JsonProperty("value")
    private Double value;
    @JsonProperty("values")
    private List<String> values;

    /** Creates an empty ScreenerFilter to fill with the setters below. */
    public ScreenerFilter() {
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
    public ScreenerFilter fieldName(String fieldName) {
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
    public ScreenerFilter field(String field) {
        this.field = field;
        return this;
    }

    /**
     * The <code>op</code> field.
     */
    public String getOp() {
        return op;
    }

    /**
     * Sets <code>op</code>.
     *
     * @param op the new value
     * @return this object, for chaining
     */
    public ScreenerFilter op(String op) {
        this.op = op;
        return this;
    }

    /**
     * The <code>value</code> field.
     */
    public Double getValue() {
        return value;
    }

    /**
     * Sets <code>value</code>.
     *
     * @param value the new value
     * @return this object, for chaining
     */
    public ScreenerFilter value(Double value) {
        this.value = value;
        return this;
    }

    /**
     * The <code>values</code> field.
     */
    public List<String> getValues() {
        return values;
    }

    /**
     * Sets <code>values</code>.
     *
     * @param values the new value
     * @return this object, for chaining
     */
    public ScreenerFilter values(List<String> values) {
        this.values = values;
        return this;
    }
}
