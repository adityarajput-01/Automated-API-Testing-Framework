
package com.apitesting.tests.local;

import com.apitesting.config.APIConfig;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;

@Feature("Local User API Testing")
public class LocalUserAPITest {

    // Test 1: GET all users
    @Test
    @Story("Retrieve all users")
    @Description("Verify that the API returns all users successfully.")
    public void verifyGetAllUsersAPI() {

        Response response = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT);

        assertEquals(response.getStatusCode(), 200);
        assertFalse(response.jsonPath().getList("$").isEmpty());

        response.prettyPrint();
    }

    // Test 2: POST - Create a new user
    @Test
    @Story("Create a new user")
    @Description("Verify that a new user can be created successfully.")
    public void verifyCreateUserAPI() {

        String requestBody = "{"
                + "\"name\":\"Automation User\","
                + "\"email\":\"automation@example.com\""
                + "}";

        Response response = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .contentType(APIConfig.CONTENT_TYPE)
                .body(requestBody)
                .when()
                .post(APIConfig.LOCAL_USERS_ENDPOINT);

        assertEquals(response.getStatusCode(), 201);
        assertEquals(response.jsonPath().getString("name"), "Automation User");
        assertEquals(response.jsonPath().getString("email"), "automation@example.com");
        assertNotNull(response.jsonPath().getInt("id"));

        response.prettyPrint();
    }

    // Test 3: GET user by ID
    @Test
    @Story("Retrieve user by ID")
    @Description("Verify that a user can be retrieved using a valid user ID.")
    public void verifyGetUserByIdAPI() {

        Response response = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT + "/1");

        assertEquals(response.getStatusCode(), 200);
        assertEquals(response.jsonPath().getInt("id"), 1);
        assertEquals(response.jsonPath().getString("name"), "Aditya");

        response.prettyPrint();
    }

    // Test 4: PUT - Update an existing user
    @Test
    @Story("Update an existing user")
    @Description("Verify that an existing user's details can be updated.")
    public void verifyUpdateUserAPI() {

        String createBody = "{"
                + "\"name\":\"User Before Update\","
                + "\"email\":\"before@example.com\""
                + "}";

        Response createResponse = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .contentType(APIConfig.CONTENT_TYPE)
                .body(createBody)
                .when()
                .post(APIConfig.LOCAL_USERS_ENDPOINT);

        assertEquals(createResponse.getStatusCode(), 201);

        int userId = createResponse.jsonPath().getInt("id");

        String updateBody = "{"
                + "\"name\":\"User After Update\","
                + "\"email\":\"after@example.com\""
                + "}";

        Response updateResponse = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .contentType(APIConfig.CONTENT_TYPE)
                .body(updateBody)
                .when()
                .put(APIConfig.LOCAL_USERS_ENDPOINT + "/" + userId);

        assertEquals(updateResponse.getStatusCode(), 200);
        assertEquals(updateResponse.jsonPath().getString("name"), "User After Update");
        assertEquals(updateResponse.jsonPath().getString("email"), "after@example.com");

        updateResponse.prettyPrint();
    }

    // Test 5: DELETE - Delete a user
    @Test
    @Story("Delete a user")
    @Description("Verify that a user can be deleted and is no longer available.")
    public void verifyDeleteUserAPI() {

        String createBody = "{"
                + "\"name\":\"User To Delete\","
                + "\"email\":\"delete@example.com\""
                + "}";

        Response createResponse = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .contentType(APIConfig.CONTENT_TYPE)
                .body(createBody)
                .when()
                .post(APIConfig.LOCAL_USERS_ENDPOINT);

        assertEquals(createResponse.getStatusCode(), 201);

        int userId = createResponse.jsonPath().getInt("id");

        Response deleteResponse = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .delete(APIConfig.LOCAL_USERS_ENDPOINT + "/" + userId);

        assertEquals(deleteResponse.getStatusCode(), 200);

        Response getResponse = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT + "/" + userId);

        assertEquals(getResponse.getStatusCode(), 404);

        System.out.println("User deleted successfully. User ID: " + userId);
    }

    // Test 6: Negative test - GET a user that does not exist
    @Test
    @Story("Handle invalid user ID")
    @Description("Verify that requesting a non-existing user returns HTTP 404.")
    public void verifyGetNonExistingUserAPI() {

        Response response = given()
                .baseUri(APIConfig.LOCAL_BASE_URL)
                .when()
                .get(APIConfig.LOCAL_USERS_ENDPOINT + "/999999");

        assertEquals(response.getStatusCode(), 404);

        System.out.println("Verified: Non-existing user returns 404 Not Found.");
    }
}
