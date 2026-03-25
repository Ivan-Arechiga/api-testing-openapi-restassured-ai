package com.qa.rt.client;

import com.google.gson.JsonObject;
import org.springframework.http.ResponseEntity;

/**
 * User Service Client - Business-oriented wrapper for User operations
 * Demonstrates high-level API usage with business context
 */
public class UserServiceClient extends BaseRestClient {

    private static final String BASE_URL = "https://reqres.in/api";
    private static final String USERS_ENDPOINT = "/users";

    /**
     * Get list of users
     */
    public ResponseEntity<String> getUsers(int page) {
        logger.info(">>> GET USERS (page: {})", page);
        String url = BASE_URL + USERS_ENDPOINT + "?page=" + page;
        return get(url);
    }

    /**
     * Get single user by ID
     */
    public ResponseEntity<String> getUserById(int userId) {
        logger.info(">>> GET USER (ID: {})", userId);
        String url = BASE_URL + USERS_ENDPOINT + "/" + userId;
        return get(url);
    }

    /**
     * Create new user
     */
    public ResponseEntity<String> createUser(String name, String job) {
        logger.info(">>> CREATE USER (name: {}, job: {})", name, job);
        JsonObject payload = new JsonObject();
        payload.addProperty("name", name);
        payload.addProperty("job", job);
        String url = BASE_URL + USERS_ENDPOINT;
        return post(url, payload);
    }

    /**
     * Update user (full update)
     */
    public ResponseEntity<String> updateUser(int userId, String name, String job) {
        logger.info(">>> UPDATE USER (ID: {}, name: {}, job: {})", userId, name, job);
        JsonObject payload = new JsonObject();
        payload.addProperty("name", name);
        payload.addProperty("job", job);
        String url = BASE_URL + USERS_ENDPOINT + "/" + userId;
        return put(url, payload);
    }

    /**
     * Partial update user (only name)
     */
    public ResponseEntity<String> updateUserName(int userId, String name) {
        logger.info(">>> PATCH USER NAME (ID: {}, name: {})", userId, name);
        JsonObject payload = new JsonObject();
        payload.addProperty("name", name);
        String url = BASE_URL + USERS_ENDPOINT + "/" + userId;
        return patch(url, payload);
    }

    /**
     * Delete user
     */
    public ResponseEntity<String> deleteUser(int userId) {
        logger.info(">>> DELETE USER (ID: {})", userId);
        String url = BASE_URL + USERS_ENDPOINT + "/" + userId;
        return delete(url);
    }
}
