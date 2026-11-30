
package com.apitesting.tests;

import com.apitesting.config.APIConfig;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PathParameterTest {

    @Test
    public void verifyPathParameter() {

        // Send GET request with path parameter
        Response response = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .pathParam("userId", 1)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT + "/{userId}");

        // Validate status code
        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Expected HTTP 200 status code!"
        );

        // Validate returned user ID
        int userId = response.jsonPath().getInt("id");

        Assert.assertEquals(
                userId,
                1,
                "Path parameter validation failed!"
        );

        // Print result
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("User ID: " + userId);
        System.out.println("PATH PARAMETER TEST PASSED!");
    }
}
