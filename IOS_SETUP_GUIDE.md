# iOS Setup Guide

This guide provides comprehensive instructions for setting up and running iOS tests using this framework with both simulators and real devices.

## Table of Contents
- [Prerequisites](#prerequisites)
- [iOS Simulator Setup](#ios-simulator-setup)
- [iOS Real Device Setup](#ios-real-device-setup)
- [Xcode Configuration](#xcode-configuration)
- [WebDriverAgent Setup](#webdriveragent-setup)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Troubleshooting](#troubleshooting)

---

## Prerequisites

### Required Software
1. **macOS** - iOS testing requires macOS (Catalina 10.15 or later recommended)
2. **Xcode** - Latest version from App Store
3. **Xcode Command Line Tools**
   ```bash
   xcode-select --install
   ```
4. **Homebrew** - Package manager for macOS
   ```bash
   /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
   ```
5. **Node.js and npm** - Version 14.x or later
   ```bash
   brew install node
   ```
6. **Appium** - Version 2.0 or later
   ```bash
   npm install -g appium
   appium driver install xcuitest
   ```
7. **Java JDK** - Version 11 or later
8. **Maven** - Version 3.6 or later
   ```bash
   brew install maven
   ```

### Optional Tools
```bash
# iOS device console logger
npm install -g deviceconsole

# iOS deploy tool for real device testing
brew install ios-deploy

# Carthage for dependency management
brew install carthage

# libimobiledevice for device communication
brew install libimobiledevice

# ideviceinstaller for app installation
brew install ideviceinstaller
```

---

## iOS Simulator Setup

### 1. Install iOS Simulators
```bash
# List available simulators
xcrun simctl list devices

# Install specific iOS version (example: iOS 17.0)
xcodebuild -downloadPlatform iOS

# Create a new simulator
xcrun simctl create "iPhone 14 Pro Test" "iPhone 14 Pro" "iOS17.0"
```

### 2. Configure Simulator
```bash
# Boot simulator
xcrun simctl boot "iPhone 14 Pro"

# Open Simulator app
open -a Simulator

# Set simulator language
xcrun simctl spawn booted defaults write .GlobalPreferences AppleLanguages -array en

# Set simulator locale
xcrun simctl spawn booted defaults write .GlobalPreferences AppleLocale -string en_US
```

### 3. Update config.properties for Simulator
```properties
# iOS Simulator Configuration
platformName=iOS
deviceName=iPhone 14 Pro
app.path=src/test/resources/apkfiles/app.ipa
automationName=XCUITest
platformVersion=17.0

# iOS Specific Settings (Simulator)
ios.udid=auto
ios.useNewWDA=true
ios.wdaLocalPort=8100
ios.simulator.startupTimeout=120000
ios.isHeadless=false
ios.connectHardwareKeyboard=false
```

---

## iOS Real Device Setup

### 1. Developer Account Setup
1. Sign up for Apple Developer Program ($99/year)
2. Get Team ID from developer.apple.com
3. Configure Xcode with your Apple ID:
   - Open Xcode → Preferences → Accounts
   - Click "+" and add Apple ID
   - Select your team

### 2. Get Device UDID
```bash
# Method 1: Using idevice_id
brew install libimobiledevice
idevice_id -l

# Method 2: Using system_profiler
system_profiler SPUSBDataType | grep "Serial Number"

# Method 3: Using Xcode
# Window → Devices and Simulators → Select device → Identifier
```

### 3. Device Provisioning
1. Connect device via USB
2. Trust computer on device when prompted
3. Enable Developer Mode on device (iOS 16+):
   - Settings → Privacy & Security → Developer Mode → ON
4. Register device in Apple Developer Portal

### 4. Certificate Setup
```bash
# Create keychain access certificate
# Open Keychain Access → Certificate Assistant → Create a Certificate
# Certificate Type: Code Signing
# Name: iOS Developer

# Or request certificate from Apple Developer Portal
```

### 5. Update config.properties for Real Device
```properties
# iOS Real Device Configuration
platformName=iOS
deviceName=Ankit's iPhone
app.path=src/test/resources/apkfiles/app.ipa
automationName=XCUITest
platformVersion=17.0

# iOS Real Device Settings
ios.bundleId=com.example.app
ios.udid=YOUR_DEVICE_UDID
ios.xcodeOrgId=YOUR_TEAM_ID
ios.xcodeSigningId=iPhone Developer
ios.updatedWDABundleId=com.yourcompany.WebDriverAgentRunner
ios.useNewWDA=true
ios.wdaLocalPort=8100
ios.showXcodeLog=true
ios.realDeviceLogger=/usr/local/lib/node_modules/deviceconsole/deviceconsole
```

---

## Xcode Configuration

### 1. Open WebDriverAgent Project
```bash
# Navigate to WebDriverAgent location
cd /usr/local/lib/node_modules/appium/node_modules/appium-xcuitest-driver/node_modules/appium-webdriveragent

# Open in Xcode
open WebDriverAgent.xcodeproj
```

### 2. Configure Signing (Real Device Only)
1. Select WebDriverAgentLib target
   - General → Signing → Select your Team
   - Change Bundle Identifier to unique value: `com.yourcompany.WebDriverAgentLib`

2. Select WebDriverAgentRunner target
   - General → Signing → Select your Team
   - Change Bundle Identifier: `com.yourcompany.WebDriverAgentRunner`
   - Capabilities → Add "Background Modes"

3. Select IntegrationApp target
   - General → Signing → Select your Team
   - Change Bundle Identifier: `com.yourcompany.IntegrationApp`

### 3. Build WebDriverAgent
```bash
# For Simulator
xcodebuild -project WebDriverAgent.xcodeproj -scheme WebDriverAgentRunner -destination 'platform=iOS Simulator,name=iPhone 14 Pro' test

# For Real Device
xcodebuild -project WebDriverAgent.xcodeproj -scheme WebDriverAgentRunner -destination 'id=YOUR_DEVICE_UDID' test
```

---

## WebDriverAgent Setup

### 1. Install WDA
```bash
# Install XCUITest driver
appium driver install xcuitest

# Verify installation
appium driver list --installed
```

### 2. Build and Test WDA
```bash
# Start Appium server
appium --base-path /wd/hub

# In another terminal, verify WDA
curl http://localhost:8100/status
```

### 3. Trust Developer App (Real Device)
1. On device: Settings → General → VPN & Device Management
2. Trust your developer certificate
3. Trust WebDriverAgent app when launched

---

## Configuration

### 1. Update config.properties

#### For Local iOS Simulator:
```properties
mode=local
platformName=iOS
deviceName=iPhone 14 Pro
app.path=src/test/resources/apkfiles/app.ipa
automationName=XCUITest
platformVersion=17.0
ios.useNewWDA=true
```

#### For BrowserStack iOS:
```properties
mode=BS
platformName=iOS
browserstack.username=your_username
browserstack.accesskey=your_access_key
browserstack.ios.app=bs://your_ios_app_id
browserstack.ios.device=iPhone 14 Pro
browserstack.ios.os_version=17.0
```

#### For SauceLabs iOS:
```properties
mode=SAUCELABS
platformName=iOS
saucelabs.username=your_username
saucelabs.accesskey=your_access_key
saucelabs.ios.app=storage:filename=app.ipa
saucelabs.ios.device=iPhone 14 Simulator
saucelabs.ios.platformVersion=17.0
```

### 2. Place .ipa File
- Copy your .ipa file to `src/test/resources/apkfiles/`
- Update `app.path` in config.properties

### 3. Upload App to Cloud (if using BrowserStack/SauceLabs)

#### BrowserStack:
```bash
curl -u "username:access_key" \
-X POST "https://api-cloud.browserstack.com/app-automate/upload" \
-F "file=@/path/to/app.ipa"
```

#### SauceLabs:
```bash
curl -u "username:access_key" \
-X POST "https://api.us-west-1.saucelabs.com/v1/storage/upload" \
-F "file=@/path/to/app.ipa" \
-F "name=app.ipa"
```

---

## Running Tests

### 1. Start Appium Server (Local only)
```bash
# Basic start
appium

# With custom port and base path
appium --port 4723 --base-path /wd/hub

# With logging
appium --log-level debug --log appium.log
```

### 2. Run Tests via Maven
```bash
# Run all tests
mvn clean test

# Run specific test
mvn clean test -Dtest=TapTests

# Run with specific platform
mvn clean test -DplatformName=iOS

# Run Cucumber tests
mvn clean test -Dcucumber.filter.tags="@ios"
```

### 3. Run Tests via TestNG XML
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

---

## Troubleshooting

### Common Issues and Solutions

#### 1. WebDriverAgent Build Failed
**Error:** `xcodebuild failed with code 65`

**Solution:**
```bash
# Clean derived data
rm -rf ~/Library/Developer/Xcode/DerivedData

# Rebuild WDA
cd /path/to/WebDriverAgent
xcodebuild clean build -project WebDriverAgent.xcodeproj -scheme WebDriverAgentRunner -destination 'platform=iOS Simulator,name=iPhone 14 Pro'
```

#### 2. Could not create WebDriverAgent session
**Error:** `Could not proxy command to remote server. Original error: 404 - ...`

**Solution:**
- Ensure WDA is built and signed correctly
- Check if device is in developer mode
- Trust developer certificate on device
- Restart Appium server

#### 3. Signing Certificate Not Found
**Error:** `No signing certificate "iOS Development" found`

**Solution:**
1. Open Xcode → Preferences → Accounts
2. Select your Apple ID → Manage Certificates
3. Create iOS Development Certificate
4. Update Team ID in config.properties

#### 4. App Installation Failed
**Error:** `Failed to install app`

**Solution:**
```bash
# Check app signature
codesign -dv --verbose=4 /path/to/app.ipa

# Verify device trust
idevicepair validate

# If validation fails, repair pairing
idevicepair unpair
idevicepair pair
```

#### 5. Device Not Found
**Error:** `Device not found or not connected`

**Solution:**
```bash
# List devices
idevice_id -l

# If empty, check USB connection and trust
# On device: Settings → General → Reset → Reset Location & Privacy
# Reconnect and trust computer again
```

#### 6. Xcode Version Mismatch
**Error:** `requires a development team`

**Solution:**
```bash
# Update Xcode command line tools
sudo xcode-select --switch /Applications/Xcode.app/Contents/Developer
sudo xcodebuild -license accept

# Install latest command line tools
xcode-select --install
```

#### 7. Port Already in Use
**Error:** `Port 8100 already in use`

**Solution:**
```bash
# Find process using port
lsof -ti:8100

# Kill process
kill -9 $(lsof -ti:8100)

# Or use different port in config
ios.wdaLocalPort=8101
```

#### 8. Simulator Not Booting
**Error:** `Unable to boot device`

**Solution:**
```bash
# Shutdown all simulators
xcrun simctl shutdown all

# Erase simulator
xcrun simctl erase "iPhone 14 Pro"

# Boot again
xcrun simctl boot "iPhone 14 Pro"
```

### Debug Commands

```bash
# Check iOS version on device
ideviceinfo -k ProductVersion

# View device logs
idevicesyslog

# View app logs
idevicecrashreport -e com.example.app

# Check Appium doctor
appium-doctor --ios

# Verify XCUITest driver
appium driver doctor xcuitest
```

---

## Best Practices

1. **Use Specific iOS Versions** - Specify exact platformVersion in capabilities
2. **Clean Builds** - Regularly clean DerivedData folder
3. **Update Dependencies** - Keep Appium and XCUITest driver updated
4. **Device Management** - Use Xcode's Devices window for device management
5. **Parallel Testing** - Use multiple simulators with different ports
6. **Logging** - Enable verbose logging during debugging
7. **Network Stability** - Ensure stable network for cloud providers

---

## Additional Resources

- [Appium XCUITest Driver Documentation](http://appium.io/docs/en/drivers/ios-xcuitest/)
- [Apple Developer Documentation](https://developer.apple.com/documentation/)
- [WebDriverAgent GitHub](https://github.com/appium/WebDriverAgent)
- [iOS Capabilities](http://appium.io/docs/en/writing-running-appium/caps/)

---

## Support

For issues specific to this framework, please open an issue on the project repository with:
- iOS version
- Xcode version
- Appium version
- Complete error logs
- config.properties (remove sensitive data)
