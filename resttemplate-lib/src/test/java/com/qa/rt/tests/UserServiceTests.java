package com.qa.rt.tests;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.qa.rt.utils.ResponseUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.*;

/**
 * User Service Tests using RestTemplate - Business-oriented API testing
 * Demonstrates high-level client usage
 */
@DisplayName("User Service Tests (RestTemplate)")
class UserServiceTests extends BaseServiceTest {

    @Test
    @DisplayName("Get users list - RestTemplate")
    void testGetUsersList() {
        logger.info(">>> TEST: Get users list");

        // Act
        ResponseEntity<String> response = userServiceClient.getUsers(1);

        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isNotEmpty();

        // Parse and validate
        JsonObject json = ResponseUtils.parseJsonResponse(response);
        assertThat(json.has("data")).isTrue();
        assertThat(json.get("data").getAsJsonArray().size()).isGreaterThan(0);

        logger.info("✓ Users list retrieved successfully");
        ResponseUtils.printResponse(response);
    }

    @Test
    @DisplayName("Get user by ID - RestTemplate")
    void testGetUserById() {
        logger.info(">>> TEST: Get user by ID");

        int userId = 1;

        // Act
        ResponseEntity<String> response = userServiceClient.getUserById(userId);

        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(200);

        JsonObject json = ResponseUtils.parseJsonResponse(response);
        assertThat(json.has("data")).isTrue();
        
        JsonObject userData = json.getAsJsonObject("data");
        assertThat(userData.get("id").getAsInt()).isEqualTo(userId);
        assertThat(userData.has("email")).isTrue();

        logger.info("✓ User retrieved: {}", userData.get("email"));
    }

    @Test
    @DisplayName("Create user - RestTemplate")
    void testCreateUser() {
        logger.info(">>> TEST: Create user");

        // Act
        ResponseEntity<String> response = userServiceClient.createUser(
                TEST_USER_NAME,
                TEST_USER_JOB
        );

        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(201);

        JsonObject json = ResponseUtils.parseJsonResponse(response);
        assertThat(json.has("id")).isTrue();
        assertThat(json.has("createdAt")).isTrue();
        assertThat(json.get("name").getAsString()).isEqualTo(TEST_USER_NAME);
        assertThat(json.get("job").getAsString()).isEqualTo(TEST_USER_JOB);

        String createdId = json.get("id").getAsString();
        logger.info("✓ User created with ID: {}", createdId);
    }

    @Test
    @DisplayName("Update user - RestTemplate")
    void testUpdateUser() {
        logger.info(">>> TEST: Update user");

        // Setup: Create user first
        ResponseEntity<String> createResponse = userServiceClient.createUser(
                TEST_USER_NAME,
                TEST_USER_JOB
        );
        JsonObject createdJson = ResponseUtils.parseJsonResponse(createResponse);
        int userId = createdJson.get("id").getAsInt();

        // Act: Update user
        ResponseEntity<String> updateResponse = userServiceClient.updateUser(
                userId,
                TEST_USER_NAME_UPDATED,
                "QA Manager"
        );

        // Assert
        assertThat(updateResponse.getStatusCodeValue()).isEqualTo(200);

        JsonObject updatedJson = ResponseUtils.parseJsonResponse(updateResponse);
        assertThat(updatedJson.get("name").getAsString()).isEqualTo(TEST_USER_NAME_UPDATED);
        assertThat(updatedJson.get("job").getAsString()).isEqualTo("QA Manager");

        logger.info("✓ User updated successfully");
    }

    @Test
    @DisplayName("Partial update user name - RestTemplate")
    void testPartialUpdateUserName() {
        logger.info(">>> TEST: Partial update user (name only)");

        // Setup: Create user first
        ResponseEntity<String> createResponse = userServiceClient.createUser(
                TEST_USER_NAME,
                TEST_USER_JOB
        );
        JsonObject createdJson = ResponseUtils.parseJsonResponse(createResponse);
        int userId = createdJson.get("id").getAsInt();

        // Act: Patch only name
        ResponseEntity<String> patchResponse = userServiceClient.updateUserName(
                userId,
                TEST_USER_NAME_UPDATED
        );

        // Assert
        assertThat(patchResponse.getStatusCodeValue()).isEqualTo(200);

        JsonObject patchedJson = ResponseUtils.parseJsonResponse(patchResponse);
        assertThat(patchedJson.get("name").getAsString()).isEqualTo(TEST_USER_NAME_UPDATED);

        logger.info("✓ User name patched successfully");
    }

    @Test
    @DisplayName("Delete user - RestTemplate")
    void testDeleteUser() {
        logger.info(">>> TEST: Delete user");

        // Setup: Create user first
        ResponseEntity<String> createResponse = userServiceClient.createUser(
                TEST_USER_NAME,
                TEST_USER_JOB
        );
        JsonObject createdJson = ResponseUtils.parseJsonResponse(createResponse);
        int userId = createdJson.get("id").getAsInt();

        // Act: Delete user
        ResponseEntity<String> deleteResponse = userServiceClient.deleteUser(userId);

        // Assert
        assertThat(deleteResponse.getStatusCodeValue()).isEqualTo(204);

        logger.info("✓ User deleted successfully");
    }

    @Test
    @DisplayName("Get non-existent user returns 404 - RestTemplate")
    void testGetNonExistentUser() {
        logger.info(">>> TEST: Get non-existent user");

        // Act
        ResponseEntity<String> response = userServiceClient.getUserById(9999);

        // Assert
        assertThat(response.getStatusCodeValue()).isEqualTo(404);

        logger.info("✓ Non-existent user returns 404 as expected");
    }
}
