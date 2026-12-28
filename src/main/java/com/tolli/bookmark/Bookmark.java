package com.tolli.bookmark;

import com.tolli.user.User;
import com.tolli.verse.Verse;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "bookmarks")
@IdClass(BookmarkId.class)
public class Bookmark {

    @Id
    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @Id
    @ManyToOne(optional = false)
    @JoinColumn(name = "verse_id")
    private Verse verse;

    @Column(nullable = false)
    private Instant createdAt;

    protected Bookmark() {}

    public Bookmark(User user, Verse verse, Instant createdAt) {
        this.user = user;
        this.verse = verse;
        this.createdAt = createdAt;
    }

    public User getUser() { return user; }
    public Verse getVerse() { return verse; }
    public Instant getCreatedAt() { return createdAt; }
}
