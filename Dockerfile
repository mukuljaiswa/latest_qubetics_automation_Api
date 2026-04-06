############################
# Stage 1 — Build + Test
############################
FROM maven:3.9.9-eclipse-temurin-17 AS builder

WORKDIR /build

# Copy pom first (cache dependencies)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy project
COPY . .

# Run tests
RUN mvn clean test


############################
# Stage 2 — Lightweight Runtime
############################
# Note: Using Maven base instead of raw JDK to ensure 'mvn' command works in CMD
FROM maven:3.9.9-eclipse-temurin-17

WORKDIR /app

# Install only what is needed
RUN apt-get update && apt-get install -y \
    python3 \
    python3-pip \
    wget \
    unzip \
    && rm -rf /var/lib/apt/lists/*

# Install Allure
RUN wget https://github.com/allure-framework/allure2/releases/download/2.24.0/allure-2.24.0.tgz && \
    tar -zxvf allure-2.24.0.tgz -C /opt/ && \
    ln -s /opt/allure-2.24.0/bin/allure /usr/bin/allure && \
    rm allure-2.24.0.tgz

# Add symlink to support the path used in post_test_report.sh
RUN mkdir -p .allure && \
    ln -s /opt/allure-2.24.0 .allure/allure-2.24.0

RUN pip3 install allure-combine --break-system-packages || pip3 install allure-combine

# Copy results from builder
COPY --from=builder /build /app
# Copy the Maven local repository to avoid re-downloading dependencies at runtime
COPY --from=builder /root/.m2 /root/.m2

# Ensure scripts are executable
RUN chmod +x *.sh

CMD ["mvn","test"]
