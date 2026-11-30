
package com.apitesting.tests;

import com.apitesting.config.APIConfig;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ResponseTimeTest {

    @Test
    public void verifyAPIResponseTime() {

        // Send GET request to local API
        Response response = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT);

        // Get response time in milliseconds
        long responseTime = response.getTime();

        // Validate status code
        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Expected HTTP 200 status code!"
        );

        // Validate response time
        Assert.assertTrue(
                responseTime < 5000,
                "API response time exceeded 5000 milliseconds!"
        );

        // Print results
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Time: " + responseTime + " ms");
        System.out.println("API RESPONSE TIME TEST PASSED!");
    }
}
