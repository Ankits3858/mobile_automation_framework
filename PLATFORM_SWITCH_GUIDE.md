# Platform Configuration Quick Reference

This guide provides quick commands and configurations for switching between Android and iOS platforms.

## Quick Platform Switch

### Switch to Android
```properties
# In config.properties, uncomment Android section and comment iOS section:

# ========================================
# ANDROID CONFIGURATION (ACTIVE)
# ========================================
platformName=Android
deviceName=emulator-5554
app.path=src/test/resources/apkfiles/app.apk
automationName=UiAutomator2
platformVersion=13.0

android.appPackage=com.example.app
android.appActivity=.MainActivity
```

### Switch to iOS
```properties
# In config.properties, comment Android section and uncomment iOS section:

# ========================================
# iOS CONFIGURATION (ACTIVE)
# ========================================
platformName=iOS
deviceName=iPhone 14 Pro
app.path=src/test/resources/apkfiles/app.ipa
automationName=XCUITest
platformVersion=17.0

ios.bundleId=com.example.app
ios.udid=auto
ios.useNewWDA=true
```

---

## Platform-Specific File Locations

### Android Files
- **APK Location**: `src/test/resources/apkfiles/app.apk`
- **Package/Activity**: Required in config.properties

### iOS Files
- **IPA Location**: `src/test/resources/apkfiles/app.ipa`
- **Bundle ID**: Required in config.properties for real device

---

## Cloud Platform Configuration

### BrowserStack

#### Android on BrowserStack
```properties
mode=BS
platformName=Android

browserstack.username=your_username
browserstack.accesskey=your_access_key
browserstack.android.app=bs://your_android_app_id
browserstack.android.device=Google Pixel 7
browserstack.android.os_version=13.0
```

#### iOS on BrowserStack
```properties
mode=BS
platformName=iOS

browserstack.username=your_username
browserstack.accesskey=your_access_key
browserstack.ios.app=bs://your_ios_app_id
browserstack.ios.device=iPhone 14 Pro
browserstack.ios.os_version=17.0
```

### SauceLabs

#### Android on SauceLabs
```properties
mode=SAUCELABS
platformName=Android

saucelabs.username=your_username
saucelabs.accesskey=your_access_key
saucelabs.android.app=storage:filename=app.apk
saucelabs.android.device=Google Pixel 6 GoogleAPI Emulator
saucelabs.android.platformVersion=12.0
```

#### iOS on SauceLabs
```properties
mode=SAUCELABS
platformName=iOS

saucelabs.username=your_username
saucelabs.accesskey=your_access_key
saucelabs.ios.app=storage:filename=app.ipa
saucelabs.ios.device=iPhone 14 Simulator
saucelabs.ios.platformVersion=17.0
```

---

## Maven Commands

### Run Tests on Specific Platform
```bash
# Android
mvn clean test -DplatformName=Android

# iOS
mvn clean test -DplatformName=iOS
```

### Run with Different Execution Modes
```bash
# Local Android
mvn clean test -Dmode=local -DplatformName=Android

# BrowserStack iOS
mvn clean test -Dmode=BS -DplatformName=iOS

# SauceLabs Android
mvn clean test -Dmode=SAUCELABS -DplatformName=Android
```

---

## Appium Server Commands

### Android
```bash
# Start Appium for Android
appium --base-path /wd/hub --port 4723

# With system port
appium --base-path /wd/hub --port 4723 --default-capabilities '{"systemPort": 8200}'
```

### iOS
```bash
# Start Appium for iOS
appium --base-path /wd/hub --port 4723

# With WDA port
appium --base-path /wd/hub --port 4723 --default-capabilities '{"wdaLocalPort": 8100}'
```

---

## Docker Commands

### Android Container
```bash
# Start Android emulator and test
docker-compose up android-emulator test-runner
```

### Both Platforms (if configured)
```bash
# Start all services
docker-compose up
```

---

## Checklist for Platform Switch

### Switching to Android
- [ ] Update `platformName=Android` in config.properties
- [ ] Ensure .apk file is in `src/test/resources/apkfiles/`
- [ ] Set `android.appPackage` and `android.appActivity`
- [ ] Start Android emulator or connect device
- [ ] Start Appium server
- [ ] Run tests

### Switching to iOS
- [ ] Update `platformName=iOS` in config.properties
- [ ] Ensure .ipa file is in `src/test/resources/apkfiles/`
- [ ] Set `ios.bundleId`
- [ ] Configure Xcode signing (for real device)
- [ ] Start iOS simulator or connect device
- [ ] Build WebDriverAgent (first time only)
- [ ] Start Appium server
- [ ] Run tests

---

## Common Configurations

