package com.tolli.studyCompletion;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@Service
public class StudyCompletionService {

    private final StudyCompletionRepository studyCompletionRepository;

    public StudyCompletionService(StudyCompletionRepository studyCompletionRepository) {
        this.studyCompletionRepository = studyCompletionRepository;
    }

    private Instant todayStart() {
        ZoneId seoul = ZoneId.of("Asia/Seoul");
        return LocalDate.now(seoul).atStartOfDay(seoul).toInstant();
    }

    public long getTodayCount() {
        Instant start = todayStart();
        return studyCompletionRepository.countByCompletedAtGreaterThanEqual(start);
    }

    public List<StudyCompletion> getMyCompletions(String userId) {
        return studyCompletionRepository.findByUserId(userId);
    }

    public CurrentVerseResponse getMyCurrentVerse(String userId) {
        Instant start = todayStart();
        return CurrentVerseResponse.from(
                studyCompletionRepository.findFirstByUserIdAndCompletedAtGreaterThanEqualOrderByCompletedAtDesc(userId, start),
                studyCompletionRepository.findFirstByUserIdOrderByCompletedAtDesc(userId)
        );
    }
}
