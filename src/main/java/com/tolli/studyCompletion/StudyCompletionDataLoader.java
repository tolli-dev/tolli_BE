package com.tolli.studyCompletion;

import com.tolli.user.User;
import com.tolli.user.UserRepository;
import com.tolli.verse.Verse;
import com.tolli.verse.VerseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@Order(2)
public class StudyCompletionDataLoader implements CommandLineRunner {

    private final StudyCompletionRepository studyCompletionRepository;
    private final UserRepository userRepository;
    private final VerseRepository verseRepository;

    public StudyCompletionDataLoader(
            StudyCompletionRepository studyCompletionRepository,
            UserRepository userRepository,
            VerseRepository verseRepository
    ) {
        this.studyCompletionRepository = studyCompletionRepository;
        this.userRepository = userRepository;
        this.verseRepository = verseRepository;
    }

    @Override
    public void run(String... args) {
        User user = userRepository.findById("test-uid-001").orElseThrow();
        Verse verse = verseRepository.findById(1).orElseThrow();
        studyCompletionRepository.save(new StudyCompletion(user, verse, Instant.now()));
    }
}