### config.properties Template (Dual Platform)

```properties
# Execution Mode
mode=local

# ========================================
# ACTIVE PLATFORM CONFIGURATION
# ========================================
# Uncomment the platform you want to use

# --- ANDROID ---
platformName=Android
deviceName=emulator-5554
app.path=src/test/resources/apkfiles/app.apk
automationName=UiAutomator2
platformVersion=13.0
android.appPackage=com.example.app
android.appActivity=.MainActivity

# --- iOS ---
#platformName=iOS
#deviceName=iPhone 14 Pro
#app.path=src/test/resources/apkfiles/app.ipa
#automationName=XCUITest
#platformVersion=17.0
#ios.bundleId=com.example.app
#ios.useNewWDA=true

# ========================================
# CLOUD CONFIGURATIONS
# ========================================

# BrowserStack
browserstack.username=your_username
browserstack.accesskey=your_access_key
browserstack.android.app=bs://android_app_id
browserstack.ios.app=bs://ios_app_id
browserstack.android.device=Google Pixel 7
browserstack.ios.device=iPhone 14 Pro
browserstack.android.os_version=13.0
browserstack.ios.os_version=17.0

# SauceLabs
saucelabs.username=your_username
saucelabs.accesskey=your_access_key
saucelabs.android.app=storage:filename=app.apk
saucelabs.ios.app=storage:filename=app.ipa
saucelabs.android.device=Google Pixel 6 GoogleAPI Emulator
saucelabs.ios.device=iPhone 14 Simulator
saucelabs.android.platformVersion=12.0
saucelabs.ios.platformVersion=17.0

# Common Settings (applies to both platforms)
auto.grant.permissions=true
auto.accept.alerts=true
no.reset=false
full.reset=false
```

---

## Upload Apps to Cloud

### BrowserStack

#### Upload Android APK
```bash
curl -u "username:access_key" \
-X POST "https://api-cloud.browserstack.com/app-automate/upload" \
-F "file=@src/test/resources/apkfiles/app.apk"
```

#### Upload iOS IPA
```bash
curl -u "username:access_key" \
-X POST "https://api-cloud.browserstack.com/app-automate/upload" \
-F "file=@src/test/resources/apkfiles/app.ipa"
```

### SauceLabs

#### Upload Android APK
```bash
curl -u "username:access_key" \
-X POST "https://api.us-west-1.saucelabs.com/v1/storage/upload" \
-F "file=@src/test/resources/apkfiles/app.apk" \
-F "name=app.apk"
```

#### Upload iOS IPA
```bash
curl -u "username:access_key" \
-X POST "https://api.us-west-1.saucelabs.com/v1/storage/upload" \
-F "file=@src/test/resources/apkfiles/app.ipa" \
-F "name=app.ipa"
```

---

## Framework Classes Reference

### Configuration Classes
- **AndroidConfig.java** - Android-specific configuration utility
- **IOSConfig.java** - iOS-specific configuration utility
- **PropertyUtils.java** - General property reader

### Driver Implementations
- **LocalDriverImpl.java** - Supports both Android and iOS
- **BrowserStackImpl.java** - Platform-aware BrowserStack driver
- **SauceLabsImpl.java** - Platform-aware SauceLabs driver

### Usage in Code
```java
// Check platform at runtime
if (IOSConfig.isIOSPlatform()) {
    // iOS-specific code
} else if (AndroidConfig.isAndroidPlatform()) {
    // Android-specific code
}

// Get platform-specific values
String appPath = IOSConfig.isIOSPlatform() 
    ? IOSConfig.getAppPath() 
    : AndroidConfig.getAppPath();
```

---

## Troubleshooting Platform Issues

### Android Issues
```bash
# Check connected devices
adb devices

# Restart ADB
adb kill-server
adb start-server

# Check app package
aapt dump badging app.apk | grep package
```

### iOS Issues
```bash
# Check simulators
xcrun simctl list devices

# Check real devices
idevice_id -l

# Verify WebDriverAgent
curl http://localhost:8100/status
```

---

## Pro Tips

1. **Keep both .apk and .ipa files** in the same directory for easy switching
2. **Use environment variables** for sensitive credentials
3. **Maintain separate test suites** for platform-specific features
4. **Use Cucumber tags** to organize tests: `@android`, `@ios`, `@cross-platform`
5. **Automate platform detection** in CI/CD pipelines
6. **Document platform differences** in your test cases

---

## Need Help?

- **Android Setup**: See README.md
- **iOS Setup**: See IOS_SETUP_GUIDE.md
- **Cloud Platforms**: See BrowserStack/SauceLabs documentation
- **Quick Start**: See QUICKSTART.md
