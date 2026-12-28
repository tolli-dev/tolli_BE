package com.tolli.bookmark;

import com.tolli.user.User;
import com.tolli.verse.Verse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BookmarkService {

    private final BookmarkRepository bookmarkRepository;

    public BookmarkService(BookmarkRepository bookmarkRepository) {
        this.bookmarkRepository = bookmarkRepository;
    }

    public List<Bookmark> getBookmarks(String id) {
        return bookmarkRepository.findByUserId(id);
    }

    public void delete(String userId, Integer verseId) {
        bookmarkRepository.deleteById(new BookmarkId(userId, verseId));
    }
}
