package com.tolli.studyCompletion;

import java.util.List;
import java.util.Optional;

public record CurrentVerseResponse(List<Today> todayCompletion, List<Last> lastCompletion) {

    public record Today(TodayVerse verse) {}
    public record TodayVerse(Integer id, String reference, String fulltext) {}
    public record Last(LastVerse verse) {}
    public record LastVerse(Integer id) {}

    public static CurrentVerseResponse from(Optional<StudyCompletion> today, Optional<StudyCompletion> last) {
        return new CurrentVerseResponse(
                today.map(c -> new Today(new TodayVerse(
                        c.getVerse().getId(), c.getVerse().getReference(), c.getVerse().getFullText())))
                        .stream().toList(),
                last.map(c -> new Last(new LastVerse(c.getVerse().getId())))
                        .stream().toList()
        );
    }
}
