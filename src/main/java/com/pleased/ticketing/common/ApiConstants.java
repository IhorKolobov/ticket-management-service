package com.pleased.ticketing.common;

public final class ApiConstants {

    private ApiConstants() {
    }

    public static final int MAX_SUBJECT_LENGTH = 100;
    public static final int MAX_DESCRIPTION_LENGTH = 1000;
    public static final String UUID_VALIDATION_REGEX = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$";
}
