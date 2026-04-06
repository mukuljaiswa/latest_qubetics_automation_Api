# Qubetics API Automation Framework

## Overview
This is an enterprise-level API automation framework built using **Java**, **Rest Assured**, **TestNG**, and **Maven**. It is designed to be scalable, maintainable, and clean, following the **Page Object Model (POM)** design pattern adapted for API automation.

## Features
- **Rest Assured**: For robust and readable API HTTP requests.
- **TestNG**: For test execution, grouping, and assertions.
- **Maven**: For dependency management and build execution.
- **Log4j2**: For detailed logging of requests and responses.
- **Allure Reporting**: For generating beautiful, interactive, and comprehensive test reports.
- **Automated Email Notifications**: Python script to send execution results and single-file reports via email.
- **Dockerized Execution**: Containerized multi-stage Docker setup for seamless environment management.

## Tech Stack
- **Language**: Java 17
- **Build Tool**: Maven 3.9+ 
- **HTTP Client**: Rest Assured 5.3.x
- **Test Runner**: TestNG 7.8.x
- **Reporting**: Allure Framework
- **CI/CD**: Docker & Docker Compose
- **Scripting**: Bash & Python 3 (for reports & email)

## Project Structure
```
src/test/java
├── com.qubetics.base
│   └── BaseTest.java          # Base configuration (setup/teardown)
├── com.qubetics.endpoints
│   └── ExplorerEndpoints.java # Constant API paths
├── com.qubetics.tests         # Test classes
│   ├── ExplorerApiTest.java
│   └── ...                    # Other API tests
└── com.qubetics.utils
    ├── ConfigReader.java      # Reads config.properties
    ├── RequestUtil.java       # Reusable RestAssured wrappers
    └── AssertionUtil.java     # Custom assertion helpers

Scripts:
├── Dockerfile                 # Multi-stage Docker setup
├── docker-compose.yml         # Compose configuration
├── run_all.sh                 # Master execution script (Tests + Report + Email + Webhook)
├── generate_report.sh         # Allure single-html report generation
├── serve_report.sh            # Serve Allure local instance
├── post_test_report.sh        # Automate post-test tasks in Docker
└── send_email.py              # Email notification via SMTP
```

## Prerequisites
- **Java**: 17 or higher
- **Maven**: 3.6 or higher
- **Allure CLI**: Installed on your system (for local viewing)
- **Docker / Docker Compose**: (Required for containerized execution)

## Configuration
The framework is configured using `src/test/resources/config.properties`.
```properties
base.url=https://evm-backend.qubetics.work
```

## Running Tests Locally

### 1. One-Click Execution (Recommended)
You can run the entire pipeline end-to-end natively across your machine. This loads your `.env` variables, fires the Maven suite, processes the Allure attachments, and simultaneously pushes out both your Email and Google Chat alerts.
```bash
./run_all.sh
```

### 2. Manual Test Execution
Run just the testing module securely via Maven:
```bash
mvn clean test
```
The test execution metrics and raw JSON files will be generated securely inside `allure-results`.

### 3. View Allure Reports
Start a local Allure web server to review the rich report interactively:
```bash
./serve_report.sh
```

### 3. Generate Single HTML Report
Use the following shell script to combine all allure artifacts into a single portable HTML file (`target/complete_allure_report.html`):
```bash
./generate_report.sh
```

## Automated Email Notifications
After generating the combined Allure HTML report, this framework can send an email containing:
- Test summary metrics
- Green (Pass)/Red (Fail) status badge formatting
- The single-file HTML report as an attachment

To trigger this from the host machine (requires python and env credentials):
```bash
python3 send_email.py
```

## Docker & CI/CD Execution
Please refer to the [README_DOCKER.md](./README_DOCKER.md) for detailed instructions on running this framework within a Docker container using `docker-compose`. This approach does everything autonomously including firing off the test suite, combining allure results, and relaying automated emails to designated recipients.

## Adding New Tests
1. **Add Endpoint**: Update `src/test/java/com/qubetics/endpoints/ExplorerEndpoints.java` with the new API path.
2. **Create Test Class**: Create a new class in `src/test/java/com/qubetics/tests/` extending `BaseTest`.
3. **Write Test**: Use `RequestUtil` to make calls and `AssertionUtil` to validate responses.
4. **Update Suite**: Add the new test class to `testng.xml` (or let it run entirely based on regex).
