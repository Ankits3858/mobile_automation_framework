package com.tmb.config;

import com.tmb.utils.PropertyUtils;

/**
 * Android-specific configuration utility
 * Provides easy access to Android capabilities and settings
 */
public class AndroidConfig {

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

    // Android Specific Settings
    public static String getAppPackage() {
        return PropertyUtils.getValue("android.appPackage");
    }

    public static String getAppActivity() {
        return PropertyUtils.getValue("android.appActivity");
    }

    public static String getAVD() {
        return PropertyUtils.getValue("android.avd");
    }

    public static String getAVDLaunchTimeout() {
        return PropertyUtils.getValue("android.avdLaunchTimeout");
    }

    public static String getAVDReadyTimeout() {
        return PropertyUtils.getValue("android.avdReadyTimeout");
    }

    public static String getSystemPort() {
        return PropertyUtils.getValue("android.systemPort");
    }

    public static String getChromeDriverPort() {
        return PropertyUtils.getValue("android.chromeDriverPort");
    }

    // BrowserStack Android
    public static String getBrowserStackAndroidApp() {
        return PropertyUtils.getValue("browserstack.android.app");
    }

    public static String getBrowserStackAndroidDevice() {
        return PropertyUtils.getValue("browserstack.android.device");
    }

    public static String getBrowserStackAndroidOSVersion() {
        return PropertyUtils.getValue("browserstack.android.os_version");
    }

    // SauceLabs Android
    public static String getSauceLabsAndroidApp() {
        return PropertyUtils.getValue("saucelabs.android.app");
    }

    public static String getSauceLabsAndroidDevice() {
        return PropertyUtils.getValue("saucelabs.android.device");
    }

    public static String getSauceLabsAndroidPlatformVersion() {
        return PropertyUtils.getValue("saucelabs.android.platformVersion");
    }

    // Utility method to check if running on Android
    public static boolean isAndroidPlatform() {
        String platform = getPlatformName();
        return platform != null && platform.equalsIgnoreCase("Android");
    }
}
