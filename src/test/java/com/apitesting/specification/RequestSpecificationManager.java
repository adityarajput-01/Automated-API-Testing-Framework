
package com.apitesting.specification;

import com.apitesting.config.APIConfig;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpecificationManager {

    // Default specification for local API
    public static RequestSpecification getRequestSpecification() {

        return getRequestSpecification(APIConfig.LOCAL_BASE_URL);
    }

    // Reusable specification for any base URL
    public static RequestSpecification getRequestSpecification(String baseUrl) {

        return new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(APIConfig.CONTENT_TYPE)
                .addFilter(new AllureRestAssured())
                .build();
    }
}
