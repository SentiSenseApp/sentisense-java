package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/**
 * One closed US Eastern day of an event-counts response.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EventCountsDay extends ApiObject {
    @JsonProperty("date")
    private String date;
    @JsonProperty("headlines")
    private Integer headlines;
    @JsonProperty("classified")
    private Integer classified;
    @JsonProperty("noEvent")
    private Integer noEvent;
    @JsonProperty("withEvent")
    private Integer withEvent;
    @JsonProperty("categories")
    private Map<String, Integer> categories;

    /**
     * The day, <code>"YYYY-MM-DD"</code> (US Eastern).
     */
    public String getDate() {
        return date;
    }

    /**
     * News headlines tagged to the entity that day; on the market route, every news headline of
     * the day.
     */
    public Integer getHeadlines() {
        return headlines;
    }

    /**
     * Headlines our events model placed in a category or in no event.
     */
    public Integer getClassified() {
        return classified;
    }

    /**
     * Classified headlines that report no event.
     */
    public Integer getNoEvent() {
        return noEvent;
    }

    /**
     * <code>classified</code> minus <code>noEvent</code>, which is also the sum of
     * <code>categories</code>.
     */
    public Integer getWithEvent() {
        return withEvent;
    }

    /**
     * Headlines per category key, every key present, zero included.
     */
    public Map<String, Integer> getCategories() {
        return categories;
    }
}
