#!/bin/bash

# Script to set up the Mobile Automation Framework

echo "=========================================="
echo "Mobile Automation Framework Setup"
echo "=========================================="

# Check Java installation
echo "Checking Java installation..."
if type -p java; then
    echo "Java is installed"
    java -version
else
    echo "Java is not installed. Please install Java 11 or higher."
    exit 1
fi

# Check Maven installation
echo "Checking Maven installation..."
if type -p mvn; then
    echo "Maven is installed"
    mvn -version
else
    echo "Maven is not installed. Please install Maven 3.9 or higher."
    exit 1
fi

# Check Appium installation
echo "Checking Appium installation..."
if type -p appium; then
    echo "Appium is installed"
    appium --version
else
    echo "Appium is not installed. Installing via npm..."
    npm install -g appium
    appium driver install uiautomator2
    appium driver install xcuitest
fi

# Create necessary directories
echo "Creating necessary directories..."
mkdir -p logs
mkdir -p reports
mkdir -p screenshots
mkdir -p target

# Download dependencies
echo "Downloading Maven dependencies..."
mvn dependency:resolve

# Build project
echo "Building project..."
mvn clean compile -DskipTests

# Run a quick test
echo "Running a quick smoke test..."
mvn test -Dtest=SmokeTestRunner -Dcucumber.filter.tags="@Smoke" || true

echo "=========================================="
echo "Setup completed!"
echo "=========================================="
echo ""
echo "Next steps:"
echo "1. Update src/test/resources/config/config.properties with your settings"
echo "2. Add your mobile app to src/test/resources/apkfiles/"
echo "3. Run tests with: mvn test"
echo ""
echo "For more information, see README.md"
