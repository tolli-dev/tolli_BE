package com.tolli.user;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@Order(1)
public class UserDataLoader implements CommandLineRunner {

    private final UserRepository userRepository;

    public UserDataLoader(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {
        userRepository.save(new User(
                "test-uid-001",
                "테스트유저",
                Instant.now(),
                Instant.now(),
                false,
                Instant.now(),
                Instant.now()
        ));
    }
}
