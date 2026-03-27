package com.auc.edu.testcases;

import com.auc.edu.utils.ConfigReader;
import com.auc.edu.utils.LoggerUtil;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.BeforeAll;

/**
 * Base class for all API tests.
 * Sets up RestAssured configuration once before all tests run.
 */
public class ApiBaseTest {

    private static final Logger log = LoggerUtil.getLogger(ApiBaseTest.class);

    @BeforeAll
    public static void setUpApi() {
        // Set the base URL for all API requests
        // Instead of writing full URL every time, we just write the endpoint
        RestAssured.baseURI = ConfigReader.getApiBaseUrl();

        // Log every request and response to terminal — great for debugging
        RestAssured.filters(
            new RequestLoggingFilter(),
            new ResponseLoggingFilter()
        );

        log.info("✅ API Base URL set to: {}", RestAssured.baseURI);
    }
}