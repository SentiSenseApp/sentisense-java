package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Both field catalogs, returned by <code>client.screener().fields()</code>.
 *
 * <p><code>stock</code> backs <code>Screener.run</code>; <code>etf</code> backs
 * <code>Screener.runEtfs</code>. The two universes do not share a field vocabulary, so a name from
 * one is not valid in the other.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ScreenerFieldCatalog extends ApiObject {
    @JsonProperty("stock")
    private List<ScreenerFieldDescriptor> stock;
    @JsonProperty("etf")
    private List<ScreenerFieldDescriptor> etf;

    /**
     * The <code>stock</code> field.
     */
    public List<ScreenerFieldDescriptor> getStock() {
        return stock;
    }

    /**
     * The <code>etf</code> field.
     */
    public List<ScreenerFieldDescriptor> getEtf() {
        return etf;
    }
}
