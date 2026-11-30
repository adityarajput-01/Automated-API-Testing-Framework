
package com.apitesting.tests.advanced;

import com.apitesting.config.APIConfig;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class SchemaValidationTest {

    @Test
    public void verifyUserResponseSchema() {

        // Send GET request to local Spring Boot backend
        Response response = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT + "/1");

        // Validate HTTP status code
        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Status code validation failed!"
        );

        // Validate JSON response against schema
        response.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath(
                        "schemas/UserSchema.json"
                ));

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("JSON SCHEMA VALIDATION PASSED!");
    }
}
