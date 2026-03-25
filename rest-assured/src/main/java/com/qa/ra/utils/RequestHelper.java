package com.qa.ra.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

/**
 * Request Builder Helper - Constructs JSON payloads for API requests
 */
public class RequestHelper {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Create user request body
     */
    public static String createUserPayload(String name, String job) {
        JsonObject payload = new JsonObject();
        payload.addProperty("name", name);
        payload.addProperty("job", job);
        return gson.toJson(payload);
    }

    /**
     * Create user request without name
     */
    public static String createUserPayloadNoName(String job) {
        JsonObject payload = new JsonObject();
        payload.addProperty("job", job);
        return gson.toJson(payload);
    }

    /**
     * Create user request without job
     */
    public static String createUserPayloadNoJob(String name) {
        JsonObject payload = new JsonObject();
        payload.addProperty("name", name);
        return gson.toJson(payload);
    }

    /**
     * Update user request body (same structure as create)
     */
    public static String updateUserPayload(String name, String job) {
        return createUserPayload(name, job);
    }

    /**
     * Partial update user request (only name)
     */
    public static String updateUserPayloadNameOnly(String name) {
        JsonObject payload = new JsonObject();
        payload.addProperty("name", name);
        return gson.toJson(payload);
    }

    /**
     * Partial update user request (only job)
     */
    public static String updateUserPayloadJobOnly(String job) {
        JsonObject payload = new JsonObject();
        payload.addProperty("job", job);
        return gson.toJson(payload);
    }

    /**
     * Login request body
     */
    public static String loginPayload(String email, String password) {
        JsonObject payload = new JsonObject();
        payload.addProperty("email", email);
        payload.addProperty("password", password);
        return gson.toJson(payload);
    }

    /**
     * Login request without password
     */
    public static String loginPayloadNoPassword(String email) {
        JsonObject payload = new JsonObject();
        payload.addProperty("email", email);
        return gson.toJson(payload);
    }

    /**
     * Login request without email
     */
    public static String loginPayloadNoEmail(String password) {
        JsonObject payload = new JsonObject();
        payload.addProperty("password", password);
        return gson.toJson(payload);
    }

    /**
     * Register request body
     */
    public static String registerPayload(String email, String password) {
        JsonObject payload = new JsonObject();
        payload.addProperty("email", email);
        payload.addProperty("password", password);
        return gson.toJson(payload);
    }
}
