package edu.sst.peertutoringexchange.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tutoring_offers")
public class TutoringOffer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false)
    private String learnerLevel;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "tutoring_offer_tags",
            joinColumns = @JoinColumn(name = "offer_id")
    )
    @Column(name = "tag", nullable = false)
    private Set<String> topicTags = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private TutorProfile owner;

    public TutoringOffer() {
    }

    public TutoringOffer(String title, String description,
                         String learnerLevel, Set<String> topicTags,
                         TutorProfile owner) {
        this.title = title;
        this.description = description;
        this.learnerLevel = learnerLevel;
        this.topicTags = new HashSet<>(topicTags);
        this.owner = owner;
    }

    public void update(String title, String description,
                       String learnerLevel, Set<String> topicTags,
                       TutorProfile owner) {
        this.title = title;
        this.description = description;
        this.learnerLevel = learnerLevel;
        this.topicTags = new HashSet<>(topicTags);
        this.owner = owner;
    }

    public void updateTitle(String title) {
        this.title = title;
    }

    public void updateDescription(String description) {
        this.description = description;
    }

    public void updateLearnerLevel(String learnerLevel) {
        this.learnerLevel = learnerLevel;
    }

    public void updateTopicTags(Set<String> topicTags) {
        this.topicTags = new HashSet<>(topicTags);
    }

    public void updateOwner(TutorProfile owner) {
        this.owner = owner;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLearnerLevel() {
        return learnerLevel;
    }

    public Set<String> getTopicTags() {
        return topicTags;
    }

    public TutorProfile getOwner() {
        return owner;
    }
}