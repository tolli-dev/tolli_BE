package com.tolli.studyCompletion;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.UUID;

@Service
public class StudyCompletionService {

    private final StudyCompletionRepository studyCompletionRepository;

    public StudyCompletionService(StudyCompletionRepository studyCompletionRepository) {
        this.studyCompletionRepository = studyCompletionRepository;
    }

    public long getTodayCount() {
        Instant start = LocalDate.now(ZoneId.of("Asia/Seoul"))
                .atStartOfDay(ZoneId.of("Asia/Seoul"))
                .toInstant();

        return studyCompletionRepository.countByCompletedAtGreaterThanEqual(start);
    }

    public List<StudyCompletion> getMyCompletions(String id) {
        return studyCompletionRepository.findByUserId(id);
    }
}
