package com.qa.rt.tests;

import com.google.gson.JsonObject;
import com.qa.rt.utils.ResponseUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.*;

/**
 * Auth Service Tests using RestTemplate - Business-oriented authentication testing
 */
@DisplayName("Auth Service Tests (RestTemplate)")
class AuthServiceTests extends BaseServiceTest {

    @Test
    @DisplayName("Login with valid credentials - RestTemplate")
    void testLoginSuccessfully() {
        logger.info(">>> TEST: Login with valid credentials");

        // Act
        ResponseEntity<String> response = authServiceClient.login(VALID_EMAIL, VALID_PASSWORD);

        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(200);

        JsonObject json = ResponseUtils.parseJsonResponse(response);
        assertThat(json.has("token")).isTrue();
        assertThat(json.get("token").getAsString()).isNotEmpty();

        String token = json.get("token").getAsString();
        logger.info("✓ Login successful, token: {}", token);
    }

    @Test
    @DisplayName("Login with wrong password - RestTemplate")
    void testLoginWrongPassword() {
        logger.info(">>> TEST: Login with wrong password");

        // Act
        ResponseEntity<String> response = authServiceClient.login(VALID_EMAIL, "wrongpassword");

        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(400);
        assertThat(response.getBody()).doesNotContain("\"token\"");

        logger.info("✓ Login with wrong password rejected correctly");
        ResponseUtils.printResponse(response);
    }

    @Test
    @DisplayName("Login with invalid email - RestTemplate")
    void testLoginInvalidEmail() {
        logger.info(">>> TEST: Login with invalid email");

        // Act
        ResponseEntity<String> response = authServiceClient.login("invalid@test.com", VALID_PASSWORD);

        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(400);
        assertThat(response.getBody()).doesNotContain("\"token\"");

        logger.info("✓ Login with invalid email rejected correctly");
    }
}
