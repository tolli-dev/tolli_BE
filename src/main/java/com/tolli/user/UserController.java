package com.tolli.user;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this. userService = userService;
    }

    @GetMapping("/users/user")
    public User user() {
        return userService.getUser();
    }
}
