package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Stock with company name and entity metadata.
 *
 * <p>The API names the company in two fields: <code>simpleName</code> is the short display name
 * ("Agilent") and <code>companyName</code> is the legal name ("Agilent Technologies, Inc.").
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StockDetail extends ApiObject {
    @JsonProperty("ticker")
    private String ticker;
    @JsonProperty("name")
    private String name;
    @JsonProperty("simpleName")
    private String simpleName;
    @JsonProperty("companyName")
    private String companyName;
    @JsonProperty("kbEntityId")
    private String kbEntityId;
    @JsonProperty("urlSlug")
    private String urlSlug;
    @JsonProperty("brandColor")
    private String brandColor;
    @JsonProperty("socialDominance")
    private StockSocialDominance socialDominance;
    @JsonProperty("shareClasses")
    private List<ShareClass> shareClasses;

    /**
     * The <code>ticker</code> field.
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * @deprecated The API never sends this field. The client fills it from <code>simpleName</code>, or <code>companyName</code> when that is empty; read <code>simpleName</code> or <code>companyName</code> instead.
     */
    @Deprecated
    public String getName() {
        return name;
    }

    /**
     * Short display name, e.g. "Agilent".
     */
    public String getSimpleName() {
        return simpleName;
    }

    /**
     * Legal name, e.g. "Agilent Technologies, Inc.".
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * The <code>kbEntityId</code> field.
     */
    public String getKbEntityId() {
        return kbEntityId;
    }

    /**
     * The <code>urlSlug</code> field.
     */
    public String getUrlSlug() {
        return urlSlug;
    }

    /**
     * Brand hex colour. Null for roughly two thirds of the universe.
     */
    public String getBrandColor() {
        return brandColor;
    }

    /**
     * The <code>socialDominance</code> field.
     */
    public StockSocialDominance getSocialDominance() {
        return socialDominance;
    }

    /**
     * Present only on the row of a company whose separately listed classes are tracked as one company:
     * every class, primary first (the <code>GOOGL</code> row lists <code>GOOGL</code> then
     * <code>GOOG</code>). Those other classes have no row of their own. Absent on every other row.
     */
    public List<ShareClass> getShareClasses() {
        return shareClasses;
    }
}
