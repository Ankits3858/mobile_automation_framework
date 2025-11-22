# Multi-stage build for Mobile Automation Framework
FROM maven:3.9.5-eclipse-temurin-11 AS builder

# Set working directory
WORKDIR /app

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Build the application
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:11-jre-alpine

# Install required packages
RUN apk add --no-cache \
    bash \
    curl \
    git \
    nodejs \
    npm \
    python3 \
    py3-pip

# Install Appium globally
RUN npm install -g appium@2.0.0 \
    && npm install -g appium-doctor

# Install Appium drivers
RUN appium driver install uiautomator2 \
    && appium driver install xcuitest

# Set working directory
WORKDIR /automation

# Copy built artifacts from builder
COPY --from=builder /app/target ./target
COPY --from=builder /app/pom.xml .

# Copy configuration and test resources
COPY src/test/resources ./src/test/resources

# Create directories for reports
RUN mkdir -p /automation/reports \
    && mkdir -p /automation/logs \
    && mkdir -p /automation/screenshots

# Set environment variables
ENV MAVEN_OPTS="-Xmx2048m" \
    JAVA_OPTS="-Xmx2048m" \
    MODE="local" \
    PLATFORM="Android" \
    PARALLEL_EXECUTION="false"

# Expose Appium port
EXPOSE 4723

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 \
    CMD curl -f http://localhost:4723/status || exit 1

# Default command
CMD ["mvn", "test", "-Dtest=TestRunner"]
