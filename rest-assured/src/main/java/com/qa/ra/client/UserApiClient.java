package com.qa.ra.client;

import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.qa.ra.utils.ApiConstants.*;
import static com.qa.ra.utils.RequestHelper.*;

/**
 * User API Client - Handles user-related API operations
 */
public class UserApiClient extends ApiClient {

    private static final Logger logger = LoggerFactory.getLogger(UserApiClient.class);

    /**
     * List users with optional pagination
     */
    public Response listUsers(int page) {
        logger.info("Listing users - page: {}", page);
        return get(USERS_ENDPOINT, "page", String.valueOf(page));
    }

    /**
     * List users first page
     */
    public Response listUsersFirstPage() {
        logger.info("Listing users - first page");
        return get(USERS_ENDPOINT);
    }

    /**
     * Get single user by ID
     */
    public Response getUserById(int userId) {
        logger.info("Getting user - ID: {}", userId);
        String endpoint = USERS_ENDPOINT + "/" + userId;
        return get(endpoint);
    }

    /**
     * Create user
     */
    public Response createUser(String name, String job) {
        logger.info("Creating user - name: {}, job: {}", name, job);
        String payload = createUserPayload(name, job);
        resetRequestSpec();
        return post(USERS_ENDPOINT, payload);
    }

    /**
     * Update user (Full update with PUT)
     */
    public Response updateUser(int userId, String name, String job) {
        logger.info("Updating user (PUT) - ID: {}, name: {}, job: {}", userId, name, job);
        String endpoint = USERS_ENDPOINT + "/" + userId;
        String payload = updateUserPayload(name, job);
        resetRequestSpec();
        return put(endpoint, payload);
    }

    /**
     * Partial update user (PATCH)
     */
    public Response patchUser(int userId, String name, String job) {
        logger.info("Patching user - ID: {}, name: {}, job: {}", userId, name, job);
        String endpoint = USERS_ENDPOINT + "/" + userId;
        String payload = updateUserPayload(name, job);
        resetRequestSpec();
        return patch(endpoint, payload);
    }

    /**
     * Partial update user - name only
     */
    public Response patchUserNameOnly(int userId, String name) {
        logger.info("Patching user (name only) - ID: {}, name: {}", userId, name);
        String endpoint = USERS_ENDPOINT + "/" + userId;
        String payload = updateUserPayloadNameOnly(name);
        resetRequestSpec();
        return patch(endpoint, payload);
    }

    /**
     * Delete user
     */
    public Response deleteUser(int userId) {
        logger.info("Deleting user - ID: {}", userId);
        String endpoint = USERS_ENDPOINT + "/" + userId;
        resetRequestSpec();
        return delete(endpoint);
    }

    /**
     * Create user without name (invalid request)
     */
    public Response createUserWithoutName(String job) {
        logger.warn("Creating user WITHOUT name (invalid) - job: {}", job);
        String payload = createUserPayloadNoName(job);
        resetRequestSpec();
        return post(USERS_ENDPOINT, payload);
    }

    /**
     * Create user without job (invalid request)
     */
    public Response createUserWithoutJob(String name) {
        logger.warn("Creating user WITHOUT job (invalid) - name: {}", name);
        String payload = createUserPayloadNoJob(name);
        resetRequestSpec();
        return post(USERS_ENDPOINT, payload);
    }
}
