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
 * SauceLabs implementation supporting both Android and iOS platforms
 * Automatically configures platform-specific capabilities for RDC and VDC
 */
public class SauceLabsImpl implements IDriver {

    private static final String SAUCE_USERNAME = PropertyUtils.getValue("saucelabs.username");
    private static final String SAUCE_ACCESS_KEY = PropertyUtils.getValue("saucelabs.accesskey");
    private static final String SAUCE_HUB_URL = "https://ondemand.us-west-1.saucelabs.com/wd/hub";

    @Override
    public WebDriver getDriver(Map<String, String> map) throws MalformedURLException {
        LoggerUtils.info("Initializing SauceLabs driver");
        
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
        
        // Sauce Labs specific options
        Map<String, Object> sauceOptions = new HashMap<>();
        sauceOptions.put("username", SAUCE_USERNAME);
        sauceOptions.put("accessKey", SAUCE_ACCESS_KEY);
        sauceOptions.put("name", map.getOrDefault("testName", "Mobile Test"));
        sauceOptions.put("build", "Build-" + System.getProperty("buildNumber", "LOCAL"));
        sauceOptions.put("tags", new String[]{"mobile", "automation", "advanced", platformName.toLowerCase()});
        sauceOptions.put("recordVideo", true);
        sauceOptions.put("recordScreenshots", true);
        sauceOptions.put("videoUploadOnPass", true);
        sauceOptions.put("capturePerformance", true);
        sauceOptions.put("extendedDebugging", true);
        sauceOptions.put("networkCapture", true);
        sauceOptions.put("cacheId", System.currentTimeMillis());
        sauceOptions.put("appiumVersion", "2.0.0");
        sauceOptions.put("newCommandTimeout", 300);
        sauceOptions.put("idleTimeout", 90);
        
        capabilities.setCapability("sauce:options", sauceOptions);
        
        // Common Appium capabilities
        capabilities.setCapability("appium:autoGrantPermissions", true);
        capabilities.setCapability("appium:autoAcceptAlerts", true);
        capabilities.setCapability("appium:noReset", false);
        capabilities.setCapability("appium:fullReset", false);
        capabilities.setCapability("appium:orientation", "PORTRAIT");
        
        // Performance capabilities
        capabilities.setCapability("appium:skipUnlock", true);
        capabilities.setCapability("appium:skipServerInstallation", true);
        capabilities.setCapability("appium:ignoreHiddenApiPolicyError", true);
        
        // Log all capabilities
        LoggerUtils.info("SauceLabs Capabilities:");
        capabilities.asMap().forEach((k, v) -> LoggerUtils.info(k + ": " + v));
        
        // Create driver based on platform
        AppiumDriver driver;
        if (platformName.equalsIgnoreCase("iOS")) {
            driver = new IOSDriver(new URL(SAUCE_HUB_URL), capabilities);
        } else {
            driver = new AndroidDriver(new URL(SAUCE_HUB_URL), capabilities);
        }
        
        LoggerUtils.info("SauceLabs driver initialized successfully");
        LoggerUtils.info("Session ID: " + driver.getSessionId());
        LoggerUtils.info("SauceLabs Test URL: https://app.saucelabs.com/tests/" + driver.getSessionId());
        
        return driver;
    }
    
