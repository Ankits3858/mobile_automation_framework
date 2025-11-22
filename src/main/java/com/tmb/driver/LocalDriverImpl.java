package com.tmb.driver;

import com.tmb.config.AndroidConfig;
import com.tmb.config.IOSConfig;
import com.tmb.utils.PropertyUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

/**
 * Local Driver Implementation supporting both Android and iOS platforms
 * Automatically detects platform from config and initializes appropriate driver
 */
public class LocalDriverImpl implements IDriver {
    
    @Override
    public WebDriver getDriver(Map<String, String> map) throws MalformedURLException {
        String platformName = PropertyUtils.getValue("platformName");
        
        if (platformName == null) {
            throw new IllegalArgumentException("platformName not specified in config.properties");
        }
        
        DesiredCapabilities capabilities = new DesiredCapabilities();
        
        // Platform-specific capabilities
        if (platformName.equalsIgnoreCase("Android")) {
            capabilities = getAndroidCapabilities();
        } else if (platformName.equalsIgnoreCase("iOS")) {
            capabilities = getIOSCapabilities();
        } else {
            throw new IllegalArgumentException("Unsupported platform: " + platformName);
        }
        
        // Create and return appropriate driver
        String appiumServerUrl = PropertyUtils.getValue("appium.server.url") != null 
            ? PropertyUtils.getValue("appium.server.url") 
            : "http://127.0.0.1:4723/wd/hub";
            
        return createDriver(platformName, capabilities, new URL(appiumServerUrl));
    }
    
    /**
     * Get Android-specific capabilities
     */
    private DesiredCapabilities getAndroidCapabilities() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        
        // Basic Android capabilities
        capabilities.setCapability("platformName", AndroidConfig.getPlatformName());
        capabilities.setCapability("deviceName", AndroidConfig.getDeviceName());
        capabilities.setCapability("automationName", AndroidConfig.getAutomationName());
        
        // Platform version
        if (AndroidConfig.getPlatformVersion() != null) {
            capabilities.setCapability("platformVersion", AndroidConfig.getPlatformVersion());
        }
        
        // App path
        String appPath = AndroidConfig.getAppPath();
        if (appPath != null && !appPath.isEmpty()) {
            File app = new File(appPath);
            if (app.exists()) {
                capabilities.setCapability("app", app.getAbsolutePath());
            }
        }
        
        // Android specific settings
        if (AndroidConfig.getAppPackage() != null) {
            capabilities.setCapability("appPackage", AndroidConfig.getAppPackage());
        }
        if (AndroidConfig.getAppActivity() != null) {
            capabilities.setCapability("appActivity", AndroidConfig.getAppActivity());
        }
        if (AndroidConfig.getSystemPort() != null) {
            capabilities.setCapability("systemPort", Integer.parseInt(AndroidConfig.getSystemPort()));
        }
        if (AndroidConfig.getChromeDriverPort() != null) {
            capabilities.setCapability("chromedriverPort", Integer.parseInt(AndroidConfig.getChromeDriverPort()));
        }
        
        // AVD configuration
        if (AndroidConfig.getAVD() != null) {
            capabilities.setCapability("avd", AndroidConfig.getAVD());
            if (AndroidConfig.getAVDLaunchTimeout() != null) {
                capabilities.setCapability("avdLaunchTimeout", Integer.parseInt(AndroidConfig.getAVDLaunchTimeout()));
            }
            if (AndroidConfig.getAVDReadyTimeout() != null) {
                capabilities.setCapability("avdReadyTimeout", Integer.parseInt(AndroidConfig.getAVDReadyTimeout()));
            }
        }
        
        // Common settings
        addCommonCapabilities(capabilities);
        
