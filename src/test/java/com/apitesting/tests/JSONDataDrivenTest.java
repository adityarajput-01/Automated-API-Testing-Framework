
package com.apitesting.tests;

import com.apitesting.config.APIConfig;
import com.apitesting.testdata.JSONUtils;

import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class JSONDataDrivenTest {

    // Read test data from JSON file
    @DataProvider(name = "jsonUserData")
    public Object[][] getJSONData() {

        return JSONUtils.getUserTestData();
    }

    // Execute API test using JSON data
    @Test(dataProvider = "jsonUserData")
    public void verifyUserUsingJSONData(
            int userId,
            String expectedName) {

        // Send GET request to local API
        Response response = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT + "/" + userId);

        // Validate status code
        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "API status code validation failed for user ID: " + userId
        );

        // Validate user ID
        int actualUserId = response.jsonPath().getInt("id");

        Assert.assertEquals(
                actualUserId,
                userId,
                "User ID validation failed!"
        );

        // Validate actual user name against JSON data
        String actualName = response.jsonPath().getString("name");

        Assert.assertEquals(
                actualName.trim(),
                expectedName.trim(),
                "User name validation failed for user ID: " + userId
        );

        // Print results
        System.out.println("JSON User ID: " + userId);
        System.out.println("Expected Name: " + expectedName);
        System.out.println("Actual Name: " + actualName);
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("-----------------------------");
    }
}
