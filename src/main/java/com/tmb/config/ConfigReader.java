package com.tmb.config;

import com.tmb.utils.PropertyUtils;
import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "system:env",
        "file:src/test/resources/config/config.properties"
})
public interface ConfigReader extends Config {

    @Key("mode")
    @DefaultValue("local")
    String getMode();

    @Key("platformName")
    @DefaultValue("Android")
    String getPlatformName();

    @Key("deviceName")
    @DefaultValue("emulator")
    String getDeviceName();

    @Key("app.path")
    String getAppPath();

    @Key("automationName")
    @DefaultValue("UiAutomator2")
    String getAutomationName();

    @Key("browserstack.username")
    String getBrowserStackUsername();

    @Key("browserstack.accesskey")
    String getBrowserStackAccessKey();

    @Key("saucelabs.username")
    String getSauceLabsUsername();

    @Key("saucelabs.accesskey")
    String getSauceLabsAccessKey();

    @Key("aws.accesskey")
    String getAwsAccessKey();

    @Key("aws.secretkey")
    String getAwsSecretKey();

    @Key("aws.region")
    @DefaultValue("us-west-2")
    String getAwsRegion();

    @Key("aws.s3.bucket")
    String getAwsS3Bucket();

    @Key("api.base.url")
    String getApiBaseUrl();

    @Key("implicit.wait")
    @DefaultValue("10")
    int getImplicitWait();

    @Key("explicit.wait")
    @DefaultValue("20")
    int getExplicitWait();

    @Key("retry.count")
    @DefaultValue("3")
    int getRetryCount();

    @Key("parallel.execution")
    @DefaultValue("false")
    boolean isParallelExecution();

    @Key("thread.count")
    @DefaultValue("5")
    int getThreadCount();

    @Key("screenshot.on.failure")
    @DefaultValue("true")
    boolean isScreenshotOnFailure();

    @Key("video.recording")
    @DefaultValue("false")
    boolean isVideoRecording();

    @Key("report.path")
    @DefaultValue("target/reports")
    String getReportPath();
}
