
package com.apitesting.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class APIConfig {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = APIConfig.class.getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException("config.properties file not found!");
            }

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException("Unable to load config.properties", e);
        }
    }

    public static final String BASE_URL = properties.getProperty("base.url");
    public static final String CONTENT_TYPE = properties.getProperty("content.type");
    public static final String USERS_ENDPOINT = properties.getProperty("users.endpoint");
    public static final String POSTS_ENDPOINT = properties.getProperty("posts.endpoint");
    public static final String SINGLE_POST_ENDPOINT = properties.getProperty("single.post.endpoint");
    public static final String AUTH_TOKEN = properties.getProperty("auth.token");

    // Local Spring Boot backend configuration
    public static final String LOCAL_BASE_URL = properties.getProperty("local.base.url");
    public static final String LOCAL_USERS_ENDPOINT = properties.getProperty("local.users.endpoint");
}
