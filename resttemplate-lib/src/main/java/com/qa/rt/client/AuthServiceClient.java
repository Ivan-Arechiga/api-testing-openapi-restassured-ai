package com.qa.rt.client;

import com.google.gson.JsonObject;
import org.springframework.http.ResponseEntity;

/**
 * Auth Service Client - Business-oriented wrapper for Authentication operations
 */
public class AuthServiceClient extends BaseRestClient {

    private static final String BASE_URL = "https://reqres.in/api";
    private static final String LOGIN_ENDPOINT = "/login";
    private static final String REGISTER_ENDPOINT = "/register";

    /**
     * Login to system
     */
    public ResponseEntity<String> login(String email, String password) {
        logger.info(">>> LOGIN (email: {})", email);
        JsonObject payload = new JsonObject();
        payload.addProperty("email", email);
        payload.addProperty("password", password);
        String url = BASE_URL + LOGIN_ENDPOINT;
        return post(url, payload);
    }

    /**
     * Register new user
     */
    public ResponseEntity<String> register(String email, String password) {
        logger.info(">>> REGISTER (email: {})", email);
        JsonObject payload = new JsonObject();
        payload.addProperty("email", email);
        payload.addProperty("password", password);
        String url = BASE_URL + REGISTER_ENDPOINT;
        return post(url, payload);
    }
}
