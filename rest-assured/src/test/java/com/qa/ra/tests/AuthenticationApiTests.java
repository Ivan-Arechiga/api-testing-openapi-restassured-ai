package com.qa.ra.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.qa.ra.utils.ApiConstants.*;
import static com.qa.ra.utils.ResponseValidator.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Authentication API Tests - Tests for login and authentication
 * Covers TC_008, TC_015, TC_014
 */
@DisplayName("Authentication API Tests")
class AuthenticationApiTests extends BaseApiTest {

    // TC_008
    @Test
    @DisplayName("TC_008: Login with valid credentials successfully")
    void testLoginSuccessfully() {
        logger.info("Starting: Login with valid credentials");

        // Act
        Response response = authApiClient.loginValid();

        // Assert
        validateStatusCode(response, STATUS_OK);
        validateFieldExists(response, "token");
        validateFieldNotEmpty(response, "token");

        // Extract and log token
        String token = response.jsonPath().getString("token");
        logger.info("✓ Login token received: {}", token);

        logger.info("✓ Test passed: Login successfully");
    }

    // TC_015
    @Test
    @DisplayName("TC_015: Login with wrong password fails")
    void testLoginWrongPassword() {
        logger.info("Starting: Login with wrong password");

        // Act
        Response response = authApiClient.loginWrongPassword();

        // Assert
        validateStatusCode(response, STATUS_BAD_REQUEST);

        // Verify no token in response
        String responseBody = response.asString();
        assertFalse(responseBody.contains("\"token\""), "Token should not be present in failed login");

        logger.info("Response: {}", response.prettyPrint());
        logger.info("✓ Test passed: Login with wrong password fails");
    }

    // TC_014
    @Test
    @DisplayName("TC_014: Login with invalid email fails")
    void testLoginInvalidEmail() {
        logger.info("Starting: Login with invalid email");

        // Act
        Response response = authApiClient.loginInvalidEmail();

        // Assert
        validateStatusCode(response, STATUS_BAD_REQUEST);

        // Verify error in response
        String responseBody = response.asString();
        assertTrue(
                responseBody.contains("error") || responseBody.isEmpty(),
                "Response should contain error or be empty"
        );

        logger.info("Response: {}", response.prettyPrint());
        logger.info("✓ Test passed: Login with invalid email fails");
    }
}
