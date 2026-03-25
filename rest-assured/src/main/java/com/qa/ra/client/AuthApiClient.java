package com.qa.ra.client;

import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.qa.ra.utils.ApiConstants.*;
import static com.qa.ra.utils.RequestHelper.*;

/**
 * Authentication API Client - Handles login and register operations
 */
public class AuthApiClient extends ApiClient {

    private static final Logger logger = LoggerFactory.getLogger(AuthApiClient.class);

    /**
     * Login with valid credentials
     */
    public Response loginValid() {
        logger.info("Login attempt with valid credentials");
        String payload = loginPayload(VALID_EMAIL, VALID_PASSWORD);
        resetRequestSpec();
        return post(LOGIN_ENDPOINT, payload);
    }

    /**
     * Login with custom credentials
     */
    public Response login(String email, String password) {
        logger.info("Login attempt - email: {}", email);
        String payload = loginPayload(email, password);
        resetRequestSpec();
        return post(LOGIN_ENDPOINT, payload);
    }

    /**
     * Login with wrong password
     */
    public Response loginWrongPassword() {
        logger.warn("Login attempt with WRONG password");
        String payload = loginPayload(VALID_EMAIL, INVALID_PASSWORD);
        resetRequestSpec();
        return post(LOGIN_ENDPOINT, payload);
    }

    /**
     * Login with invalid email format
     */
    public Response loginInvalidEmail() {
        logger.warn("Login attempt with INVALID email format");
        String payload = loginPayload(INVALID_EMAIL, VALID_PASSWORD);
        resetRequestSpec();
        return post(LOGIN_ENDPOINT, payload);
    }

    /**
     * Login without password
     */
    public Response loginWithoutPassword() {
        logger.warn("Login attempt WITHOUT password");
        String payload = loginPayloadNoPassword(VALID_EMAIL);
        resetRequestSpec();
        return post(LOGIN_ENDPOINT, payload);
    }

    /**
     * Login without email
     */
    public Response loginWithoutEmail() {
        logger.warn("Login attempt WITHOUT email");
        String payload = loginPayloadNoEmail(VALID_PASSWORD);
        resetRequestSpec();
        return post(LOGIN_ENDPOINT, payload);
    }

    /**
     * Register new user
     */
    public Response register(String email, String password) {
        logger.info("Register attempt - email: {}", email);
        String payload = registerPayload(email, password);
        resetRequestSpec();
        return post(REGISTER_ENDPOINT, payload);
    }
}
