package com.tolli.user;

import com.tolli.verse.VerseRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUser() {
        return userRepository.findById("test-uid-001").orElseThrow();
    }
}
