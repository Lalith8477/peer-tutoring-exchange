package edu.sst.peertutoringexchange.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tutor_profiles")
public class TutorProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, length = 1000)
    private String bio;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "tutor_subject_tags",
            joinColumns = @JoinColumn(name = "tutor_id")
    )
    @Column(name = "tag", nullable = false)
    private Set<String> subjectTags = new HashSet<>();

    public TutorProfile() {
    }

    public TutorProfile(String name, String email, String bio,
                        Set<String> subjectTags) {
        this.name = name;
        this.email = email;
        this.bio = bio;
        this.subjectTags = new HashSet<>(subjectTags);
    }

    public void update(String name, String email, String bio,
                       Set<String> subjectTags) {
        this.name = name;
        this.email = email;
        this.bio = bio;
        this.subjectTags = new HashSet<>(subjectTags);
    }

    public void updateName(String name) {
        this.name = name;
    }

    public void updateEmail(String email) {
        this.email = email;
    }

    public void updateBio(String bio) {
        this.bio = bio;
    }

    public void updateSubjectTags(Set<String> subjectTags) {
        this.subjectTags = new HashSet<>(subjectTags);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getBio() {
        return bio;
    }

    public Set<String> getSubjectTags() {
        return subjectTags;
    }
}