package com.qa.ra.tests;

import com.qa.ra.client.ApiClient;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.qa.ra.utils.ApiConstants.*;
import static com.qa.ra.utils.ResponseValidator.*;

/**
 * Resource API Tests - Tests for Resource retrieval (read-only)
 * Covers TC_009, TC_010
 */
@DisplayName("Resource API Tests")
class ResourceApiTests extends BaseApiTest {

    private ApiClient apiClient;

    @Override
    public void setUp() {
        super.setUp();
        apiClient = new ApiClient();
    }

    // TC_009
    @Test
    @DisplayName("TC_009: List resources successfully")
    void testListResources() {
        logger.info("Starting: List resources");

        // Act
        Response response = apiClient.get(RESOURCES_ENDPOINT);

        // Assert
        validateStatusCode(response, STATUS_OK);
        validatePaginationFields(response);
        response.then().body("page", org.hamcrest.Matchers.equalTo(1));
        response.then().body("per_page", org.hamcrest.Matchers.equalTo(EXPECTED_RESOURCES_PER_PAGE));
        validateArrayNotEmpty(response, "data");

        // Validate resource structure
        response.then()
                .body("data[0].id", org.hamcrest.Matchers.notNullValue())
                .body("data[0].name", org.hamcrest.Matchers.notNullValue())
                .body("data[0].year", org.hamcrest.Matchers.notNullValue())
                .body("data[0].color", org.hamcrest.Matchers.notNullValue())
                .body("data[0].pantone_value", org.hamcrest.Matchers.notNullValue());

        logger.info("✓ Test passed: List resources");
    }

    // TC_010
    @Test
    @DisplayName("TC_010: Get single resource by ID")
    void testGetResourceById() {
        logger.info("Starting: Get resource by ID");

        int resourceId = 1;
        String endpoint = RESOURCES_ENDPOINT + "/" + resourceId;

        // Act
        Response response = apiClient.get(endpoint);

        // Assert
        validateStatusCode(response, STATUS_OK);
        validateFieldExists(response, "data");
        response.then().body("data.id", org.hamcrest.Matchers.equalTo(resourceId));

        // Validate resource structure
        response.then()
                .body("data.name", org.hamcrest.Matchers.notNullValue())
                .body("data.year", org.hamcrest.Matchers.notNullValue())
                .body("data.color", org.hamcrest.Matchers.notNullValue())
                .body("data.pantone_value", org.hamcrest.Matchers.notNullValue());

        logger.info("✓ Test passed: Get resource by ID");
    }
}
