package com.tolli.user;

import java.time.Instant;

public record UserResponse(String id, String nickname, Instant termsAgreedAt) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getNickname(), user.getTermsAgreedAt());
    }
}