    /**
     * Get Android-specific SauceLabs capabilities
     */
    private DesiredCapabilities getAndroidCapabilities(Map<String, String> map) {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        
        // Platform configuration
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("appium:automationName", "UiAutomator2");
        
        // Device and platform version from config
        String device = SauceLabsAndroidConfig.getDevice();
        String platformVersion = SauceLabsAndroidConfig.getPlatformVersion();
        
        capabilities.setCapability("appium:deviceName", 
            map.getOrDefault("deviceName", device != null ? device : "Google Pixel 6 GoogleAPI Emulator"));
        capabilities.setCapability("appium:platformVersion", 
            map.getOrDefault("platformVersion", platformVersion != null ? platformVersion : "12.0"));
        
        // App URL (storage:filename= format for .apk)
        String appUrl = map.get("app");
        if (appUrl == null || appUrl.isEmpty()) {
            appUrl = SauceLabsAndroidConfig.getApp();
        }
        if (appUrl != null && !appUrl.isEmpty()) {
            capabilities.setCapability("appium:app", appUrl);
            LoggerUtils.info("Using Android app: " + appUrl);
        }
        
        // Android-specific capabilities
        if (AndroidConfig.getAppPackage() != null) {
            capabilities.setCapability("appium:appPackage", AndroidConfig.getAppPackage());
        }
        if (AndroidConfig.getAppActivity() != null) {
            capabilities.setCapability("appium:appActivity", AndroidConfig.getAppActivity());
        }
        
        // Android emulator specific
        capabilities.setCapability("appium:isHeadless", false);
        capabilities.setCapability("appium:enableAnimations", false);
        
        return capabilities;
    }
    
    /**
     * Get iOS-specific SauceLabs capabilities
     */
    private DesiredCapabilities getIOSCapabilities(Map<String, String> map) {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        
        // Platform configuration
        capabilities.setCapability("platformName", "iOS");
        capabilities.setCapability("appium:automationName", "XCUITest");
        
        // Device and platform version from config
        String device = SauceLabsIOSConfig.getDevice();
        String platformVersion = SauceLabsIOSConfig.getPlatformVersion();
        
        capabilities.setCapability("appium:deviceName", 
            map.getOrDefault("deviceName", device != null ? device : "iPhone 14 Simulator"));
        capabilities.setCapability("appium:platformVersion", 
            map.getOrDefault("platformVersion", platformVersion != null ? platformVersion : "17.0"));
        
        // App URL (storage:filename= format for .ipa)
        String appUrl = map.get("app");
        if (appUrl == null || appUrl.isEmpty()) {
            appUrl = SauceLabsIOSConfig.getApp();
        }
        if (appUrl != null && !appUrl.isEmpty()) {
            capabilities.setCapability("appium:app", appUrl);
            LoggerUtils.info("Using iOS app: " + appUrl);
        }
        
        // iOS-specific capabilities
        if (IOSConfig.getBundleId() != null) {
            capabilities.setCapability("appium:bundleId", IOSConfig.getBundleId());
        }
        
        // iOS simulator specific
        capabilities.setCapability("appium:isHeadless", false);
        capabilities.setCapability("appium:connectHardwareKeyboard", false);
        capabilities.setCapability("appium:calendarAccessAuthorized", true);
        capabilities.setCapability("appium:showXcodeLog", true);
        
        // iOS real device specific (if using RDC)
        if (map.containsKey("realDevice") && Boolean.parseBoolean(map.get("realDevice"))) {
            if (IOSConfig.getUdid() != null) {
                capabilities.setCapability("appium:udid", IOSConfig.getUdid());
            }
        }
        
        return capabilities;
    }
    
    /**
     * Helper class to access SauceLabs Android configuration
     */
    private static class SauceLabsAndroidConfig {
        static String getApp() {
            return PropertyUtils.getValue("saucelabs.android.app");
        }
        
        static String getDevice() {
            return PropertyUtils.getValue("saucelabs.android.device");
        }
        
        static String getPlatformVersion() {
            return PropertyUtils.getValue("saucelabs.android.platformVersion");
        }
    }
    
    /**
     * Helper class to access SauceLabs iOS configuration
     */
    private static class SauceLabsIOSConfig {
        static String getApp() {
            return PropertyUtils.getValue("saucelabs.ios.app");
        }
        
        static String getDevice() {
            return PropertyUtils.getValue("saucelabs.ios.device");
        }
        
        static String getPlatformVersion() {
            return PropertyUtils.getValue("saucelabs.ios.platformVersion");
        }
    }
}

