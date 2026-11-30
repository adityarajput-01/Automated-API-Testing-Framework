
package com.apitesting.tests;

import com.apitesting.config.APIConfig;
import com.apitesting.testdata.ExcelUtils;

import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ExcelDataDrivenTest {

    // Read test data from Excel
    @DataProvider(name = "excelUserData")
    public Object[][] getExcelData() {

        return ExcelUtils.getUserTestData();
    }

    // Execute API test using Excel data
    @Test(dataProvider = "excelUserData")
    public void verifyUserUsingExcelData(
            int userId,
            String expectedName) {

        // Send GET request to local API
        Response response = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT + "/" + userId);

        // Validate API response status
        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "API status code validation failed for user ID: " + userId
        );

        // Validate returned user ID
        int actualUserId = response.jsonPath().getInt("id");

        Assert.assertEquals(
                actualUserId,
                userId,
                "User ID validation failed!"
        );

        // Validate expected name from Excel
        Assert.assertFalse(
                expectedName.trim().isEmpty(),
                "Expected name should not be empty!"
        );

        String actualName = response.jsonPath().getString("name");

        Assert.assertEquals(
                actualName.trim(),
                expectedName.trim(),
                "User name does not match Excel data!"
        );

        // Print results
        System.out.println("Excel User ID: " + userId);
        System.out.println("Excel Expected Name: " + expectedName);
        System.out.println("API Actual Name: " + actualName);
        System.out.println("API Status: " + response.getStatusCode());
        System.out.println("-----------------------------");
    }
}
