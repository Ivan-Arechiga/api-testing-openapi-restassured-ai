package com.qa.ra.utils;

/**
 * API Constants - URLs, endpoints, and test data
 */
public class ApiConstants {

    // Base Configuration
    public static final String BASE_URL = "https://reqres.in/api";
    public static final int TIMEOUT_MS = 5000;

    // Endpoints
    public static final String USERS_ENDPOINT = "/users";
    public static final String RESOURCES_ENDPOINT = "/resources";
    public static final String LOGIN_ENDPOINT = "/login";
    public static final String REGISTER_ENDPOINT = "/register";

    // Test Data - Valid Credentials
    public static final String VALID_EMAIL = "eve.holt@reqres.in";
    public static final String VALID_PASSWORD = "cityslicka";

    // Test Data - Invalid Credentials
    public static final String INVALID_EMAIL = "invalid@reqres.in";
    public static final String INVALID_PASSWORD = "wrongpassword";

    // Test Data - Users
    public static final String TEST_USER_NAME = "QA Test User";
    public static final String TEST_USER_JOB = "Senior QA Engineer";
    public static final String TEST_USER_NAME_UPDATED = "QA Test User Updated";
    public static final String TEST_USER_JOB_UPDATED = "QA Lead";

    // Expected Values
    public static final int EXPECTED_USERS_PER_PAGE = 6;
    public static final int EXPECTED_TOTAL_USERS = 12;
    public static final int EXPECTED_TOTAL_PAGES_USERS = 2;

    public static final int EXPECTED_RESOURCES_PER_PAGE = 6;
    public static final int EXPECTED_TOTAL_RESOURCES = 12;

    // HTTP Status Codes
    public static final int STATUS_OK = 200;
    public static final int STATUS_CREATED = 201;
    public static final int STATUS_NO_CONTENT = 204;
    public static final int STATUS_BAD_REQUEST = 400;
    public static final int STATUS_NOT_FOUND = 404;
    public static final int STATUS_INTERNAL_ERROR = 500;

    // Non-existent IDs for 404 tests
    public static final int NON_EXISTENT_USER_ID = 9999;
    public static final int NON_EXISTENT_RESOURCE_ID = 9999;

    // Content Type
    public static final String CONTENT_TYPE_JSON = "application/json";
}
