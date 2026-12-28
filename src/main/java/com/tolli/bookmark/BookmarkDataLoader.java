package com.tolli.bookmark;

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
public class BookmarkDataLoader implements CommandLineRunner {

    private final BookmarkRepository bookmarkRepository;
    private final UserRepository userRepository;
    private final VerseRepository verseRepository;

    public BookmarkDataLoader(BookmarkRepository bookmarkRepository, UserRepository userRepository, VerseRepository verseRepository) {
        this.bookmarkRepository = bookmarkRepository;
        this.userRepository = userRepository;
        this.verseRepository = verseRepository;
    }

    @Override
    public void run(String... args) {
        User user = userRepository.findById("test-uid-001").orElseThrow();
        Verse verse = verseRepository.findById(1).orElseThrow();
        bookmarkRepository.save(new Bookmark(user, verse, Instant.now()));
    }
}
