# 🚀 Advanced Mobile Automation Framework

[![CI/CD Pipeline](https://github.com/Ankits3858/appium-framework/workflows/CI-CD-Pipeline/badge.svg)](https://github.com/Ankits3858/appium-framework/actions)
[![BrowserStack Status](https://automate.browserstack.com/badge.svg?badge_key=YOUR_BADGE_KEY)](https://automate.browserstack.com/dashboard)
[![SauceLabs Status](https://app.saucelabs.com/buildstatus/YOUR_USERNAME)](https://app.saucelabs.com/u/YOUR_USERNAME)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.9+-blue.svg)](https://maven.apache.org/)
[![Appium](https://img.shields.io/badge/Appium-8.6.0-purple.svg)](http://appium.io/)

## 📋 Table of Contents
- [Overview](#overview)
- [Framework Architecture](#framework-architecture)
- [Key Features](#key-features)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Quick Start](#quick-start)
- [Project Structure](#project-structure)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Cloud Integration](#cloud-integration)
- [CI/CD Pipeline](#cicd-pipeline)
- [Reporting](#reporting)
- [AWS Integration](#aws-integration)
- [Docker Support](#docker-support)
- [Best Practices](#best-practices)
- [Contributing](#contributing)
- [Author](#author)

## 🎯 Overview

**Advanced Mobile Automation Framework** is an enterprise-grade, scalable test automation solution for mobile applications (Android & iOS). Built with industry best practices, it supports both **BDD (Cucumber)** and **TDD (TestNG)** approaches, integrates seamlessly with cloud platforms (BrowserStack, SauceLabs, AWS Device Farm), and includes comprehensive CI/CD pipelines with GitHub Actions.

### Why This Framework?

✅ **Hybrid Architecture**: Supports both BDD and TDD testing paradigms  
✅ **Multi-Cloud Ready**: BrowserStack, SauceLabs, AWS Device Farm integration  
✅ **Parallel Execution**: Run tests concurrently for faster feedback  
✅ **Comprehensive Reporting**: Extent, Allure, Cucumber reports with screenshots  
✅ **CI/CD Native**: Pre-configured GitHub Actions workflows  
✅ **AWS Integration**: S3 report storage, CloudWatch metrics, Device Farm support  
✅ **Docker Enabled**: Containerized execution for consistency  
✅ **Advanced Utilities**: Excel, Database, API, Encryption, Retry mechanisms  

## 🏗️ Framework Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                     Test Execution Layer                        │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐         │
│  │ Cucumber BDD │  │  TestNG TDD  │  │  JUnit 5     │         │
│  └──────────────┘  └──────────────┘  └──────────────┘         │
└─────────────────────────────────────────────────────────────────┘
                              │
┌─────────────────────────────────────────────────────────────────┐
│                    Page Object Layer                            │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐         │
│  │  Login Page  │  │  Home Page   │  │ Profile Page │         │
│  └──────────────┘  └──────────────┘  └──────────────┘         │
└─────────────────────────────────────────────────────────────────┘
                              │
┌─────────────────────────────────────────────────────────────────┐
│                      Driver Layer                               │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐       │
│  │  Local   │  │BS Cloud  │  │SauceLabs │  │AWS Farm  │       │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘       │
└─────────────────────────────────────────────────────────────────┘
                              │
┌─────────────────────────────────────────────────────────────────┐
│                     Utility Layer                               │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐       │
│  │   API    │  │ Database │  │  Excel   │  │  AWS     │       │
│  │  Utils   │  │  Utils   │  │  Utils   │  │  Utils   │       │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘       │
└─────────────────────────────────────────────────────────────────┘
```

## ✨ Key Features

### 🧪 Testing Capabilities
- **BDD with Cucumber**: Write tests in Gherkin syntax for business stakeholder collaboration
- **TDD with TestNG**: Traditional unit and integration testing approach
- **Parallel Execution**: Run multiple tests simultaneously across devices
- **Cross-Platform**: Support for both Android and iOS applications
- **Data-Driven Testing**: Excel, JSON, and Database integration
- **API Testing**: REST Assured integration for backend validation

### ☁️ Cloud Integration
- **BrowserStack**: Real device testing with 3000+ device combinations
- **SauceLabs**: Cross-browser and cross-platform testing
- **AWS Device Farm**: AWS-native mobile testing service
- **Sauce Labs**: Enterprise-grade mobile testing platform

### 📊 Reporting & Analytics
- **Extent Reports**: Rich HTML reports with screenshots
- **Allure Reports**: Advanced test analytics and trends
- **Cucumber Reports**: BDD-style living documentation
- **AWS CloudWatch**: Real-time metrics and monitoring
- **Screenshot on Failure**: Automatic screenshot capture

### 🔧 Advanced Utilities
- **Excel Utils**: Read/Write Excel files for test data
- **Database Utils**: JDBC integration for MySQL, PostgreSQL
- **API Utils**: REST API testing and validation
- **Encryption Utils**: Secure credential management
- **Retry Mechanism**: Automatic retry for flaky tests
- **Logger Utils**: Comprehensive logging framework

### 🚀 CI/CD & DevOps
- **GitHub Actions**: Automated test execution on push/PR
- **Docker Support**: Containerized test execution
- **Parallel Matrix**: Multi-platform testing in CI
- **AWS S3 Integration**: Automatic report upload
- **Slack Notifications**: Real-time test status updates

## 🛠️ Tech Stack

| Category | Technology |
|----------|-----------|
| **Programming Language** | Java 11+ |
| **Build Tool** | Maven 3.9+ |
| **Test Framework** | TestNG 7.8, JUnit 5 |
| **BDD Framework** | Cucumber 7.14 |
| **Mobile Automation** | Appium 8.6 |
| **Selenium** | Selenium 4.15 |
| **API Testing** | REST Assured 5.3 |
| **Reporting** | Extent Reports 5.1, Allure 2.24 |
| **Cloud Platforms** | BrowserStack, SauceLabs, AWS Device Farm |
| **AWS Services** | S3, CloudWatch, Device Farm, Lambda |
| **Database** | MySQL, PostgreSQL |
| **CI/CD** | GitHub Actions |
| **Containerization** | Docker, Docker Compose |
| **Logging** | SLF4J, Log4j2 |
| **Other Libraries** | Apache POI, Jackson, Lombok, Jasypt |

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

- **Java JDK 11+** - [Download](https://www.oracle.com/java/technologies/javase-downloads.html)
- **Maven 3.9+** - [Download](https://maven.apache.org/download.cgi)
- **Android SDK** (for Android testing) - [Download](https://developer.android.com/studio)
- **Xcode** (for iOS testing on macOS) - [Download](https://developer.apple.com/xcode/)
- **Appium Server 2.0+** - `npm install -g appium`
- **Docker** (optional) - [Download](https://www.docker.com/products/docker-desktop)
- **Git** - [Download](https://git-scm.com/downloads)

## 🚀 Quick Start

### 1. Clone the Repository

```bash
git clone https://github.com/Ankits3858/appium-framework.git
cd appium-framework
```

### 2. Install Dependencies

```bash
mvn clean install -DskipTests
```

### 3. Configure Settings

Update `src/test/resources/config/config.properties`:

```properties
mode=local
platformName=Android
deviceName=emulator-5554
app.path=src/test/resources/apkfiles/app.apk
```

### 4. Run Tests

#### BDD Tests (Cucumber)
```bash
# Run all tests
mvn test -Dtest=TestRunner

# Run smoke tests only
mvn test -Dtest=SmokeTestRunner

# Run with specific tags
mvn test -Dcucumber.filter.tags="@Smoke and @Login"
```

#### TDD Tests (TestNG)
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### 5. View Reports

```bash
# Allure Report
mvn allure:serve

# Extent Report
open target/extent-reports/ExtentReport.html

# Cucumber Report
open target/cucumber-reports/cucumber.html
```

## 📁 Project Structure

```
appium_go4_project/
│
├── .github/
│   └── workflows/
│       ├── ci-cd-pipeline.yml      # Main CI/CD workflow
│       ├── nightly-tests.yml       # Scheduled nightly tests
│       └── performance-tests.yml   # Performance testing
│
├── src/
│   ├── main/java/com/tmb/
│   │   ├── aws/                    # AWS integration utilities
│   │   │   ├── AWSS3Utils.java
│   │   │   ├── AWSCloudWatchUtils.java
│   │   │   └── AWSDeviceFarmUtils.java
│   │   ├── config/                 # Configuration management
│   │   │   └── ConfigReader.java
│   │   ├── constants/              # Framework constants
│   │   ├── driver/                 # Driver management
│   │   │   ├── DriverFactory.java
│   │   │   ├── BrowserStackImpl.java
│   │   │   ├── SauceLabsImpl.java
│   │   │   └── LocalDriverImpl.java
│   │   ├── exception/              # Custom exceptions
│   │   ├── facade/                 # Facade pattern implementations
│   │   ├── listeners/              # TestNG listeners
│   │   ├── pages/                  # Page Object Models
│   │   │   ├── bdd/               # BDD-specific pages
│   │   │   └── BasePage.java
│   │   ├── reports/                # Reporting utilities
│   │   │   ├── ExtentReport.java
│   │   │   └── ExtentLogger.java
│   │   └── utils/                  # Utility classes
│   │       ├── APIUtils.java       # REST API utilities
│   │       ├── ExcelUtils.java     # Excel operations
│   │       ├── DatabaseUtils.java  # DB operations
│   │       ├── EncryptionUtils.java
│   │       ├── RetryUtils.java
│   │       ├── JsonUtils.java
│   │       ├── DateTimeUtils.java
│   │       ├── FileUtilities.java
│   │       └── LoggerUtils.java
│   │
│   └── test/
│       ├── java/com/tmb/
│       │   ├── context/            # Test context management
│       │   │   ├── TestContext.java
│       │   │   └── ScenarioContext.java
│       │   ├── runners/            # Test runners
│       │   │   ├── TestRunner.java
│       │   │   ├── SmokeTestRunner.java
│       │   │   └── RegressionTestRunner.java
│       │   ├── stepdefinitions/    # Cucumber step definitions
│       │   │   ├── Hooks.java
│       │   │   ├── LoginSteps.java
│       │   │   ├── DragAndDropSteps.java
│       │   │   └── APISteps.java
│       │   └── testcases/          # TestNG test cases
│       │       ├── BaseTest.java
│       │       └── TapTests.java
│       │
│       └── resources/
│           ├── features/           # Cucumber feature files
│           │   ├── Login.feature
│           │   ├── DragAndDrop.feature
│           │   └── APIIntegration.feature
│           ├── config/
│           │   └── config.properties
│           ├── jsontestdata/       # JSON test data
│           └── apkfiles/           # Mobile apps
│
├── Dockerfile                      # Docker configuration
├── docker-compose.yml              # Docker Compose setup
├── .dockerignore
├── pom.xml                         # Maven configuration
├── testng.xml                      # TestNG suite
├── log4j2.xml                      # Logging configuration
└── README.md                       # This file
```

## ⚙️ Configuration

### Environment-specific Configuration

The framework uses `config.properties` for environment-specific settings:

```properties
# Execution Mode
mode=local                    # Options: local, bs, saucelabs, aws_devicefarm

# Platform
platformName=Android          # Options: Android, iOS

# Device Configuration
deviceName=emulator-5554
app.path=src/test/resources/apkfiles/app.apk
automationName=UiAutomator2   # Options: UiAutomator2, XCUITest

# Cloud Credentials
browserstack.username=your_username
browserstack.accesskey=your_accesskey

saucelabs.username=your_username
saucelabs.accesskey=your_accesskey

# AWS Configuration
aws.accesskey=your_access_key
aws.secretkey=your_secret_key
aws.region=us-west-2
aws.s3.bucket=your-bucket-name

# Timeouts
implicit.wait=10
explicit.wait=20

# Parallel Execution
parallel.execution=true
thread.count=5
```

### Command-line Overrides

Override configuration at runtime:

```bash
mvn test -Dmode=bs -DplatformName=iOS -Dthread.count=10
```

## 🎮 Running Tests

### Local Execution

```bash
# Start Appium Server
appium

# Run tests
mvn test -Dmode=local
```

### BrowserStack Execution

```bash
mvn test -Dmode=bs \
  -Dbrowserstack.username=YOUR_USERNAME \
  -Dbrowserstack.accesskey=YOUR_ACCESS_KEY
```

### SauceLabs Execution

```bash
mvn test -Dmode=saucelabs \
  -Dsaucelabs.username=YOUR_USERNAME \
  -Dsaucelabs.accesskey=YOUR_ACCESS_KEY
```

### Parallel Execution

```bash
mvn test -Dparallel.execution=true -Dthread.count=10
```

### Run Specific Tags

```bash
# Run smoke tests
mvn test -Dcucumber.filter.tags="@Smoke"

# Run regression tests
mvn test -Dcucumber.filter.tags="@Regression"

# Run specific feature
mvn test -Dcucumber.filter.tags="@Login"

# Exclude flaky tests
mvn test -Dcucumber.filter.tags="not @Flaky"
```

### Run with Maven Profiles

```bash
# Smoke suite
mvn test -P smoke

# Regression suite
mvn test -P regression

# API tests
mvn test -P api
```

## ☁️ Cloud Integration

### BrowserStack Setup

1. Sign up at [BrowserStack](https://www.browserstack.com/)
2. Get your username and access key
3. Upload your app:
   ```bash
   curl -u "USERNAME:ACCESS_KEY" \
     -X POST "https://api-cloud.browserstack.com/app-automate/upload" \
     -F "file=@/path/to/app.apk"
   ```
4. Update `config.properties` with credentials and app URL

### SauceLabs Setup

1. Sign up at [SauceLabs](https://saucelabs.com/)
2. Get your username and access key
3. Upload your app via UI or API
4. Update configuration

### AWS Device Farm Setup

1. Create AWS account
2. Set up Device Farm project
3. Configure AWS credentials
4. Use `AWSDeviceFarmUtils` for programmatic execution

## 🔄 CI/CD Pipeline

The framework includes comprehensive GitHub Actions workflows:

### Main CI/CD Pipeline

`.github/workflows/ci-cd-pipeline.yml`

- **Triggers**: Push, PR, Schedule, Manual
- **Jobs**:
  - Build & Compile
  - Smoke Tests
  - Regression Tests (Matrix)
  - Parallel Execution
  - API Tests
  - AWS S3 Upload
  - CloudWatch Metrics
  - Docker Build & Push
  - Notifications

### Nightly Tests

`.github/workflows/nightly-tests.yml`

- Runs full regression suite nightly
- Sends email reports
- Uploads to S3

### Required Secrets

Add these secrets to your GitHub repository:

```
BROWSERSTACK_USERNAME
BROWSERSTACK_ACCESS_KEY
SAUCELABS_USERNAME
SAUCELABS_ACCESS_KEY
AWS_ACCESS_KEY_ID
AWS_SECRET_ACCESS_KEY
AWS_S3_BUCKET
DOCKER_USERNAME
DOCKER_PASSWORD
SLACK_WEBHOOK
```

## 📊 Reporting

### Extent Reports

Rich HTML reports with:
- Test execution summary
- Pass/Fail statistics
- Screenshots on failure
- Step-by-step logs
- Environment details

Location: `target/extent-reports/ExtentReport.html`

### Allure Reports

Advanced analytics with:
- Test history and trends
- Duration charts
- Flaky test detection
- Test categorization
- Suites and features overview

```bash
# Generate and serve
mvn allure:serve

# Generate only
mvn allure:report
```

### Cucumber Reports

BDD-style living documentation:
- Feature-wise reports
- Scenario details
- Step definitions
- Tag-based filtering

Location: `target/cucumber-reports/cucumber.html`

## ☁️ AWS Integration

### S3 Report Upload

Automatically upload test reports to S3:

```java
AWSS3Utils s3Utils = new AWSS3Utils();
s3Utils.uploadReports("target/reports");
```

### CloudWatch Metrics

Publish test metrics:

```java
AWSCloudWatchUtils cwUtils = new AWSCloudWatchUtils("MobileAutomation");
cwUtils.publishTestExecutionMetrics("LoginTest", 5000, "PASSED", "Prod");
```

### Device Farm Execution

Run tests on AWS Device Farm:

```java
AWSDeviceFarmUtils dfUtils = new AWSDeviceFarmUtils();
String projectArn = dfUtils.createProject("My Mobile Tests");
String runArn = dfUtils.scheduleRun(projectArn, appArn, testPackageArn);
dfUtils.waitForRunCompletion(runArn, 30);
```

## 🐳 Docker Support

### Build Docker Image

```bash
docker build -t mobile-automation:latest .
```

### Run with Docker Compose

```bash
# Start all services
docker-compose up -d

# Run tests
docker-compose run test-runner

# View logs
docker-compose logs -f test-runner

# Stop services
docker-compose down
```

### Docker Services

- **appium-server**: Appium server instance
- **android-emulator**: Android emulator
- **test-runner**: Test execution container
- **report-server**: Nginx server for reports
- **selenium-hub**: Selenium Grid (optional)

## 📚 Best Practices

### Page Object Model
- Keep page objects clean and maintainable
- Use meaningful locator strategies
- Implement wait mechanisms properly

### Test Data Management
- Use external data sources (Excel, JSON, DB)
- Avoid hardcoding test data
- Implement data-driven testing

### Reporting
- Add meaningful log statements
- Capture screenshots on failure
- Use appropriate assertion messages

### CI/CD
- Run smoke tests on every commit
- Schedule full regression nightly
- Implement proper retry mechanisms

### Code Quality
- Follow Java naming conventions
- Write clean, readable code
- Add proper comments and documentation
- Use design patterns appropriately

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 👨‍💻 Author

**Ankit Kumar**

- 💼 LinkedIn: [linkedin.com/in/ankit-kumar-58673221b](https://www.linkedin.com/in/ankit-kumar-58673221b/)
- 📧 Email: ankit.a0523114022@gmail.com
- 🐱 GitHub: [github.com/Ankits3858](https://github.com/Ankits3858)

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- Appium Team for the amazing mobile automation tool
- Cucumber Team for BDD framework
- TestNG Team for testing framework
- All open-source contributors

---

<div align="center">

### ⭐ Star this repository if you found it helpful!

**Built with ❤️ for the QA Community**

</div>
