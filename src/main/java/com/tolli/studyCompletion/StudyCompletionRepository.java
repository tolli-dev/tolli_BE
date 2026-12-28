package com.tolli.studyCompletion;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StudyCompletionRepository extends JpaRepository<StudyCompletion, UUID> {

    long countByCompletedAtGreaterThanEqual(Instant start);

    List<StudyCompletion> findByUserId(String userId);

    Optional<StudyCompletion> findFirstByUserIdOrderByCompletedAtDesc(String userId);

    Optional<StudyCompletion> findFirstByUserIdAndCompletedAtGreaterThanEqualOrderByCompletedAtDesc(String userId, Instant start);

    void deleteByUserId(String userId);
}
