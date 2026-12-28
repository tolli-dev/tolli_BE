package com.tolli.user;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this. userService = userService;
    }

    @GetMapping("/users/me")
    public UserResponse getMe(@AuthenticationPrincipal Jwt jwt) {
        User user = userService.getUser(jwt.getSubject());
        return UserResponse.from(user);
    }
}
