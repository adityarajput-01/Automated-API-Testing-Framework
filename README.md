
![Java](https://img.shields.io/badge/Java-21-orange)
![Maven](https://img.shields.io/badge/Maven-Build-blue)
![Rest Assured](https://img.shields.io/badge/Rest--Assured-API%20Testing-green)
![TestNG](https://img.shields.io/badge/TestNG-Testing-red)
![Allure](https://img.shields.io/badge/Allure-Reporting-purple)
![GitHub](https://img.shields.io/badge/GitHub-Repository-black)


# Automated API Testing Framework

## Project Overview

The Automated API Testing Framework is a Java-based automation project designed to test REST APIs automatically. It uses Rest Assured and TestNG to execute API test cases and validate responses.

The framework supports different HTTP methods, data-driven testing, reusable validations, logging, and Allure reporting.

## Technologies Used

- Java
- Maven
- Rest Assured
- TestNG
- Jackson
- Apache POI (Excel test data)
- JSON Schema Validation
- Log4j2
- Allure Report
- IntelliJ IDEA

## Key Features

- GET, POST, PUT and DELETE API testing
- Reusable API request engine
- Request and response specifications
- Status code and response body validation
- Header and content-type validation
- Query parameter and path parameter testing
- Negative API testing
- JSON Schema validation
- Data-driven testing using Excel and JSON
- Response-time validation
- Logging using Log4j2
- Allure test reports

## Project Architecture

The framework follows a reusable layered architecture.

```mermaid
flowchart TD
    A["TestNG Test Suite"] --> B["Test Classes"]
    B --> C["API Request Engine"]
    C --> D["Request Specification Manager"]
    D --> E["Rest Assured"]
    E --> F["REST API Backend"]
    F --> G["API Response"]
    G --> H["Response Validation"]
    H --> I["TestNG Assertions"]
    I --> J["Allure Reports"]

    K["Configuration Properties"] --> C
    L["Excel and JSON Test Data"] --> B
    M["JSON Schema"] --> H
    C --> N["Log4j2 Logging"]
```

### Architecture Components

1. **Config:** Stores API configuration and properties.
2. **Engine:** Executes API requests.
3. **Specification:** Manages reusable request and response specifications.
4. **Test Data:** Provides Excel and JSON test data.
5. **Validation:** Performs response and JSON Schema validation.
6. **Tests:** Contains API test classes.
7. **Reporting:** Generates Allure reports and application logs.

## Project Structure

```text
AutomatedAPITestingFramework/
│
├── src/
│   ├── main/
│   └── test/
│       ├── java/com/apitesting/
│       │   ├── config/
│       │   ├── engine/
│       │   ├── specification/
│       │   ├── testdata/
│       │   ├── tests/
│       │   └── validation/
│       │
│       └── resources/
│           ├── schemas/
│           ├── testdata/
│           ├── config.properties
│           ├── allure.properties
│           └── log4j2.xml
│
├── screenshots/
├── pom.xml
├── README.md
└── local-testng-new.xml
```

## Prerequisites

Install the following:

- JDK
- IntelliJ IDEA
- Git
- Maven (or use the Maven wrapper included in the project)

A local Spring Boot API backend and MySQL database are also required for the local API test suite.

## Backend Setup

The framework's local test suite uses a separate Spring Boot backend.

Start the backend project and ensure it is running at:

`http://localhost:8080`

The users API endpoint is:

`http://localhost:8080/api/users`

Make sure the backend database is configured and available before running local tests.

## Configuration

The test configuration is stored in:

`src/test/resources/config.properties`

Update the base URLs and endpoints according to your environment.

## Running the Tests

1. Open the project in IntelliJ IDEA.
2. Allow Maven dependencies to load.
3. Start the local Spring Boot backend.
4. Run the TestNG suite:

`local-testng-new.xml`

You can also run individual test classes from IntelliJ.

## Allure Reporting

After test execution, generate the Allure report using:

```bash
allure.cmd generate target/allure-results --clean -o allure-report
```

Open the report using:

```bash
allure.cmd open allure-report
```

## Allure Report Screenshots

### Test Execution Overview

![Allure Overview](screenshots/allure-overview.png)

### Test Suite Results

![Allure Suites](screenshots/allure-suites.png)

## Latest Test Execution

The latest full local TestNG suite execution completed successfully:

- Total tests: 40
- Passed: 40
- Failed: 0
- Skipped: 0
- Pass rate: 100%

## Authentication Testing Note

The current authentication test cases send a Bearer token in the request header. The local backend does not currently enforce token validation, so these tests verify request-header handling rather than actual authentication security.

## Conclusion

This project demonstrates API automation using Java, Rest Assured and TestNG. It provides reusable components, multiple types of API validation, data-driven testing and reporting through Allure.