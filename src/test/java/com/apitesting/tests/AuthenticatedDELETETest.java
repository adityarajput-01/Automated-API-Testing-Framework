
package com.apitesting.tests;

import com.apitesting.config.APIConfig;
import com.apitesting.engine.APIRequestEngine;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Automated API Testing Framework")
@Feature("Bearer Token Authentication")
public class AuthenticatedDELETETest {

    APIRequestEngine api = new APIRequestEngine();

    @Test
    @Story("Verify authenticated DELETE request")
    @Description("Verify that a user can be deleted by sending a DELETE request with a Bearer Token header.")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyAuthenticatedDeleteRequest() {

        // Step 1: Create a user
        String requestBody = "{"
                + "\"name\":\"User To Delete\","
                + "\"email\":\"delete.auth@example.com\""
                + "}";

        Response createResponse = api.sendPostRequestWithBaseUrl(
                APIConfig.LOCAL_BASE_URL,
                APIConfig.LOCAL_USERS_ENDPOINT,
                requestBody
        );

        Assert.assertEquals(createResponse.getStatusCode(), 201);

        // Get generated user ID
        int userId = createResponse.jsonPath().getInt("id");

        // Step 2: Delete the created user with Bearer Token
        Response response = api.sendDeleteRequestWithAuthAndBaseUrl(
                APIConfig.LOCAL_BASE_URL,
                APIConfig.LOCAL_USERS_ENDPOINT + "/" + userId,
                APIConfig.AUTH_TOKEN
        );

        // Step 3: Validate DELETE response
        Assert.assertEquals(response.getStatusCode(), 200);

        System.out.println("Deleted User ID: " + userId);
        System.out.println("DELETE Status Code: "
                + response.getStatusCode());

        System.out.println("AUTHENTICATED DELETE TEST PASSED!");
    }
}
