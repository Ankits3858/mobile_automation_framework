package com.tmb.pages.bdd;

import com.tmb.pages.BasePage;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super((AppiumDriver) driver);
    }

    public boolean isHomeScreenDisplayed() {
        return true; // Implement actual check
    }
}
