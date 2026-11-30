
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
public class AuthenticatedPOSTTest {

    APIRequestEngine api = new APIRequestEngine();

    @Test
    @Story("Verify authenticated POST request")
    @Description("Verify that a user can be created by sending a POST request with a Bearer Token header.")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyAuthenticatedPostRequest() {

        // Step 1: Prepare request body
        String requestBody = "{"
                + "\"name\":\"Authenticated API Test\","
                + "\"email\":\"authenticated.api@example.com\""
                + "}";

        // Step 2: Send authenticated POST request
        Response response = api.sendPostRequestWithAuthAndBaseUrl(
                APIConfig.LOCAL_BASE_URL,
                APIConfig.LOCAL_USERS_ENDPOINT,
                requestBody,
                APIConfig.AUTH_TOKEN
        );

        // Step 3: Validate response status
        Assert.assertEquals(response.getStatusCode(), 201);

        // Step 4: Validate response data
        String actualName = response.jsonPath().getString("name");
        String actualEmail = response.jsonPath().getString("email");

        Assert.assertEquals(actualName, "Authenticated API Test");
        Assert.assertEquals(actualEmail, "authenticated.api@example.com");

        int userId = response.jsonPath().getInt("id");

        System.out.println("Created User ID: " + userId);
        System.out.println("Created User Name: " + actualName);
        System.out.println("POST Status Code: " + response.getStatusCode());
        System.out.println("AUTHENTICATED POST TEST PASSED!");
    }
}
