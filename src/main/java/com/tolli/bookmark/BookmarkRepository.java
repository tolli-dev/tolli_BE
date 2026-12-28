package com.tolli.bookmark;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookmarkRepository extends JpaRepository<Bookmark, BookmarkId> {

    List<Bookmark> findByUserId(String userId);

    long countByUserId(String userId);

    void deleteByUserId(String userId);
}
