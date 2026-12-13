package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Daily news event counts, from <code>newsSignals().getEventCounts()</code> and
 * <code>newsSignals().getMarketEventCounts()</code>. Today is never served, and a day not counted
 * yet is absent from <code>days</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class EventCounts extends ApiObject {
    @JsonProperty("entity")
    private String entity;
    @JsonProperty("from")
    private String from;
    @JsonProperty("to")
    private String to;
    @JsonProperty("asOf")
    private String asOf;
    @JsonProperty("timezone")
    private String timezone;
    @JsonProperty("coverageStart")
    private String coverageStart;
    @JsonProperty("categories")
    private List<EventCategory> categories;
    @JsonProperty("days")
    private List<EventCountsDay> days;

    /**
     * The entity as sent, or <code>"market"</code> on the market route.
     */
    public String getEntity() {
        return entity;
    }

    /**
     * First day of the window, <code>"YYYY-MM-DD"</code>: the one asked for, or on a free preview
     * the first of the last 7 closed days.
     */
    public String getFrom() {
        return from;
    }

    /**
     * Last day of the window, <code>"YYYY-MM-DD"</code>: yesterday when a later day was asked for.
     */
    public String getTo() {
        return to;
    }

    /**
     * Newest day in <code>days</code>, <code>"YYYY-MM-DD"</code>; <code>null</code> when no day is
     * served.
     */
    public String getAsOf() {
        return asOf;
    }

    /**
     * <code>"America/New_York"</code>, the calendar the days are counted in.
     */
    public String getTimezone() {
        return timezone;
    }

    /**
     * The day coverage starts for this entity, <code>"YYYY-MM-DD"</code>, sent when the window
     * begins before it: <code>days</code> then starts on it, and is empty if the whole window falls
     * before it. <code>null</code> when the window starts on or after it.
     */
    public String getCoverageStart() {
        return coverageStart;
    }

    /**
     * The categories, in display order.
     */
    public List<EventCategory> getCategories() {
        return categories;
    }

    /**
     * One entry per counted day, oldest first. Every counted day in the window is listed, zero
     * counts included.
     */
    public List<EventCountsDay> getDays() {
        return days;
    }
}
