package com.qa.rt.tests;

import com.qa.rt.client.AuthServiceClient;
import com.qa.rt.client.UserServiceClient;
import org.junit.jupiter.api.BeforeEach;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Base Service Test - Setup and fixtures for RestTemplate tests
 */
public class BaseServiceTest {

    protected static final Logger logger = LoggerFactory.getLogger(BaseServiceTest.class);

    protected UserServiceClient userServiceClient;
    protected AuthServiceClient authServiceClient;

    protected static final String TEST_USER_NAME = "RestTemplate Test User";
    protected static final String TEST_USER_JOB = "QA Automation Engineer";
    protected static final String TEST_USER_NAME_UPDATED = "RestTemplate Test User Updated";

    protected static final String VALID_EMAIL = "eve.holt@reqres.in";
    protected static final String VALID_PASSWORD = "cityslicka";

    @BeforeEach
    public void setUp() {
        logger.info("=== Setting up RestTemplate test ===");
        userServiceClient = new UserServiceClient();
        authServiceClient = new AuthServiceClient();
    }
}
