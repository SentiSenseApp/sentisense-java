package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Lightweight KPI metadata tuple. Returned by <code>client.stocks.getKpiTypes</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KpiTypeEntry extends ApiObject {
    @JsonProperty("id")
    private String id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("category")
    private String category;
    @JsonProperty("chartType")
    private String chartType;

    /**
     * The <code>id</code> field.
     */
    public String getId() {
        return id;
    }

    /**
     * The <code>name</code> field.
     */
    public String getName() {
        return name;
    }

    /**
     * The <code>category</code> field.
     */
    public String getCategory() {
        return category;
    }

    /**
     * The <code>chartType</code> field.
     */
    public String getChartType() {
        return chartType;
    }
}
