# 🚀 Quick Start Guide

Get up and running with the Advanced Mobile Automation Framework in minutes!

## ⚡ Fast Track (5 minutes)

### 1. Prerequisites Check

```bash
# Check Java (need 11+)
java -version

# Check Maven (need 3.9+)
mvn -version

# Check Appium (need 2.0+)
appium --version
```

### 2. Clone & Setup

```bash
git clone https://github.com/Ankits3858/appium-framework.git
cd appium-framework
mvn clean install -DskipTests
```

### 3. Configure

Update `src/test/resources/config/config.properties`:

```properties
mode=local
platformName=Android
deviceName=emulator-5554
app.path=src/test/resources/apkfiles/app.apk
```

### 4. Run Your First Test

```bash
# Start Appium (in a separate terminal)
appium

# Run tests
mvn test -Dtest=SmokeTestRunner
```

### 5. View Reports

```bash
# Allure Report
mvn allure:serve

# Or open HTML reports
open target/extent-reports/ExtentReport.html
```

## 📱 Running on Different Platforms

### Local Android Execution

```bash
# Start emulator
emulator -avd Pixel_5_API_30

# Run tests
mvn test -Dmode=local -DplatformName=Android
```

### Local iOS Execution (macOS only)

```bash
# Start simulator
open -a Simulator

# Run tests
mvn test -Dmode=local -DplatformName=iOS
```

### BrowserStack Cloud

```bash
mvn test -Dmode=bs \
  -Dbrowserstack.username=YOUR_USERNAME \
  -Dbrowserstack.accesskey=YOUR_KEY
```

### SauceLabs Cloud

```bash
mvn test -Dmode=saucelabs \
  -Dsaucelabs.username=YOUR_USERNAME \
  -Dsaucelabs.accesskey=YOUR_KEY
```

## 🎯 Common Test Scenarios

### Run Smoke Tests Only

```bash
mvn test -Dcucumber.filter.tags="@Smoke"
```

### Run Regression Suite

```bash
mvn test -Dcucumber.filter.tags="@Regression"
```

### Run Specific Feature

```bash
mvn test -Dcucumber.filter.tags="@Login"
```

### Parallel Execution (5 threads)

```bash
mvn test -Dparallel.execution=true -Dthread.count=5
```

### Run on Multiple Devices

```bash
mvn test -DplatformName=Android -DdeviceName=Pixel_5
mvn test -DplatformName=Android -DdeviceName=Samsung_S21
```

## 🐳 Docker Quick Start

### Using Docker Compose

```bash
# Start all services
docker-compose up -d

# Run tests
docker-compose run test-runner

# View reports (available at http://localhost:8080)
docker-compose up report-server

# Cleanup
docker-compose down
```

### Using Dockerfile Only

```bash
# Build image
docker build -t mobile-automation .

# Run tests
docker run --rm mobile-automation mvn test
```

## 🔧 Troubleshooting

### Appium Server Not Starting

```bash
# Check if port is in use
lsof -i :4723  # macOS/Linux
netstat -ano | findstr :4723  # Windows

# Kill process and restart
appium --relaxed-security
```

### Device Not Detected

```bash
# Android
adb devices
adb kill-server
adb start-server

# iOS
xcrun simctl list devices
```

### Maven Build Fails

```bash
# Clean and rebuild
mvn clean install -DskipTests -U

# Clear local repository cache
rm -rf ~/.m2/repository
```

### Tests Fail to Connect to Appium

```bash
# Check Appium is running
curl http://localhost:4723/status

# Verify device is connected
adb devices  # Android
xcrun simctl list  # iOS
```

## 📊 Understanding Reports

### Extent Reports
- **Location**: `target/extent-reports/ExtentReport.html`
- **Best for**: Detailed test execution with screenshots
- **Features**: Pass/Fail stats, execution time, logs

### Allure Reports
- **Command**: `mvn allure:serve`
- **Best for**: Trend analysis, historical data
- **Features**: Test history, duration charts, categories

### Cucumber Reports
- **Location**: `target/cucumber-reports/cucumber.html`
- **Best for**: BDD stakeholder communication
- **Features**: Feature-wise breakdown, scenario details

## 🎓 Next Steps

1. **Explore Example Tests**
   - Check `src/test/resources/features/` for BDD examples
   - Review `src/test/java/com/tmb/testcases/` for TestNG tests

2. **Customize Framework**
   - Add your page objects in `src/main/java/com/tmb/pages/`
   - Create step definitions in `src/test/java/com/tmb/stepdefinitions/`

3. **Set Up CI/CD**
   - Configure GitHub secrets for cloud credentials
   - Enable GitHub Actions in your repository

4. **Integrate with Your App**
   - Replace `app.apk` with your application
   - Update page objects with your app's elements
   - Create test scenarios for your features

## 💡 Pro Tips

- **Use Tags Effectively**: Organize tests with `@Smoke`, `@Regression`, `@P1`, etc.
- **Leverage Parallel Execution**: Speed up test runs with `-Dthread.count=10`
- **Monitor Cloud Usage**: Check BrowserStack/SauceLabs dashboards
- **Review Reports Daily**: Use Allure trends for test stability insights
- **Docker for Consistency**: Use Docker to avoid "works on my machine" issues

## 🆘 Need Help?

- **Documentation**: See [README.md](README.md) for detailed docs
- **Issues**: Report bugs on [GitHub Issues](https://github.com/Ankits3858/appium-framework/issues)
- **Email**: ankit.a0523114022@gmail.com
- **LinkedIn**: [Ankit Kumar](https://www.linkedin.com/in/ankit-kumar-58673221b/)

## 📚 Useful Commands Cheat Sheet

```bash
# Build without tests
mvn clean compile -DskipTests

# Run specific test class
mvn test -Dtest=LoginTests

# Run with custom properties
mvn test -Dmode=bs -DplatformName=iOS -Ddevice=iPhone

# Generate reports only
mvn allure:report
mvn surefire-report:report

# Check dependencies
mvn dependency:tree

# Update dependencies
mvn versions:use-latest-versions

# Skip tests during install
mvn clean install -DskipTests

# Run in debug mode
mvn test -X

# Parallel execution with custom thread count
mvn test -Dparallel=classes -DthreadCount=5
```

---

**Happy Testing! 🎉**

Remember: Great automation is not about writing tests, it's about building maintainable, scalable frameworks that deliver value!
