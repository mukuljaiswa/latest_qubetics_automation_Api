# Docker Setup for Qubetics API Automation

This project is containerized using a multi-stage Docker build to ensure consistent test execution and efficient report generation.

## Prerequisites

- Docker installed on your machine.
- (Optional) Docker Compose installed.

## Files Created

- `Dockerfile`: Multi-stage build (Maven 3.9.9 + JDK 17).
- `.dockerignore`: Excludes unnecessary files (target, allure-results, etc.) from the build context.
- `docker-compose.yml`: Simplifies execution with volume mapping and environment variables.

## Building the Image

To build the Docker image, run the following command in the project root:

```bash
docker build -t qubetics-automation .
```

> **Note**: The build stage runs `mvn clean test` to populate the local Maven repository (`/root/.m2`) which is then carried over to the runtime stage to prevent re-downloads during execution.

## Running the Tests

### Using Docker Compose (Recommended)

1. Create a `.env` file in the project root with your email credentials:

```env
EMAIL_SENDER=qa.antier@antiersolutions.com
EMAIL_PASSWORD=hfyeapdjmbkccqst
EMAIL_RECIPIENTS=mukul.jaiswal@antiersolutions.com
```

2. Run the automation suite:

```bash
docker-compose up
```

### Using Docker Run

```bash
docker run --rm \
  -e EMAIL_SENDER="qa.antier@antiersolutions.com" \
  -e EMAIL_PASSWORD="hfyeapdjmbkccqst" \
  -e EMAIL_RECIPIENTS="mukul.jaiswal@antiersolutions.com" \
  -v $(pwd)/target:/app/target \
  -v $(pwd)/allure-results:/app/allure-results \
  qubetics-automation
```

## How it Works

1. **Multi-Stage Build**:
   - **Stage 1 (Builder)**: Uses `maven:3.9.9-eclipse-temurin-17` to compile code and run tests. This caches all dependencies in `/root/.m2`.
   - **Stage 2 (Runtime)**: A lightweight image that copies the project and the cached `.m2` repository. This ensures that `mvn test` starts instantly without downloading dependencies.
2. **Tools Included**: Python 3, Allure CLI 2.24.0, and `allure-combine`.
3. **Automatic Reporting**: The `post_test_report.sh` script is triggered after tests to generate a consolidated HTML report and send it via email.
4. **Persistence**: The `target` and `allure-results` folders are mapped to your local machine via volumes.
