
package com.apitesting.validation;

import io.restassured.response.Response;
import org.testng.Assert;

public class APIValidation {

    // 1. Validate HTTP status code
    public static void validateStatusCode(
            Response response,
            int expectedStatusCode) {

        Assert.assertEquals(
                response.getStatusCode(),
                expectedStatusCode,
                "Status code validation failed!"
        );

        System.out.println("Status Code Validation PASSED!");
    }

    // 2. Validate response content type
    public static void validateContentType(
            Response response,
            String expectedContentType) {

        String actualContentType = response.getContentType();

        Assert.assertTrue(
                actualContentType != null
                        && actualContentType.contains(expectedContentType),
                "Content type validation failed!"
        );

        System.out.println("Content Type Validation PASSED!");
    }

    // 3. Validate response header
    public static void validateHeader(
            Response response,
            String headerName,
            String expectedValue) {

        String actualValue = response.getHeader(headerName);

        Assert.assertTrue(
                actualValue != null
                        && actualValue.contains(expectedValue),
                "Header validation failed: " + headerName
        );

        System.out.println(
                "Header Validation PASSED: " + headerName
        );
    }

    // 4. Validate JSON response field
    public static void validateJSONField(
            Response response,
            String jsonPath,
            Object expectedValue) {

        Object actualValue = response.jsonPath().get(jsonPath);

        Assert.assertEquals(
                actualValue,
                expectedValue,
                "JSON field validation failed: " + jsonPath
        );

        System.out.println(
                "JSON Field Validation PASSED: " + jsonPath
        );
    }

    // 5. Validate response body is not empty
    public static void validateResponseBodyNotEmpty(
            Response response) {

        Assert.assertFalse(
                response.asString().trim().isEmpty(),
                "Response body should not be empty!"
        );

        System.out.println("Response Body Validation PASSED!");
    }
}
