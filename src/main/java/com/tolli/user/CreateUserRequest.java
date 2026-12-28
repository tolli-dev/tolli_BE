package com.tolli.user;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
        @NotBlank @Size(max = 20) String nickname,
        @AssertTrue boolean termsAgreed,
        @AssertTrue boolean privacyAgreed,
        boolean emailMarketingAgreed
) {
}
