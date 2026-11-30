
package com.apitesting.engine;

import com.apitesting.specification.RequestSpecificationManager;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class APIRequestEngine {

    private static final Logger logger =
            LogManager.getLogger(APIRequestEngine.class);

    // Create request specification using selected base URL
    private RequestSpecification getRequest(String baseUrl) {
        return RequestSpecificationManager
                .getRequestSpecification(baseUrl);
    }

    // 1. GET request
    public Response sendGetRequest(String endpoint) {
        return sendGetRequestWithBaseUrl(null, endpoint);
    }

    public Response sendGetRequestWithBaseUrl(
            String baseUrl, String endpoint) {

        RequestSpecification request = baseUrl == null
                ? RequestSpecificationManager.getRequestSpecification()
                : getRequest(baseUrl);

        logger.info("========== GET REQUEST ==========");
        logger.info("Endpoint: {}", endpoint);

        try {
            Response response = given()
                    .spec(request)
                    .log().all()
                    .when()
                    .get(endpoint);

            logger.info("Response Status: {}", response.getStatusCode());
            response.then().log().body();
            return response;

        } catch (Exception e) {
            logger.error("GET request failed: {}", endpoint, e);
            throw e;
        }
    }

    // 2. GET request with query parameters
    public Response sendGetRequest(
            String endpoint,
            Map<String, Object> queryParams) {

        RequestSpecification request =
                RequestSpecificationManager.getRequestSpecification();

        logger.info("========== GET REQUEST WITH QUERY PARAMETERS ==========");

        try {
            Response response = given()
                    .spec(request)
                    .queryParams(queryParams)
                    .log().all()
                    .when()
                    .get(endpoint);

            logger.info("Response Status: {}", response.getStatusCode());
            response.then().log().body();
            return response;

        } catch (Exception e) {
            logger.error("GET request with query parameters failed", e);
            throw e;
        }
    }

    // 3. GET request with path parameter
    public Response sendGetRequestWithPathParam(
            String endpoint,
            String parameterName,
            Object parameterValue) {

        RequestSpecification request =
                RequestSpecificationManager.getRequestSpecification();

        logger.info("========== GET REQUEST WITH PATH PARAMETER ==========");

        try {
            Response response = given()
                    .spec(request)
                    .pathParam(parameterName, parameterValue)
                    .log().all()
                    .when()
                    .get(endpoint + "/{" + parameterName + "}");

            logger.info("Response Status: {}", response.getStatusCode());
            response.then().log().body();
            return response;

        } catch (Exception e) {
            logger.error("GET request with path parameter failed", e);
            throw e;
        }
    }

    // 4. Authenticated GET request
    public Response sendGetRequestWithAuth(
            String endpoint,
            String token) {

        return sendGetRequestWithAuthAndBaseUrl(
                null, endpoint, token);
    }

    // Authenticated GET request with custom base URL
    public Response sendGetRequestWithAuthAndBaseUrl(
            String baseUrl,
            String endpoint,
            String token) {

        RequestSpecification request = baseUrl == null
                ? RequestSpecificationManager.getRequestSpecification()
                : getRequest(baseUrl);

        logger.info("========== AUTHENTICATED GET REQUEST ==========");

        try {
            Response response = given()
                    .spec(request)
                    .header("Authorization", "Bearer " + token)
                    .log().all()
                    .when()
                    .get(endpoint);

            logger.info("Response Status: {}", response.getStatusCode());
            response.then().log().body();
            return response;

        } catch (Exception e) {
            logger.error("Authenticated GET request failed", e);
            throw e;
        }
    }

    // 5. GET request with query parameters
    // Existing method retained above.

    // 6. POST request
    public Response sendPostRequest(
            String endpoint,
            Object requestBody) {

        return sendPostRequestWithBaseUrl(null, endpoint, requestBody);
    }

    public Response sendPostRequestWithBaseUrl(
            String baseUrl,
            String endpoint,
            Object requestBody) {

        RequestSpecification request = baseUrl == null
                ? RequestSpecificationManager.getRequestSpecification()
                : getRequest(baseUrl);

        logger.info("========== POST REQUEST ==========");

        try {
            Response response = given()
                    .spec(request)
                    .body(requestBody)
                    .log().all()
                    .when()
                    .post(endpoint);

            logger.info("Response Status: {}", response.getStatusCode());
            response.then().log().body();
            return response;

        } catch (Exception e) {
            logger.error("POST request failed: {}", endpoint, e);
            throw e;
        }
    }

    // 7. Authenticated POST request
    public Response sendPostRequestWithAuth(
            String endpoint,
            Object requestBody,
            String token) {

        return sendPostRequestWithAuthAndBaseUrl(
                null, endpoint, requestBody, token);
    }

    public Response sendPostRequestWithAuthAndBaseUrl(
            String baseUrl,
            String endpoint,
            Object requestBody,
            String token) {

        RequestSpecification request = baseUrl == null
                ? RequestSpecificationManager.getRequestSpecification()
                : getRequest(baseUrl);

        logger.info("========== AUTHENTICATED POST REQUEST ==========");

        try {
            Response response = given()
                    .spec(request)
                    .header("Authorization", "Bearer " + token)
                    .body(requestBody)
                    .log().all()
                    .when()
                    .post(endpoint);

            logger.info("Response Status: {}", response.getStatusCode());
            response.then().log().body();
            return response;

        } catch (Exception e) {
            logger.error("Authenticated POST request failed", e);
            throw e;
        }
    }

    // 8. PUT request
    public Response sendPutRequest(
            String endpoint,
            Object requestBody) {

        return sendPutRequestWithBaseUrl(null, endpoint, requestBody);
    }

    public Response sendPutRequestWithBaseUrl(
            String baseUrl,
            String endpoint,
            Object requestBody) {

        RequestSpecification request = baseUrl == null
                ? RequestSpecificationManager.getRequestSpecification()
                : getRequest(baseUrl);

        logger.info("========== PUT REQUEST ==========");

        try {
            Response response = given()
                    .spec(request)
                    .body(requestBody)
                    .log().all()
                    .when()
                    .put(endpoint);

            logger.info("Response Status: {}", response.getStatusCode());
            response.then().log().body();
            return response;

        } catch (Exception e) {
            logger.error("PUT request failed: {}", endpoint, e);
            throw e;
        }
    }

    // 9. Authenticated PUT request
    public Response sendPutRequestWithAuth(
            String endpoint,
            Object requestBody,
            String token) {

        return sendPutRequestWithAuthAndBaseUrl(
                null, endpoint, requestBody, token);
    }

    public Response sendPutRequestWithAuthAndBaseUrl(
            String baseUrl,
            String endpoint,
            Object requestBody,
            String token) {

        RequestSpecification request = baseUrl == null
                ? RequestSpecificationManager.getRequestSpecification()
                : getRequest(baseUrl);

        logger.info("========== AUTHENTICATED PUT REQUEST ==========");

        try {
            Response response = given()
                    .spec(request)
                    .header("Authorization", "Bearer " + token)
                    .body(requestBody)
                    .log().all()
                    .when()
                    .put(endpoint);

            logger.info("Response Status: {}", response.getStatusCode());
            response.then().log().body();
            return response;

        } catch (Exception e) {
            logger.error("Authenticated PUT request failed", e);
            throw e;
        }
    }

    // 10. DELETE request
    public Response sendDeleteRequest(String endpoint) {
        return sendDeleteRequestWithBaseUrl(null, endpoint);
    }

    public Response sendDeleteRequestWithBaseUrl(
            String baseUrl,
            String endpoint) {

        RequestSpecification request = baseUrl == null
                ? RequestSpecificationManager.getRequestSpecification()
                : getRequest(baseUrl);

        logger.info("========== DELETE REQUEST ==========");

        try {
            Response response = given()
                    .spec(request)
                    .log().all()
                    .when()
                    .delete(endpoint);

            logger.info("Response Status: {}", response.getStatusCode());
            response.then().log().body();
            return response;

        } catch (Exception e) {
            logger.error("DELETE request failed: {}", endpoint, e);
            throw e;
        }
    }

    // 11. Authenticated DELETE request
    public Response sendDeleteRequestWithAuth(
            String endpoint,
            String token) {

        return sendDeleteRequestWithAuthAndBaseUrl(
                null, endpoint, token);
    }

    public Response sendDeleteRequestWithAuthAndBaseUrl(
            String baseUrl,
            String endpoint,
            String token) {

        RequestSpecification request = baseUrl == null
                ? RequestSpecificationManager.getRequestSpecification()
                : getRequest(baseUrl);

        logger.info("========== AUTHENTICATED DELETE REQUEST ==========");

        try {
            Response response = given()
                    .spec(request)
                    .header("Authorization", "Bearer " + token)
                    .log().all()
                    .when()
                    .delete(endpoint);

            logger.info("Response Status: {}", response.getStatusCode());
            response.then().log().body();
            return response;

        } catch (Exception e) {
            logger.error("Authenticated DELETE request failed", e);
            throw e;
        }
    }
}
