package com.tolli.bookmark;

import com.tolli.verse.Verse;

import java.time.Instant;

public record BookmarkResponse(VerseSummary verse, Instant createdAt) {

    public record VerseSummary(Integer id, String reference, String fullText) {}

    public static BookmarkResponse from(Bookmark bookmark) {
        Verse verse = bookmark.getVerse();
        return new BookmarkResponse(
                new VerseSummary(verse.getId(), verse.getReference(), verse.getFullText()),
                bookmark.getCreatedAt()
        );
    }
}
