package com.tolli.bookmark;

import com.tolli.user.User;
import com.tolli.user.UserRepository;
import com.tolli.verse.Verse;
import com.tolli.verse.VerseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

@Service
public class BookmarkService {

    private final BookmarkRepository bookmarkRepository;
    private final UserRepository userRepository;
    private final VerseRepository verseRepository;

    public BookmarkService(BookmarkRepository bookmarkRepository, UserRepository userRepository, VerseRepository verseRepository) {
        this.bookmarkRepository = bookmarkRepository;
        this.userRepository = userRepository;
        this.verseRepository = verseRepository;
    }

    public List<Bookmark> getBookmarks(String id) {
        return bookmarkRepository.findByUserId(id);
    }

    public void add(String userId, Integer verseId) {
        if (bookmarkRepository.existsById(new BookmarkId(userId, verseId))) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }

        if (bookmarkRepository.countByUserId(userId) >= 10) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "북마크는 최대 10개까지 추가할 수 있어요.");
        }

        User user = userRepository.findById(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Verse verse = verseRepository.findById(verseId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        bookmarkRepository.save(new Bookmark(user, verse, Instant.now()));
    }

    public void delete(String userId, Integer verseId) {
        bookmarkRepository.deleteById(new BookmarkId(userId, verseId));
    }
}
