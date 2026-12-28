package com.tolli.studyCompletion;

import com.tolli.user.User;
import com.tolli.user.UserRepository;
import com.tolli.verse.Verse;
import com.tolli.verse.VerseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@Service
public class StudyCompletionService {

    private final StudyCompletionRepository studyCompletionRepository;
    private final UserRepository userRepository;
    private final VerseRepository verseRepository;

    public StudyCompletionService(StudyCompletionRepository studyCompletionRepository, UserRepository userRepository, VerseRepository verseRepository) {
        this.studyCompletionRepository = studyCompletionRepository;
        this.userRepository = userRepository;
        this.verseRepository = verseRepository;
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

    public void create(String userId, Integer verseId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Verse verse = verseRepository.findById(verseId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        studyCompletionRepository.save(new StudyCompletion(user, verse, Instant.now()));
    }
}
