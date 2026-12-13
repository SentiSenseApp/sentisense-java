package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Base class of every response model.
 *
 * <p>Models are forward compatible: a field the API sends that this version of the SDK does not
 * declare never fails decoding. It is kept, and is readable through
 * {@link #getAdditionalProperties()}, so a new API field is usable the day it ships.
 *
 * <p>Every declared field can be absent or {@code null}; check before doing arithmetic with it.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonAutoDetect(
        fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE,
        isGetterVisibility = JsonAutoDetect.Visibility.NONE,
        setterVisibility = JsonAutoDetect.Visibility.NONE,
        creatorVisibility = JsonAutoDetect.Visibility.NONE)
public abstract class ApiObject {
    private static final ObjectMapper PRINTER = new ObjectMapper();

    private final transient Map<String, Object> additionalProperties = new LinkedHashMap<>();

    /** Creates an empty model. */
    protected ApiObject() {}

    /**
     * Fields the API sent that this model does not declare, by wire name, in the order they
     * arrived. Values are plain JSON values: {@code Map}, {@code List}, {@code String},
     * {@code Number}, {@code Boolean} or {@code null}.
     *
     * @return an unmodifiable view, empty when every field was declared
     */
    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    /**
     * One undeclared field by its wire name.
     *
     * @param name the field name as sent on the wire
     * @return the value, or {@code null} when absent
     */
    public Object getAdditionalProperty(String name) {
        return additionalProperties.get(name);
    }

    @JsonAnySetter
    void putAdditionalProperty(String name, Object value) {
        additionalProperties.put(name, value);
    }

    /** The model as JSON, declared and undeclared fields alike. */
    @Override
    public String toString() {
        try {
            return PRINTER.writeValueAsString(this);
        } catch (JsonProcessingException e) {
            return getClass().getSimpleName() + "{unprintable}";
        }
    }
}
