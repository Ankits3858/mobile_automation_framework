package com.tmb.context;

import com.tmb.config.ConfigReader;
import com.tmb.pages.PageObjectManager;
import org.openqa.selenium.WebDriver;

public class TestContext {

    private WebDriver driver;
    private PageObjectManager pageObjectManager;
    private ScenarioContext scenarioContext;
    private ConfigReader configReader;

    public TestContext() {
        this.scenarioContext = new ScenarioContext();
        this.configReader = new ConfigReader();
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
        this.pageObjectManager = new PageObjectManager(driver);
    }

    public PageObjectManager getPageObjectManager() {
        if (pageObjectManager == null) {
            throw new IllegalStateException("PageObjectManager not initialized. Driver must be set first.");
        }
        return pageObjectManager;
    }

    public ScenarioContext getScenarioContext() {
        return scenarioContext;
    }

    public ConfigReader getConfigReader() {
        return configReader;
    }
}
