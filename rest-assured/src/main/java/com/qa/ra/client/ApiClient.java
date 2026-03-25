package com.qa.ra.client;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.qa.ra.utils.ApiConstants.*;

/**
 * Base API Client - Handles HTTP requests using Rest Assured
 */
public class ApiClient {

    private static final Logger logger = LoggerFactory.getLogger(ApiClient.class);

    protected RequestSpecification requestSpec;

    public ApiClient() {
        initializeRequestSpec();
    }

    /**
     * Initialize request specification with base configuration
     */
    private void initializeRequestSpec() {
        requestSpec = RestAssured.given()
                .baseUri(BASE_URL)
                .contentType(CONTENT_TYPE_JSON)
                .accept(CONTENT_TYPE_JSON)
                .header("User-Agent", "Mozilla/5.0 (Java API Test Client)")
                .relaxedHTTPSValidation() // For non-production environments
                .log().ifValidationFails();
    }

    /**
     * GET request
     */
    public Response get(String endpoint) {
        logger.info("GET request to: {}", endpoint);
        return requestSpec
                .when()
                .get(endpoint);
    }

    /**
     * GET request with query parameters
     */
    public Response get(String endpoint, String paramName, String paramValue) {
        logger.info("GET request to: {} with param: {}={}", endpoint, paramName, paramValue);
        return requestSpec
                .queryParam(paramName, paramValue)
                .when()
                .get(endpoint);
    }

    /**
     * POST request
     */
    public Response post(String endpoint, String body) {
        logger.info("POST request to: {}", endpoint);
        logger.debug("Request body: {}", body);
        return requestSpec
                .body(body)
                .when()
                .post(endpoint);
    }

    /**
     * PUT request
     */
    public Response put(String endpoint, String body) {
        logger.info("PUT request to: {}", endpoint);
        logger.debug("Request body: {}", body);
        return requestSpec
                .body(body)
                .when()
                .put(endpoint);
    }

    /**
     * PATCH request
     */
    public Response patch(String endpoint, String body) {
        logger.info("PATCH request to: {}", endpoint);
        logger.debug("Request body: {}", body);
        return requestSpec
                .body(body)
                .when()
                .patch(endpoint);
    }

    /**
     * DELETE request
     */
    public Response delete(String endpoint) {
        logger.info("DELETE request to: {}", endpoint);
        return requestSpec
                .when()
                .delete(endpoint);
    }

    /**
     * Reset request spec for next request (important for test isolation)
     */
    public void resetRequestSpec() {
        logger.debug("Resetting request specification");
        initializeRequestSpec();
    }
}
