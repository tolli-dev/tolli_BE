package com.tolli.user;

import com.tolli.bookmark.BookmarkRepository;
import com.tolli.studyCompletion.StudyCompletionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final StudyCompletionRepository studyCompletionRepository;
    private final BookmarkRepository bookmarkRepository;

    public UserService(UserRepository userRepository, StudyCompletionRepository studyCompletionRepository, BookmarkRepository bookmarkRepository) {
        this.userRepository = userRepository;
        this.studyCompletionRepository = studyCompletionRepository;
        this.bookmarkRepository = bookmarkRepository;
    }

    public User getUser(String uid) {
        return userRepository.findById(uid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public void create(String uid, CreateUserRequest request) {
        if (userRepository.existsById(uid)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }
        Instant now = Instant.now();
        userRepository.save(new User(
                uid,
                request.nickname(),
                now,
                now,
                request.emailMarketingAgreed(),
                request.emailMarketingAgreed() ? now : null,
                now
        ));
    }

    @Transactional
    public void updateNickname(String uid, String nickname) {
        User user = getUser(uid);
        user.changeNickname(nickname);
    }

    @Transactional
    public void delete(String uid) {
        User user = getUser(uid);
        bookmarkRepository.deleteByUserId(uid);
        studyCompletionRepository.deleteByUserId(uid);
        userRepository.delete(user);
    }
}
