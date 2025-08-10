package com.pleased.ticketing.common;

public final class ExceptionMessages {

    private ExceptionMessages() {
    }

    public static final String INVALID_CREDENTIALS = "Invalid credentials";
    public static final String NO_ROLE_ASSIGNED = "No role assigned";
    public static final String INVALID_JWE_PAYLOAD = "Invalid JWE payload";
    public static final String DESCRIPTION_MUST_BE_AT_MOST_1000_CHARACTERS = "Description must be at most 1000 characters";
    public static final String ASSIGNEE_ID_MUST_BE_A_VALID_UUID = "assigneeId must be a valid UUID";
    public static final String SUBJECT_IS_MANDATORY = "Subject is mandatory";
    public static final String DESCRIPTION_IS_MANDATORY = "Description is mandatory";
    public static final String SUBJECT_MUST_BE_AT_MOST_100_CHARACTERS = "Subject must be at most 100 characters";
    public static final String USERNAME_MUST_NOT_BE_BLANK = "Username must not be blank";
    public static final String PASSWORD_MUST_NOT_BE_BLANK = "Password must not be blank";
    public static final String INTERNAL_SERVER_ERROR = "Internal server error";
    public static final String NO_TICKET_FETCHER_AVAILABLE_FOR_ROLE = "No TicketFetcher available for role: ";
}
