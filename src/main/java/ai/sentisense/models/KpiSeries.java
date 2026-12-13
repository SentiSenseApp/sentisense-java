package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * A single KPI time series for a company.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KpiSeries extends ApiObject {
    @JsonProperty("id")
    private String id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("category")
    private String category;
    @JsonProperty("unit")
    private String unit;
    @JsonProperty("displayFormat")
    private String displayFormat;
    @JsonProperty("chartType")
    private String chartType;
    @JsonProperty("values")
    private List<KpiDataPoint> values;
    @JsonProperty("sourceRef")
    private String sourceRef;
    @JsonProperty("discontinued")
    private Boolean discontinued;
    @JsonProperty("discontinuedNote")
    private String discontinuedNote;

    /**
     * Stable per-ticker identifier, e.g. "iphone_revenue".
     */
    public String getId() {
        return id;
    }

    /**
     * Human-readable name, e.g. "iPhone Revenue".
     */
    public String getName() {
        return name;
    }

    /**
     * Logical category, e.g. "product_revenue", "segment_revenue".
     */
    public String getCategory() {
        return category;
    }

    /**
     * Unit of measurement, e.g. "USD".
     */
    public String getUnit() {
        return unit;
    }

    /**
     * Display hint, e.g. "currency_abbreviated".
     */
    public String getDisplayFormat() {
        return displayFormat;
    }

    /**
     * Default chart type, e.g. "bar" or "line".
     */
    public String getChartType() {
        return chartType;
    }

    /**
     * Time-series data points.
     */
    public List<KpiDataPoint> getValues() {
        return values;
    }

    /**
     * Citation for the source filing.
     */
    public String getSourceRef() {
        return sourceRef;
    }

    /**
     * Set when the company has stopped reporting this metric.
     */
    public Boolean getDiscontinued() {
        return discontinued;
    }

    /**
     * Optional human-readable note about discontinuation.
     */
    public String getDiscontinuedNote() {
        return discontinuedNote;
    }
}
