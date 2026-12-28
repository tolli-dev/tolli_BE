package com.tolli.studyCompletion;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.UUID;

public interface StudyCompletionRepository extends JpaRepository<StudyCompletion, UUID> {

    long countByCompletedAtGreaterThanEqual(Instant start);
}
