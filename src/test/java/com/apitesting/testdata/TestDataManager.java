
package com.apitesting.testdata;

public class TestDataManager {

    // POST request test data
    public static String getPostRequestBody() {

        return "{"
                + "\"title\":\"My First API Test\","
                + "\"body\":\"Testing POST Request\","
                + "\"userId\":1"
                + "}";
    }

    // PUT request test data
    public static String getPutRequestBody() {

        return "{"
                + "\"id\":1,"
                + "\"title\":\"Updated API Test\","
                + "\"body\":\"Testing PUT Request\","
                + "\"userId\":1"
                + "}";
    }
}