        return capabilities;
    }
    
    /**
     * Get iOS-specific capabilities
     */
    private DesiredCapabilities getIOSCapabilities() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        
        // Basic iOS capabilities
        capabilities.setCapability("platformName", IOSConfig.getPlatformName());
        capabilities.setCapability("deviceName", IOSConfig.getDeviceName());
        capabilities.setCapability("automationName", IOSConfig.getAutomationName());
        
        // Platform version
        if (IOSConfig.getPlatformVersion() != null) {
            capabilities.setCapability("platformVersion", IOSConfig.getPlatformVersion());
        }
        
        // App path (.ipa file)
        String appPath = IOSConfig.getAppPath();
        if (appPath != null && !appPath.isEmpty()) {
            File app = new File(appPath);
            if (app.exists()) {
                capabilities.setCapability("app", app.getAbsolutePath());
            }
        }
        
        // iOS specific settings
        if (IOSConfig.getBundleId() != null) {
            capabilities.setCapability("bundleId", IOSConfig.getBundleId());
        }
        if (IOSConfig.getUdid() != null) {
            capabilities.setCapability("udid", IOSConfig.getUdid());
        }
        
        // Xcode configuration for real devices
        if (IOSConfig.getXcodeOrgId() != null && !IOSConfig.getXcodeOrgId().equals("YOUR_TEAM_ID")) {
            capabilities.setCapability("xcodeOrgId", IOSConfig.getXcodeOrgId());
        }
        if (IOSConfig.getXcodeSigningId() != null) {
            capabilities.setCapability("xcodeSigningId", IOSConfig.getXcodeSigningId());
        }
        if (IOSConfig.getUpdatedWDABundleId() != null) {
            capabilities.setCapability("updatedWDABundleId", IOSConfig.getUpdatedWDABundleId());
        }
        if (IOSConfig.getDerivedDataPath() != null) {
            capabilities.setCapability("derivedDataPath", IOSConfig.getDerivedDataPath());
        }
        
        // WDA configuration
        capabilities.setCapability("useNewWDA", IOSConfig.useNewWDA());
        if (IOSConfig.getWdaLocalPort() != null) {
            capabilities.setCapability("wdaLocalPort", Integer.parseInt(IOSConfig.getWdaLocalPort()));
        }
        if (IOSConfig.getWdaStartupRetries() != null) {
            capabilities.setCapability("wdaStartupRetries", Integer.parseInt(IOSConfig.getWdaStartupRetries()));
        }
        if (IOSConfig.getWdaStartupRetryInterval() != null) {
            capabilities.setCapability("wdaStartupRetryInterval", Integer.parseInt(IOSConfig.getWdaStartupRetryInterval()));
        }
        
        // iOS installation settings
        if (IOSConfig.getIosInstallPause() != null) {
            capabilities.setCapability("iosInstallPause", Integer.parseInt(IOSConfig.getIosInstallPause()));
        }
        capabilities.setCapability("showXcodeLog", IOSConfig.showXcodeLog());
        
        // Real device logger
        if (IOSConfig.getRealDeviceLogger() != null && IOSConfig.isRealDevice()) {
            capabilities.setCapability("realDeviceLogger", IOSConfig.getRealDeviceLogger());
        }
        
        // Simulator specific settings
        if (IOSConfig.getSimulatorStartupTimeout() != null) {
            capabilities.setCapability("simulatorStartupTimeout", Integer.parseInt(IOSConfig.getSimulatorStartupTimeout()));
        }
        capabilities.setCapability("isHeadless", IOSConfig.isHeadless());
        capabilities.setCapability("connectHardwareKeyboard", IOSConfig.connectHardwareKeyboard());
        capabilities.setCapability("calendarAccessAuthorized", IOSConfig.isCalendarAccessAuthorized());
        if (IOSConfig.getScaleFactor() != null) {
            capabilities.setCapability("scaleFactor", IOSConfig.getScaleFactor());
        }
        
        // Common settings
        addCommonCapabilities(capabilities);
        
        return capabilities;
    }
    
    /**
     * Add common capabilities for both platforms
     */
    private void addCommonCapabilities(DesiredCapabilities capabilities) {
        // Auto grant permissions
        String autoGrantPermissions = PropertyUtils.getValue("auto.grant.permissions");
        if (autoGrantPermissions != null) {
            capabilities.setCapability("autoGrantPermissions", Boolean.parseBoolean(autoGrantPermissions));
        }
        
        // Auto accept alerts
        String autoAcceptAlerts = PropertyUtils.getValue("auto.accept.alerts");
        if (autoAcceptAlerts != null) {
            capabilities.setCapability("autoAcceptAlerts", Boolean.parseBoolean(autoAcceptAlerts));
        }
        
        // No reset
        String noReset = PropertyUtils.getValue("no.reset");
        if (noReset != null) {
            capabilities.setCapability("noReset", Boolean.parseBoolean(noReset));
        }
        
        // Full reset
        String fullReset = PropertyUtils.getValue("full.reset");
        if (fullReset != null) {
            capabilities.setCapability("fullReset", Boolean.parseBoolean(fullReset));
        }
        
        // New command timeout
        capabilities.setCapability("newCommandTimeout", 300);
    }
    
    /**
     * Create appropriate driver based on platform
     */
    private AppiumDriver createDriver(String platformName, DesiredCapabilities capabilities, URL serverUrl) {
        if (platformName.equalsIgnoreCase("Android")) {
            return new AndroidDriver(serverUrl, capabilities);
        } else if (platformName.equalsIgnoreCase("iOS")) {
            return new IOSDriver(serverUrl, capabilities);
        } else {
            throw new IllegalArgumentException("Unsupported platform: " + platformName);
        }
    }
}

