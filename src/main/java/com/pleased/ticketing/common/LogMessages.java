package com.pleased.ticketing.common;

public final class LogMessages {

    private LogMessages() {
    }

    public static final String VALIDATE_JWE_TOKEN_LOG = "Failed to parse or validate JWE token: {}";
    public static final String LOGIN_REQUEST_RECEIVED_FOR_USERNAME = "Login request received for username: {}";
    public static final String LOGIN_SUCCESSFUL_FOR_USERNAME = "Login successful for username: {}";
    public static final String TICKET_SUCCESSFULLY_CREATED_BY_USER = "Ticket [{}] successfully created by user [{}]";
    public static final String USER_WITH_ROLE_IS_REQUESTING_TICKETS = "User [{}] with role [{}] is requesting tickets";
    public static final String CONSTRAINT_VIOLATION = "Constraint violation: {}";
    public static final String INTERNAL_SERVER_ERROR_DURING_TOKEN_GENERATION_OR_I_O_OPERATION = "Internal server error during token generation or I/O operation";
    public static final String UNEXPECTED_ERROR_OCCURRED = "Unexpected error occurred";
    public static final String AUTHENTICATION_FAILED = "Authentication failed: {}";
    public static final String VALIDATION_ERROR = "Validation error: {}";
}
