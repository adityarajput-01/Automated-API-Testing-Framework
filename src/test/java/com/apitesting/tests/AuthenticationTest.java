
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
public class AuthenticationTest {

    APIRequestEngine api = new APIRequestEngine();

    @Test
    @Story("Verify authenticated GET request")
    @Description("Verify that the API returns user details when a Bearer Token is included in the request header.")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyBearerTokenRequest() {

        // Step 1: Create a user
        String requestBody = "{"
                + "\"name\":\"Authenticated GET User\","
                + "\"email\":\"authenticated.get@example.com\""
                + "}";

        Response createResponse = api.sendPostRequestWithBaseUrl(
                APIConfig.LOCAL_BASE_URL,
                APIConfig.LOCAL_USERS_ENDPOINT,
                requestBody
        );

        Assert.assertEquals(createResponse.getStatusCode(), 201);

        // Step 2: Get generated user ID
        int userId = createResponse.jsonPath().getInt("id");

        // Step 3: Send authenticated GET to local backend
        Response response = api.sendGetRequestWithAuthAndBaseUrl(
                APIConfig.LOCAL_BASE_URL,
                APIConfig.LOCAL_USERS_ENDPOINT + "/" + userId,
                APIConfig.AUTH_TOKEN
        );

        // Step 4: Validate response
        Assert.assertEquals(response.getStatusCode(), 200);

        String actualName = response.jsonPath().getString("name");

        Assert.assertEquals(
                actualName,
                "Authenticated GET User"
        );

        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + actualName);
        System.out.println("GET Status Code: " + response.getStatusCode());
        System.out.println("AUTHENTICATED GET TEST PASSED!");
    }
}
