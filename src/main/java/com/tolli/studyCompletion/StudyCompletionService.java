package com.tolli.studyCompletion;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

@Service
public class StudyCompletionService {

    private final StudyCompletionRepository studyCompletionRepository;

    public StudyCompletionService(StudyCompletionRepository studyCompletionRepository) {
        this.studyCompletionRepository = studyCompletionRepository;
    }

    public StudyCompletion getToday() {
        return studyCompletionRepository.findAll().getFirst();
    }

    public long getTodayCount() {
        Instant start = LocalDate.now(ZoneId.of("Asia/Seoul"))
                .atStartOfDay(ZoneId.of("Asia/Seoul"))
                .toInstant();

        return studyCompletionRepository.countByCompletedAtGreaterThanEqual(start);
    }
}
