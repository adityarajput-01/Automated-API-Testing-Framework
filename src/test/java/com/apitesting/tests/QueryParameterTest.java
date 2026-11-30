
package com.apitesting.tests;

import com.apitesting.config.APIConfig;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class QueryParameterTest {

    @Test
    public void verifyQueryParameter() {

        // Create query parameters
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("id", 1);

        // Send GET request with query parameters
        Response response = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .queryParams(queryParams)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT);

        // Validate status code
        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Expected HTTP 200 status code!"
        );

        // Validate returned user ID
        int userId = response.jsonPath().getInt("[0].id");

        Assert.assertEquals(
                userId,
                1,
                "Query parameter filtering failed!"
        );

        // Print result
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("User ID: " + userId);
        System.out.println("QUERY PARAMETER TEST PASSED!");
    }
}
