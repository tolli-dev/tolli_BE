package com.tolli.studyCompletion;

import com.tolli.user.User;
import com.tolli.verse.Verse;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "study_completions")
public class StudyCompletion {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "verse_id")
    private Verse verse;

    @Column(nullable = false)
    private Instant completedAt;

    protected StudyCompletion() {}

    public StudyCompletion(User user, Verse verse, Instant completedAt) {
        this.user = user;
        this.verse = verse;
        this.completedAt = completedAt;
    }

    public UUID getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Verse getVerse() {
        return verse;
    }

    public Instant getCompletedAt() {
        return completedAt;
    }
}
