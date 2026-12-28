package com.tolli.studyCompletion;

import com.tolli.verse.Verse;

import java.time.Instant;
import java.util.UUID;

public record StudyCompletionResponse(UUID id, VerseSummary verse, Instant completedAt) {

    public record VerseSummary(Integer id, String reference) {}

    public static StudyCompletionResponse from(StudyCompletion studyCompletion) {
        Verse verse = studyCompletion.getVerse();
        return new StudyCompletionResponse(
                studyCompletion.getId(),
                new VerseSummary(verse.getId(), verse.getReference()),
                studyCompletion.getCompletedAt()
        );
    }
}
