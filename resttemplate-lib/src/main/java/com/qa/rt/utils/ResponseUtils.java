package com.qa.rt.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;

/**
 * Response Utilities - Helper methods for response parsing and validation
 */
public class ResponseUtils {

    private static final Logger logger = LoggerFactory.getLogger(ResponseUtils.class);
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Parse response body as JsonObject
     */
    public static JsonObject parseJsonResponse(ResponseEntity<String> response) {
        String body = response.getBody();
        if (body == null || body.isEmpty()) {
            logger.warn("Response body is empty");
            return new JsonObject();
        }
        return JsonParser.parseString(body).getAsJsonObject();
    }

    /**
     * Get string value from response
     */
    public static String getStringValue(ResponseEntity<String> response, String key) {
        JsonObject json = parseJsonResponse(response);
        return json.has(key) ? json.get(key).getAsString() : null;
    }

    /**
     * Get integer value from response
     */
    public static int getIntValue(ResponseEntity<String> response, String key) {
        JsonObject json = parseJsonResponse(response);
        return json.has(key) ? json.get(key).getAsInt() : -1;
    }

    /**
     * Check if response has field
     */
    public static boolean hasField(ResponseEntity<String> response, String key) {
        JsonObject json = parseJsonResponse(response);
        return json.has(key);
    }

    /**
     * Print response for debugging
     */
    public static void printResponse(ResponseEntity<String> response) {
        logger.info("Status Code: {}", response.getStatusCode());
        logger.info("Headers: {}", response.getHeaders());
        if (response.getBody() != null) {
            try {
                JsonObject json = parseJsonResponse(response);
                logger.info("Body:\n{}", gson.toJson(json));
            } catch (Exception e) {
                logger.info("Body (raw):\n{}", response.getBody());
            }
        }
    }
}
