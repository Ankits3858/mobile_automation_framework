package com.tmb.config;

import com.tmb.utils.PropertyUtils;

/**
 * iOS-specific configuration utility
 * Provides easy access to iOS capabilities and settings
 */
public class IOSConfig {

    // Platform Configuration
    public static String getPlatformName() {
        return PropertyUtils.getValue("platformName");
    }

    public static String getDeviceName() {
        return PropertyUtils.getValue("deviceName");
    }

    public static String getAppPath() {
        return PropertyUtils.getValue("app.path");
    }

    public static String getAutomationName() {
        return PropertyUtils.getValue("automationName");
    }

    public static String getPlatformVersion() {
        return PropertyUtils.getValue("platformVersion");
    }

    // iOS Specific Settings
    public static String getBundleId() {
        return PropertyUtils.getValue("ios.bundleId");
    }

    public static String getUdid() {
        return PropertyUtils.getValue("ios.udid");
    }

    public static String getXcodeOrgId() {
        return PropertyUtils.getValue("ios.xcodeOrgId");
    }

    public static String getXcodeSigningId() {
        return PropertyUtils.getValue("ios.xcodeSigningId");
    }

    public static String getUpdatedWDABundleId() {
        return PropertyUtils.getValue("ios.updatedWDABundleId");
    }

    public static String getDerivedDataPath() {
        return PropertyUtils.getValue("ios.derivedDataPath");
    }

    public static boolean useNewWDA() {
        return Boolean.parseBoolean(PropertyUtils.getValue("ios.useNewWDA"));
    }

    public static String getWdaLocalPort() {
        return PropertyUtils.getValue("ios.wdaLocalPort");
    }

    public static String getWdaStartupRetries() {
        return PropertyUtils.getValue("ios.wdaStartupRetries");
    }

    public static String getWdaStartupRetryInterval() {
        return PropertyUtils.getValue("ios.wdaStartupRetryInterval");
    }

    public static String getIosInstallPause() {
        return PropertyUtils.getValue("ios.iosInstallPause");
    }

    public static boolean showXcodeLog() {
        return Boolean.parseBoolean(PropertyUtils.getValue("ios.showXcodeLog"));
    }

    public static String getRealDeviceLogger() {
        return PropertyUtils.getValue("ios.realDeviceLogger");
    }

    // iOS Simulator Specific
    public static String getSimulatorStartupTimeout() {
        return PropertyUtils.getValue("ios.simulator.startupTimeout");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(PropertyUtils.getValue("ios.isHeadless"));
    }

    public static boolean connectHardwareKeyboard() {
        return Boolean.parseBoolean(PropertyUtils.getValue("ios.connectHardwareKeyboard"));
    }

    public static boolean isCalendarAccessAuthorized() {
        return Boolean.parseBoolean(PropertyUtils.getValue("ios.calendarAccessAuthorized"));
    }

    public static String getScaleFactor() {
        return PropertyUtils.getValue("ios.scaleFactor");
    }

    // BrowserStack iOS
    public static String getBrowserStackIOSApp() {
        return PropertyUtils.getValue("browserstack.ios.app");
    }

    public static String getBrowserStackIOSDevice() {
        return PropertyUtils.getValue("browserstack.ios.device");
    }

    public static String getBrowserStackIOSOSVersion() {
        return PropertyUtils.getValue("browserstack.ios.os_version");
    }

    // SauceLabs iOS
    public static String getSauceLabsIOSApp() {
        return PropertyUtils.getValue("saucelabs.ios.app");
    }

    public static String getSauceLabsIOSDevice() {
        return PropertyUtils.getValue("saucelabs.ios.device");
    }

    public static String getSauceLabsIOSPlatformVersion() {
        return PropertyUtils.getValue("saucelabs.ios.platformVersion");
    }

    // Utility method to check if running on iOS
    public static boolean isIOSPlatform() {
        String platform = getPlatformName();
        return platform != null && platform.equalsIgnoreCase("iOS");
    }

    // Utility method to check if running on real device
    public static boolean isRealDevice() {
        String udid = getUdid();
        return udid != null && !udid.equalsIgnoreCase("auto") && !udid.isEmpty();
    }
}
