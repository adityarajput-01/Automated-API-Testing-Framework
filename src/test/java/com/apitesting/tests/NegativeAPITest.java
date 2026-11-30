
package com.apitesting.tests;

import com.apitesting.config.APIConfig;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

@Feature("Negative API Testing")
public class NegativeAPITest {

    @Test
    @Story("Verify invalid user ID")
    @Description("Verify that requesting a non-existing user returns HTTP 404.")
    public void verifyInvalidUserId() {

        // Send GET request for a user that does not exist
        Response response = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT + "/999999");

        // Validate HTTP status code
        Assert.assertEquals(
                response.getStatusCode(),
                404,
                "Expected HTTP 404 for an invalid user ID!"
        );

        // Get response body
        String responseBody = response.asString();

        // Print response details
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + responseBody);

        System.out.println("NEGATIVE API TEST PASSED!");
    }
}
