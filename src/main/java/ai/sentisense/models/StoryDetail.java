package ai.sentisense.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * The full detail of one story, from <code>documents().getStoryDetail()</code>: a flat object, not
 * a preview envelope.
 *
 * <p>The text fields are AI-written markdown. <code>narrativeBody</code> cites its sources as
 * <code>[docN]</code>, which <code>citationLinks</code> maps to article URLs.
 * <code>bullishView</code> and <code>bearishView</code> are <code>""</code> when the sources hold
 * no case on that side, never <code>null</code>.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class StoryDetail extends ApiObject {
    @JsonProperty("id")
    private String id;
    @JsonProperty("createdAt")
    private Long createdAt;
    @JsonProperty("lastUpdatedAt")
    private Long lastUpdatedAt;
    @JsonProperty("title")
    private String title;
    @JsonProperty("summarizedContent")
    private String summarizedContent;
    @JsonProperty("narrativeBody")
    private String narrativeBody;
    @JsonProperty("bullishView")
    private String bullishView;
    @JsonProperty("bearishView")
    private String bearishView;
    @JsonProperty("aspectPerspectives")
    private List<StoryAspectPerspective> aspectPerspectives;
    @JsonProperty("citationLinks")
    private Map<String, String> citationLinks;
    @JsonProperty("averageSentiment")
    private Double averageSentiment;
    @JsonProperty("momentumScore")
    private Double momentumScore;
    @JsonProperty("aiConfidence")
    private Double aiConfidence;
    @JsonProperty("clusterSize")
    private Integer clusterSize;
    @JsonProperty("sourcesList")
    private List<String> sourcesList;
    @JsonProperty("primaryCategory")
    private String primaryCategory;
    @JsonProperty("primaryEventType")
    private String primaryEventType;
    @JsonProperty("eventTypes")
    private List<StoryEventTypeShare> eventTypes;
    @JsonProperty("publishersList")
    private List<String> publishersList;
    @JsonProperty("primaryPublisher")
    private String primaryPublisher;
    @JsonProperty("topPublishers")
    private List<String> topPublishers;
    @JsonProperty("tickers")
    private List<String> tickers;
    @JsonProperty("displayTickers")
    private List<String> displayTickers;
    @JsonProperty("primaryEntityNames")
    private List<String> primaryEntityNames;
    @JsonProperty("relatedEntities")
    private List<StoryRelatedEntity> relatedEntities;
    @JsonProperty("archived")
    private Boolean archived;
    @JsonProperty("totalDocuments")
    private Integer totalDocuments;
    @JsonProperty("storySource")
    private String storySource;
    @JsonProperty("isLive")
    private Boolean isLive;
    @JsonProperty("timeline")
    private List<StoryTimelineEntry> timeline;

    /**
     * The <code>id</code> field.
     */
    public String getId() {
        return id;
    }

    /**
     * When the cluster was created, Unix milliseconds.
     */
    public Long getCreatedAt() {
        return createdAt;
    }

    /**
     * Last content update, Unix milliseconds.
     */
    public Long getLastUpdatedAt() {
        return lastUpdatedAt;
    }

    /**
     * The <code>title</code> field.
     */
    public String getTitle() {
        return title;
    }

    /**
     * The <code>summarizedContent</code> field.
     */
    public String getSummarizedContent() {
        return summarizedContent;
    }

    /**
     * The <code>narrativeBody</code> field.
     */
    public String getNarrativeBody() {
        return narrativeBody;
    }

    /**
     * The <code>bullishView</code> field.
     */
    public String getBullishView() {
        return bullishView;
    }

    /**
     * The <code>bearishView</code> field.
     */
    public String getBearishView() {
        return bearishView;
    }

    /**
     * Empty when there are none.
     */
    public List<StoryAspectPerspective> getAspectPerspectives() {
        return aspectPerspectives;
    }

    /**
     * Maps each <code>[docN]</code> citation in <code>narrativeBody</code> to its article URL.
     */
    public Map<String, String> getCitationLinks() {
        return citationLinks;
    }

    /**
     * Aggregate sentiment, -1.0 to 1.0.
     */
    public Double getAverageSentiment() {
        return averageSentiment;
    }

    /**
     * The <code>momentumScore</code> field.
     */
    public Double getMomentumScore() {
        return momentumScore;
    }

    /**
     * The <code>aiConfidence</code> field.
     */
    public Double getAiConfidence() {
        return aiConfidence;
    }

    /**
     * Number of source articles.
     */
    public Integer getClusterSize() {
        return clusterSize;
    }

    /**
     * The <code>sourcesList</code> field.
     */
    public List<String> getSourcesList() {
        return sourcesList;
    }

    /**
     * The <code>primaryCategory</code> field.
     */
    public String getPrimaryCategory() {
        return primaryCategory;
    }

    /**
     * The event the story is mostly about: the class with the largest share of its classified
     * headlines. Absent when no classified headline reports an event.
     */
    public String getPrimaryEventType() {
        return primaryEventType;
    }

    /**
     * Each event class the classified headlines report, largest share first. Empty when headlines
     * were classified and none reports an event; absent when none was classified.
     */
    public List<StoryEventTypeShare> getEventTypes() {
        return eventTypes;
    }

    /**
     * The <code>publishersList</code> field.
     */
    public List<String> getPublishersList() {
        return publishersList;
    }

    /**
     * <code>null</code> when the story's publishers carry no reliability scores.
     */
    public String getPrimaryPublisher() {
        return primaryPublisher;
    }

    /**
     * The <code>topPublishers</code> field.
     */
    public List<String> getTopPublishers() {
        return topPublishers;
    }

    /**
     * Bare ticker symbols.
     */
    public List<String> getTickers() {
        return tickers;
    }

    /**
     * Labels for display only; read symbols from <code>tickers</code>.
     */
    public List<String> getDisplayTickers() {
        return displayTickers;
    }

    /**
     * The <code>primaryEntityNames</code> field.
     */
    public List<String> getPrimaryEntityNames() {
        return primaryEntityNames;
    }

    /**
     * The <code>relatedEntities</code> field.
     */
    public List<StoryRelatedEntity> getRelatedEntities() {
        return relatedEntities;
    }

    /**
     * The <code>archived</code> field.
     */
    public Boolean getArchived() {
        return archived;
    }

    /**
     * The <code>totalDocuments</code> field.
     */
    public Integer getTotalDocuments() {
        return totalDocuments;
    }

    /**
     * <code>"ORIGINAL"</code> for an editorially authored SentiSense Original, <code>"AI"</code>
     * for a pipeline story.
     */
    public String getStorySource() {
        return storySource;
    }

    /**
     * True while the story is a developing one that we are actively updating.
     */
    public Boolean getIsLive() {
        return isLive;
    }

    /**
     * Dated updates, newest first; empty when the story has none.
     */
    public List<StoryTimelineEntry> getTimeline() {
        return timeline;
    }
}
