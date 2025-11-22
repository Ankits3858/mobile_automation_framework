package com.tmb.driver;

import com.tmb.config.AndroidConfig;
import com.tmb.config.IOSConfig;
import com.tmb.utils.LoggerUtils;
import com.tmb.utils.PropertyUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/**
 * BrowserStack implementation supporting both Android and iOS platforms
 * Automatically configures platform-specific capabilities
 */
public class BrowserStackImpl implements IDriver {

    private static final String BS_USERNAME = PropertyUtils.getValue("browserstack.username");
    private static final String BS_ACCESS_KEY = PropertyUtils.getValue("browserstack.accesskey");
    private static final String BS_HUB_URL = "https://hub-cloud.browserstack.com/wd/hub";

    @Override
    public WebDriver getDriver(Map<String, String> map) throws MalformedURLException {
        LoggerUtils.info("Initializing BrowserStack driver");
        
        String platformName = PropertyUtils.getValue("platformName");
        
        DesiredCapabilities capabilities = new DesiredCapabilities();
        
        // Platform-specific capabilities
        if (platformName.equalsIgnoreCase("Android")) {
            capabilities = getAndroidCapabilities(map);
        } else if (platformName.equalsIgnoreCase("iOS")) {
            capabilities = getIOSCapabilities(map);
        } else {
            throw new IllegalArgumentException("Unsupported platform: " + platformName);
        }
        
        // BrowserStack authentication
        capabilities.setCapability("browserstack.user", BS_USERNAME);
        capabilities.setCapability("browserstack.key", BS_ACCESS_KEY);
        
        // Project configuration
        capabilities.setCapability("project", "Advanced Mobile Automation Framework");
        capabilities.setCapability("build", "Build-" + System.getProperty("buildNumber", "LOCAL"));
        capabilities.setCapability("name", map.getOrDefault("testName", "Mobile Test"));
        
        // BrowserStack specific options
        Map<String, Object> browserstackOptions = new HashMap<>();
        browserstackOptions.put("projectName", "Advanced Mobile Framework");
        browserstackOptions.put("buildName", "Build-" + System.currentTimeMillis());
        browserstackOptions.put("sessionName", map.getOrDefault("testName", "Test Session"));
        browserstackOptions.put("local", "false");
        browserstackOptions.put("debug", "true");
        browserstackOptions.put("networkLogs", "true");
        browserstackOptions.put("video", "true");
        browserstackOptions.put("timezone", "UTC");
        browserstackOptions.put("geoLocation", "US");
        browserstackOptions.put("appiumVersion", "2.0.0");
        browserstackOptions.put("acceptInsecureCerts", "true");
        
        capabilities.setCapability("bstack:options", browserstackOptions);
        
        // Common capabilities
        capabilities.setCapability("autoGrantPermissions", true);
        capabilities.setCapability("autoAcceptAlerts", true);
        capabilities.setCapability("newCommandTimeout", 300);
        capabilities.setCapability("idleTimeout", 90);
        
        // Log all capabilities
        LoggerUtils.info("BrowserStack Capabilities:");
        capabilities.asMap().forEach((k, v) -> LoggerUtils.info(k + ": " + v));
        
        // Create driver based on platform
        AppiumDriver driver;
        if (platformName.equalsIgnoreCase("iOS")) {
            driver = new IOSDriver(new URL(BS_HUB_URL), capabilities);
        } else {
            driver = new AndroidDriver(new URL(BS_HUB_URL), capabilities);
        }
        
        LoggerUtils.info("BrowserStack driver initialized successfully");
        LoggerUtils.info("Session ID: " + driver.getSessionId());
        LoggerUtils.info("BrowserStack Dashboard: https://app-automate.browserstack.com/dashboard/v2/builds");
        
        return driver;
    }
    
    /**
     * Get Android-specific BrowserStack capabilities
     */
    private DesiredCapabilities getAndroidCapabilities(Map<String, String> map) {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        
        // Platform configuration
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("automationName", "UiAutomator2");
        
        // Device and OS version from config
        String device = AndroidConfig.getBrowserStackAndroidDevice();
        String osVersion = AndroidConfig.getBrowserStackAndroidOSVersion();
        
        capabilities.setCapability("deviceName", 
            map.getOrDefault("deviceName", device != null ? device : "Google Pixel 7"));
        capabilities.setCapability("os_version", 
            map.getOrDefault("os_version", osVersion != null ? osVersion : "13.0"));
        
        // App URL (bs:// format)
        String appUrl = map.get("app");
        if (appUrl == null || appUrl.isEmpty()) {
            appUrl = AndroidConfig.getBrowserStackAndroidApp();
        }
        if (appUrl != null && !appUrl.isEmpty()) {
            capabilities.setCapability("app", appUrl);
            LoggerUtils.info("Using Android app: " + appUrl);
        }
        
        // Android-specific capabilities
        if (AndroidConfig.getAppPackage() != null) {
            capabilities.setCapability("appPackage", AndroidConfig.getAppPackage());
        }
        if (AndroidConfig.getAppActivity() != null) {
            capabilities.setCapability("appActivity", AndroidConfig.getAppActivity());
        }
        
        return capabilities;
    }
    
    /**
     * Get iOS-specific BrowserStack capabilities
     */
    private DesiredCapabilities getIOSCapabilities(Map<String, String> map) {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        
        // Platform configuration
        capabilities.setCapability("platformName", "iOS");
        capabilities.setCapability("automationName", "XCUITest");
        
        // Device and OS version from config
        String device = IOSConfig.getBrowserStackIOSDevice();
        String osVersion = IOSConfig.getBrowserStackIOSOSVersion();
        
        capabilities.setCapability("deviceName", 
            map.getOrDefault("deviceName", device != null ? device : "iPhone 14 Pro"));
        capabilities.setCapability("os_version", 
            map.getOrDefault("os_version", osVersion != null ? osVersion : "17.0"));
        
        // App URL (bs:// format for .ipa)
        String appUrl = map.get("app");
        if (appUrl == null || appUrl.isEmpty()) {
            appUrl = IOSConfig.getBrowserStackIOSApp();
        }
        if (appUrl != null && !appUrl.isEmpty()) {
            capabilities.setCapability("app", appUrl);
            LoggerUtils.info("Using iOS app: " + appUrl);
        }
        
        // iOS-specific capabilities
        if (IOSConfig.getBundleId() != null) {
            capabilities.setCapability("bundleId", IOSConfig.getBundleId());
        }
        
        // iOS simulator/real device specific settings
        capabilities.setCapability("realMobile", map.getOrDefault("realMobile", "true"));
        
        return capabilities;
    }
}

