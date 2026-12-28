package com.tolli.user;

import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/users")
    public void create(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody CreateUserRequest request) {
        userService.create(jwt.getSubject(), request);
    }

    @PatchMapping("/users/me")
    public void updateNickname(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody UpdateNicknameRequest request) {
        userService.updateNickname(jwt.getSubject(), request.nickname());
    }

    @DeleteMapping("/users/me")
    public void delete(@AuthenticationPrincipal Jwt jwt) {
        userService.delete(jwt.getSubject());
    }
}
