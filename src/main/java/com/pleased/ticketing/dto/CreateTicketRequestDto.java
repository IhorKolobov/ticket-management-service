package com.pleased.ticketing.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import static com.pleased.ticketing.common.ApiConstants.MAX_DESCRIPTION_LENGTH;
import static com.pleased.ticketing.common.ApiConstants.MAX_SUBJECT_LENGTH;
import static com.pleased.ticketing.common.ApiConstants.UUID_VALIDATION_REGEX;
import static com.pleased.ticketing.common.ExceptionMessages.ASSIGNEE_ID_MUST_BE_A_VALID_UUID;
import static com.pleased.ticketing.common.ExceptionMessages.DESCRIPTION_IS_MANDATORY;
import static com.pleased.ticketing.common.ExceptionMessages.DESCRIPTION_MUST_BE_AT_MOST_1000_CHARACTERS;
import static com.pleased.ticketing.common.ExceptionMessages.SUBJECT_IS_MANDATORY;
import static com.pleased.ticketing.common.ExceptionMessages.SUBJECT_MUST_BE_AT_MOST_100_CHARACTERS;

public record CreateTicketRequestDto(
        @NotBlank(message = SUBJECT_IS_MANDATORY)
        @Size(max = MAX_SUBJECT_LENGTH, message = SUBJECT_MUST_BE_AT_MOST_100_CHARACTERS)
        String subject,

        @NotBlank(message = DESCRIPTION_IS_MANDATORY)
        @Size(max = MAX_DESCRIPTION_LENGTH, message = DESCRIPTION_MUST_BE_AT_MOST_1000_CHARACTERS)
        String description,

        @Pattern(
                regexp = UUID_VALIDATION_REGEX,
                message = ASSIGNEE_ID_MUST_BE_A_VALID_UUID
        )
        String assigneeId
) {
}
