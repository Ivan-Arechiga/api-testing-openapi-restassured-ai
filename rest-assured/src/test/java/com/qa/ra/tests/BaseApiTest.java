package com.qa.ra.tests;

import com.qa.ra.client.AuthApiClient;
import com.qa.ra.client.UserApiClient;
import org.junit.jupiter.api.BeforeEach;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Base Test Class - Provides setup and common fixtures for all API tests
 */
public class BaseApiTest {

    protected static final Logger logger = LoggerFactory.getLogger(BaseApiTest.class);

    protected UserApiClient userApiClient;
    protected AuthApiClient authApiClient;

    @BeforeEach
    public void setUp() {
        logger.info("=== Setting up test ===");
        userApiClient = new UserApiClient();
        authApiClient = new AuthApiClient();
    }

    /**
     * Utility method to pause execution (use sparingly)
     */
    protected void pause(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            logger.warn("Sleep interrupted", e);
        }
    }
}
