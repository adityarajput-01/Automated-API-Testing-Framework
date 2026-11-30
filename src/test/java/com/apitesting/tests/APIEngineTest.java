
package com.apitesting.tests;

import com.apitesting.config.APIConfig;
import com.apitesting.engine.APIRequestEngine;
import com.apitesting.specification.ResponseSpecificationManager;

import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.Test;

public class APIEngineTest {

    APIRequestEngine api = new APIRequestEngine();

    // Test 1: GET all users
    @Test
    public void verifyGetRequest() {

        Response response = api.sendGetRequestWithBaseUrl(
                APIConfig.LOCAL_BASE_URL,
                APIConfig.LOCAL_USERS_ENDPOINT
        );

        // Validate response using reusable response specification
        response.then()
                .spec(ResponseSpecificationManager.getResponseSpecification());

        System.out.println("GET Request Status: "
                + response.getStatusCode());

        System.out.println("GET Request PASSED!");
    }

    // Test 2: POST - Create user
    @Test
    public void verifyPostRequest() {

        String requestBody = "{"
                + "\"name\":\"API Engine User\","
                + "\"email\":\"engine@example.com\""
                + "}";

        Response response = api.sendPostRequestWithBaseUrl(
                APIConfig.LOCAL_BASE_URL,
                APIConfig.LOCAL_USERS_ENDPOINT,
                requestBody
        );

        Assert.assertEquals(response.getStatusCode(), 201);

        Assert.assertEquals(
                response.jsonPath().getString("name"),
                "API Engine User"
        );

        System.out.println("POST Request Status: "
                + response.getStatusCode());

        System.out.println("POST Request PASSED!");
    }

    // Test 3: PUT - Update user
    @Test
    public void verifyPutRequest() {

        String createBody = "{"
                + "\"name\":\"User Before Update\","
                + "\"email\":\"before.engine@example.com\""
                + "}";

        Response createResponse = api.sendPostRequestWithBaseUrl(
                APIConfig.LOCAL_BASE_URL,
                APIConfig.LOCAL_USERS_ENDPOINT,
                createBody
        );

        Assert.assertEquals(createResponse.getStatusCode(), 201);

        int userId = createResponse.jsonPath().getInt("id");

        String updateBody = "{"
                + "\"name\":\"User After Update\","
                + "\"email\":\"after.engine@example.com\""
                + "}";

        Response response = api.sendPutRequestWithBaseUrl(
                APIConfig.LOCAL_BASE_URL,
                APIConfig.LOCAL_USERS_ENDPOINT + "/" + userId,
                updateBody
        );

        Assert.assertEquals(response.getStatusCode(), 200);

        Assert.assertEquals(
                response.jsonPath().getString("name"),
                "User After Update"
        );

        System.out.println("PUT Request Status: "
                + response.getStatusCode());

        System.out.println("PUT Request PASSED!");
    }

    // Test 4: DELETE user
    @Test
    public void verifyDeleteRequest() {

        String createBody = "{"
                + "\"name\":\"User To Delete\","
                + "\"email\":\"delete.engine@example.com\""
                + "}";

        Response createResponse = api.sendPostRequestWithBaseUrl(
                APIConfig.LOCAL_BASE_URL,
                APIConfig.LOCAL_USERS_ENDPOINT,
                createBody
        );

        Assert.assertEquals(createResponse.getStatusCode(), 201);

        int userId = createResponse.jsonPath().getInt("id");

        Response response = api.sendDeleteRequestWithBaseUrl(
                APIConfig.LOCAL_BASE_URL,
                APIConfig.LOCAL_USERS_ENDPOINT + "/" + userId
        );

        Assert.assertEquals(response.getStatusCode(), 200);

        System.out.println("DELETE Request Status: "
                + response.getStatusCode());

        System.out.println("DELETE Request PASSED!");
    }
}
