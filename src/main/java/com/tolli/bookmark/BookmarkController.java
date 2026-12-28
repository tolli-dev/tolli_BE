package com.tolli.bookmark;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookmarkController {

    private final BookmarkService bookmarkService;

    public BookmarkController(BookmarkService bookmarkService) {
        this.bookmarkService = bookmarkService;
    }

    @GetMapping("/bookmarks")
    public List<BookmarkResponse> getMyBookmarks(@AuthenticationPrincipal Jwt jwt) {
        return bookmarkService.getBookmarks(jwt.getSubject()).stream().map(BookmarkResponse::from).toList();
    }

    @PostMapping("/bookmarks")
    public void add(@AuthenticationPrincipal Jwt jwt, @RequestBody CreateBookmarkRequest request) {
        bookmarkService.add(jwt.getSubject(), request.verseId());
    }

    @DeleteMapping("/bookmarks/{verseId}")
    public void delete(@AuthenticationPrincipal Jwt jwt, @PathVariable Integer verseId) {
        bookmarkService.delete(jwt.getSubject(), verseId);
    }
}
