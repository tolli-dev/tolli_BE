package com.tolli.bookmark;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
