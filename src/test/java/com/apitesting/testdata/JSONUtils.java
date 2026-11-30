
package com.apitesting.testdata;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class JSONUtils {

    public static Object[][] getUserTestData() {

        List<Object[]> testData = new ArrayList<>();

        try (InputStream input = JSONUtils.class
                .getClassLoader()
                .getResourceAsStream("testdata/UserTestData.json")) {

            if (input == null) {
                throw new RuntimeException(
                        "UserTestData.json file not found!"
                );
            }

            ObjectMapper mapper = new ObjectMapper();

            JsonNode rootNode = mapper.readTree(input);

            for (JsonNode userNode : rootNode) {

                int userId = userNode
                        .get("userId")
                        .asInt();

                String expectedName = userNode
                        .get("expectedName")
                        .asText();

                testData.add(new Object[]{
                        userId,
                        expectedName
                });
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error reading JSON test data", e
            );
        }

        return testData.toArray(new Object[0][]);
    }
}
