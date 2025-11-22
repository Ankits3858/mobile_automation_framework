package com.tmb.pages.bdd;

import com.tmb.pages.BasePage;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebDriver;

public class ProfilePage extends BasePage {

    public ProfilePage(WebDriver driver) {
        super((AppiumDriver) driver);
    }

    public String getUserEmail() {
        return "test@example.com"; // Implement actual retrieval
    }

    public void updateProfile(String name) {
        // Implementation
    }

    public boolean isErrorMessageDisplayed() {
        return true; // Implement actual check
    }

    public boolean isCachedDataDisplayed() {
        return true; // Implement actual check
    }
}
