@echo off
REM Script to set up the Mobile Automation Framework on Windows

echo ==========================================
echo Mobile Automation Framework Setup
echo ==========================================

REM Check Java installation
echo Checking Java installation...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo Java is not installed. Please install Java 11 or higher.
    exit /b 1
) else (
    echo Java is installed
    java -version
)

REM Check Maven installation
echo Checking Maven installation...
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo Maven is not installed. Please install Maven 3.9 or higher.
    exit /b 1
) else (
    echo Maven is installed
    mvn -version
)

REM Check Appium installation
echo Checking Appium installation...
appium --version >nul 2>&1
if %errorlevel% neq 0 (
    echo Appium is not installed. Please install it via: npm install -g appium
    echo Then install drivers: appium driver install uiautomator2
) else (
    echo Appium is installed
    appium --version
)

REM Create necessary directories
echo Creating necessary directories...
if not exist "logs" mkdir logs
if not exist "reports" mkdir reports
if not exist "screenshots" mkdir screenshots
if not exist "target" mkdir target

REM Download dependencies
echo Downloading Maven dependencies...
mvn dependency:resolve

REM Build project
echo Building project...
mvn clean compile -DskipTests

echo ==========================================
echo Setup completed!
echo ==========================================
echo.
echo Next steps:
echo 1. Update src\test\resources\config\config.properties with your settings
echo 2. Add your mobile app to src\test\resources\apkfiles\
echo 3. Run tests with: mvn test
echo.
echo For more information, see README.md

pause
