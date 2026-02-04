# Qubetics API Automation Framework

## Overview
This is an enterprise-level API automation framework built using **Java**, **Rest Assured**, **TestNG**, and **Maven**. It is designed to be scalable, maintainable, and clean, following the **Page Object Model (POM)** design pattern adapted for API automation.

## Features
- **Rest Assured**: For robust and readable API HTTP requests.
- **TestNG**: For test execution, grouping, and assertions.
- **Maven**: For dependency management and build execution.
- **Log4j2**: For detailed logging of requests and responses.
- **Separation of Concerns**: Dedicated layers for endpoints, request utilities, assertions, and tests.
- **Configurable**: Centralized configuration via `config.properties`.
- **Reporting**: Comprehensive HTML reports generated via Maven Surefire.

## Tech Stack
- **Language**: Java 17
- **Build Tool**: Maven
- **HTTP Client**: Rest Assured 5.3.x
- **Test Runner**: TestNG 7.8.x
- **Logging**: Log4j2
- **JSON Processing**: Jackson Databind

## Project Structure
```
src/test/java
├── com.qubetics.base
│   └── BaseTest.java          # Base configuration (setup/teardown)
├── com.qubetics.endpoints
│   └── ExplorerEndpoints.java # Constant API paths
├── com.qubetics.tests         # Test classes
│   ├── ExplorerApiTest.java
│   ├── TransactionsApiTest.java
│   ├── BlocksApiTest.java
│   ├── TokensApiTest.java
│   ├── ValidatorsApiTest.java
│   └── ContractsApiTest.java
└── com.qubetics.utils
    ├── ConfigReader.java      # Reads config.properties
    ├── RequestUtil.java       # Reusable RestAssured wrappers
    └── AssertionUtil.java     # Custom assertion helpers
```

## Prerequisites
- **Java**: 17 or higher
- **Maven**: 3.6 or higher

## Configuration
The framework is configured using `src/test/resources/config.properties`.
```properties
base.url=https://evm-backend.qubetics.work
```

## Running Tests

### 1. Execute All Tests
Run the entire test suite using Maven:
```bash
mvn clean test
```

### 2. Run Tests & Generate Report
Run a single command to execute tests and generate the report:
```bash
mvn clean test
```
The report generation is now bound to the test phase.

### 3. View Reports
After execution, a **Single File HTML Report** is generated:
- **Location**: `target/Qubetics_API_Report.html`
- **Instructions**: Open this file in **Chrome/Firefox/Edge**. No server required.

- **Surefire Report**: `target/site/surefire-report.html`
- **Emailable Report**: `target/surefire-reports/emailable-report.html`

## Adding New Tests
1.  **Add Endpoint**: Update `src/test/java/com/qubetics/endpoints/ExplorerEndpoints.java` with the new API path.
2.  **Create Test Class**: Create a new class in `src/test/java/com/qubetics/tests/` extending `BaseTest`.
3.  **Write Test**: Use `RequestUtil` to make calls and `AssertionUtil` to validate responses.
4.  **Update Suite**: Add the new test class to `testng.xml` (if manual suite management is preferred, otherwise TestNG picks it up).

## Console Output
Logs are printed to the console during execution, showing the full Request and Response details for debugging.

```
Request method: GET
Request URI:    https://evm-backend.qubetics.work/qubetics/explorer/current-token-price
...
HTTP/1.1 200 OK
Content-Type: application/json; charset=utf-8
...
```
