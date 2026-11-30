
package com.apitesting.tests;

import com.apitesting.config.APIConfig;
import com.apitesting.engine.APIRequestEngine;
import com.apitesting.validation.APIValidation;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

import io.restassured.response.Response;

import org.testng.annotations.Test;

@Epic("Automated API Testing Framework")
@Feature("Reusable API Validations")
public class ReusableValidationTest {

    APIRequestEngine api = new APIRequestEngine();

    @Test
    @Story("Validate API response details")
    @Description("Verify status code, content type, response header, JSON field and response body.")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyReusableValidations() {

        // Send GET request to local backend
        Response response = api.sendGetRequestWithBaseUrl(
                APIConfig.LOCAL_BASE_URL,
                APIConfig.LOCAL_USERS_ENDPOINT + "/1"
        );

        // 1. Validate status code
        APIValidation.validateStatusCode(
                response, 200
        );

        // 2. Validate content type
        APIValidation.validateContentType(
                response, "application/json"
        );

        // 3. Validate response header
        APIValidation.validateHeader(
                response,
                "Content-Type",
                "application/json"
        );

        // 4. Validate JSON response field
        APIValidation.validateJSONField(
                response,
                "id",
                1
        );

        // 5. Validate response body
        APIValidation.validateResponseBodyNotEmpty(
                response
        );

        System.out.println(
                "ALL REUSABLE VALIDATIONS PASSED!"
        );
    }
}
