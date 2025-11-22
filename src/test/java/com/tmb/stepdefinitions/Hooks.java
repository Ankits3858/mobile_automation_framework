package com.tmb.stepdefinitions;

import com.tmb.context.TestContext;
import com.tmb.driver.Driver;
import com.tmb.reports.ExtentLogger;
import com.tmb.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Map;

public class Hooks {

    private final TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before(order = 0)
    public void initializeTestContext(Scenario scenario) {
        context.getScenarioContext().setContext("scenario", scenario);
        ExtentLogger.info("Starting scenario: " + scenario.getName());
        
        // Log tags
        if (!scenario.getSourceTagNames().isEmpty()) {
            ExtentLogger.info("Tags: " + String.join(", ", scenario.getSourceTagNames()));
        }
    }

    @Before(order = 1)
    public void setupDriver(Scenario scenario) throws Exception {
        // Initialize driver with configuration
        Map<String, String> capabilities = new HashMap<>();
        capabilities.put("platformName", context.getConfigReader().getPlatformName());
        capabilities.put("deviceName", context.getConfigReader().getDeviceName());
        capabilities.put("app", context.getConfigReader().getAppPath());
        capabilities.put("automationName", context.getConfigReader().getAutomationName());
        
        Driver.initDriver(capabilities);
        context.setDriver(Driver.getDriver());
        
        ExtentLogger.info("Driver initialized successfully");
        ExtentLogger.info("Platform: " + context.getConfigReader().getPlatformName());
        ExtentLogger.info("Device: " + context.getConfigReader().getDeviceName());
    }

    @After(order = 1)
    public void captureScreenshotOnFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                // Cucumber screenshot
                byte[] screenshot = ((TakesScreenshot) Driver.getDriver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
                
                // Allure screenshot
                Allure.addAttachment("Failed Screenshot", 
                    new ByteArrayInputStream(screenshot));
                
                // Extent screenshot
                String screenshotPath = ScreenshotUtils.captureScreenshot(scenario.getName());
                ExtentLogger.fail("Test Failed - Screenshot captured", screenshotPath);
                
                ExtentLogger.fail("Scenario Failed: " + scenario.getName());
                ExtentLogger.fail("Error: Check screenshot and logs for details");
            } catch (Exception e) {
                ExtentLogger.fail("Failed to capture screenshot: " + e.getMessage());
            }
        } else if (scenario.getStatus().toString().equals("PASSED")) {
            ExtentLogger.pass("Scenario Passed: " + scenario.getName());
        } else if (scenario.getStatus().toString().equals("SKIPPED")) {
            ExtentLogger.skip("Scenario Skipped: " + scenario.getName());
        }
    }

    @After(order = 0)
    public void tearDown(Scenario scenario) {
        try {
            if (Driver.getDriver() != null) {
                Driver.quitDriver();
                ExtentLogger.info("Driver quit successfully");
            }
        } catch (Exception e) {
            ExtentLogger.fail("Error during driver cleanup: " + e.getMessage());
        }
    }

    @Before("@API")
    public void setupAPITests() {
        ExtentLogger.info("Setting up API test environment");
        context.getScenarioContext().setContext("testType", "API");
    }

    @Before("@Smoke")
    public void markSmokeTest() {
        ExtentLogger.info("This is a Smoke Test");
    }

    @Before("@Regression")
    public void markRegressionTest() {
        ExtentLogger.info("This is a Regression Test");
    }

    @Before("@Performance")
    public void setupPerformanceTests() {
        ExtentLogger.info("Starting performance monitoring");
        context.getScenarioContext().setContext("startTime", System.currentTimeMillis());
    }

    @After("@Performance")
    public void reportPerformanceMetrics() {
        long startTime = (long) context.getScenarioContext().getContext("startTime");
        long duration = System.currentTimeMillis() - startTime;
        ExtentLogger.info("Test execution time: " + duration + " ms");
        
        if (duration > 10000) {
            ExtentLogger.warn("Test took longer than expected: " + duration + " ms");
        }
    }
}
