package com.qa.ra.utils;

import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Response Validator - Reusable validations for API responses
 */
public class ResponseValidator {

    private static final Logger logger = LoggerFactory.getLogger(ResponseValidator.class);

    /**
     * Validate status code
     */
    public static void validateStatusCode(Response response, int expectedStatus) {
        int actualStatus = response.getStatusCode();
        logger.info("Validating status code. Expected: {}, Actual: {}", expectedStatus, actualStatus);
        assert actualStatus == expectedStatus :
                String.format("Status code mismatch. Expected: %d, Actual: %d", expectedStatus, actualStatus);
    }

    /**
     * Validate field exists in response
     */
    public static void validateFieldExists(Response response, String fieldPath) {
        logger.info("Validating field exists: {}", fieldPath);
        Object value = response.jsonPath().get(fieldPath);
        assert value != null : String.format("Field not found or is null: %s", fieldPath);
    }

    /**
     * Validate field value matches
     */
    public static void validateFieldValue(Response response, String fieldPath, Object expectedValue) {
        logger.info("Validating field value: {} = {}", fieldPath, expectedValue);
        Object actualValue = response.jsonPath().get(fieldPath);
        assert actualValue != null && actualValue.equals(expectedValue) :
                String.format("Expected %s at %s but was %s", expectedValue, fieldPath, actualValue);
    }

    /**
     * Validate field is not empty
     */
    public static void validateFieldNotEmpty(Response response, String fieldPath) {
        logger.info("Validating field not empty: {}", fieldPath);
        Object value = response.jsonPath().get(fieldPath);
        assert value != null && !value.toString().isEmpty() :
                String.format("Field is empty: %s", fieldPath);
    }

    /**
     * Validate array size
     */
    public static void validateArraySize(Response response, String arrayPath, int expectedSize) {
        logger.info("Validating array size: {} = {}", arrayPath, expectedSize);
        int actualSize = response.jsonPath().getList(arrayPath).size();
        assert actualSize == expectedSize :
                String.format("Array size mismatch at %s. Expected: %d, Actual: %d", arrayPath, expectedSize, actualSize);
    }

    /**
     * Validate array not empty
     */
    public static void validateArrayNotEmpty(Response response, String arrayPath) {
        logger.info("Validating array not empty: {}", arrayPath);
        int size = response.jsonPath().getList(arrayPath).size();
        assert size > 0 : String.format("Array is empty: %s", arrayPath);
    }

    /**
     * Validate pagination response
     */
    public static void validatePaginationFields(Response response) {
        logger.info("Validating pagination fields");
        validateFieldExists(response, "page");
        validateFieldExists(response, "per_page");
        validateFieldExists(response, "total");
        validateFieldExists(response, "total_pages");
        validateFieldExists(response, "data");
    }

    /**
     * Validate user object structure
     */
    public static void validateUserStructure(Response response, String userPath) {
        logger.info("Validating user structure at: {}", userPath);
        validateFieldExists(response, userPath + ".id");
        validateFieldExists(response, userPath + ".email");
        validateFieldExists(response, userPath + ".first_name");
        validateFieldExists(response, userPath + ".last_name");
    }

    /**
     * Validate timestamp format (ISO 8601)
     */
    public static void validateTimestampFormat(String timestamp) {
        logger.info("Validating ISO 8601 timestamp: {}", timestamp);
        // Simple regex for ISO 8601 format
        String iso8601Pattern = "^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}.*Z?$";
        assert timestamp.matches(iso8601Pattern) :
                String.format("Timestamp does not match ISO 8601 format: %s", timestamp);
    }

    /**
     * Print response for debugging
     */
    public static void printResponse(Response response) {
        logger.info("Response Status: {}", response.getStatusCode());
        logger.info("Response Body:\n{}", response.prettyPrint());
    }
}
