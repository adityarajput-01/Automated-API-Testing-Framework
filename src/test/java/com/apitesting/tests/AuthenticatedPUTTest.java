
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
public class AuthenticatedPUTTest {

    APIRequestEngine api = new APIRequestEngine();

    @Test
    @Story("Verify authenticated PUT request")
    @Description("Verify that a user can be updated by sending a PUT request with a Bearer Token header.")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyAuthenticatedPutRequest() {

        // Step 1: Create a user
        String createBody = "{"
                + "\"name\":\"User Before Auth Update\","
                + "\"email\":\"before.auth@example.com\""
                + "}";

        Response createResponse = api.sendPostRequestWithBaseUrl(
                APIConfig.LOCAL_BASE_URL,
                APIConfig.LOCAL_USERS_ENDPOINT,
                createBody
        );

        Assert.assertEquals(createResponse.getStatusCode(), 201);

        // Get the newly created user ID
        int userId = createResponse.jsonPath().getInt("id");

        // Step 2: Prepare updated user details
        String updateBody = "{"
                + "\"name\":\"Authenticated Updated User\","
                + "\"email\":\"after.auth@example.com\""
                + "}";

        // Step 3: Send PUT request with Bearer Token
        Response response = api.sendPutRequestWithAuthAndBaseUrl(
                APIConfig.LOCAL_BASE_URL,
                APIConfig.LOCAL_USERS_ENDPOINT + "/" + userId,
                updateBody,
                APIConfig.AUTH_TOKEN
        );

        // Step 4: Validate response
        Assert.assertEquals(response.getStatusCode(), 200);

        String updatedName = response.jsonPath().getString("name");

        Assert.assertEquals(
                updatedName,
                "Authenticated Updated User"
        );

        System.out.println("Updated User ID: " + userId);
        System.out.println("Updated User Name: " + updatedName);
        System.out.println("AUTHENTICATED PUT TEST PASSED!");
    }
}
