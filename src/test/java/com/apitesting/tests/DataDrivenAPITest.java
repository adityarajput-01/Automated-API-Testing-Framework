
package com.apitesting.tests;

import com.apitesting.config.APIConfig;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DataDrivenAPITest {

    // Provide multiple user IDs
    @DataProvider(name = "userData")
    public Object[][] getUserData() {

        return new Object[][] {
                {1},
                {2},
                {3},
                {4},
                {5}
        };
    }

    // Run the same test for each user ID
    @Test(dataProvider = "userData")
    public void verifyUserWithDifferentIds(int userId) {

        Response response = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT + "/" + userId);

        // Validate status code
        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "User not found for ID: " + userId
        );

        // Validate returned user ID
        int returnedUserId = response.jsonPath().getInt("id");

        Assert.assertEquals(
                returnedUserId,
                userId,
                "Returned user ID does not match requested ID!"
        );

        System.out.println("User ID: " + userId);
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("----------------------");
    }
}
