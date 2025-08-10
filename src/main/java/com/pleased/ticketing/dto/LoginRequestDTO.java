package com.pleased.ticketing.dto;

import jakarta.validation.constraints.NotBlank;

import static com.pleased.ticketing.common.ExceptionMessages.PASSWORD_MUST_NOT_BE_BLANK;
import static com.pleased.ticketing.common.ExceptionMessages.USERNAME_MUST_NOT_BE_BLANK;

public record LoginRequestDTO(
        @NotBlank(message = USERNAME_MUST_NOT_BE_BLANK)
        String username,

        @NotBlank(message = PASSWORD_MUST_NOT_BE_BLANK)
        String password
) {
}

