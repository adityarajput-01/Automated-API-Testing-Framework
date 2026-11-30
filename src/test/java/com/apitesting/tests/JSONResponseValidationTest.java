
package com.apitesting.tests;

import com.apitesting.config.APIConfig;

import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class JSONResponseValidationTest {

    @Test
    public void verifyUserResponseData() {

        // Send GET request to local API
        Response response = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT);

        // Validate status code
        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Status code validation failed!"
        );

        // Validate that the user list is not empty
        int totalUsers = response.jsonPath()
                .getList("$").size();

        Assert.assertTrue(
                totalUsers > 0,
                "User list should not be empty!"
        );

        // Validate first user's name
        String userName = response.jsonPath()
                .getString("[0].name");

        Assert.assertEquals(
                userName,
                "Aditya",
                "First user's name validation failed!"
        );

        // Validate first user's email
        String userEmail = response.jsonPath()
                .getString("[0].email");

        Assert.assertEquals(
                userEmail,
                "aditya@example.com",
                "First user's email validation failed!"
        );

        // Print results
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Total Users: " + totalUsers);
        System.out.println("First User Name: " + userName);
        System.out.println("First User Email: " + userEmail);

        System.out.println("JSON RESPONSE VALIDATION PASSED!");
    }
}
