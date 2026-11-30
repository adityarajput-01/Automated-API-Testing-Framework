
package com.apitesting.tests;

import com.apitesting.config.APIConfig;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.greaterThan;

public class FirstAPITest {

    // Test Case 1: Verify status code
    @Test
    public void verifyStatusCode() {

        given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT)
                .then()
                .statusCode(200);

        System.out.println("TC_01: Status Code PASSED");
    }

    // Test Case 2: Verify that users are available
    @Test
    public void verifyTotalUsers() {

        given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT)
                .then()
                .body("size()", greaterThan(0));

        System.out.println("TC_02: Total Users Validation PASSED");
    }

    // Test Case 3: Verify first user's name
    @Test
    public void verifyFirstUserName() {

        given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT)
                .then()
                .body("[0].name", equalTo("Aditya"));

        System.out.println("TC_03: User Name PASSED");
    }

    // Test Case 4: Verify response content type
    @Test
    public void verifyContentType() {

        given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT)
                .then()
                .header(
                        "Content-Type",
                        containsString("application/json")
                );

        System.out.println("TC_04: Content Type PASSED");
    }
}
