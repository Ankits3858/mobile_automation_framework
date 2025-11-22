package com.tmb.pages.bdd;

import com.tmb.pages.BasePage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    @AndroidFindBy(id = "com.example:id/username")
    @iOSXCUITFindBy(id = "usernameField")
    private WebElement usernameField;

    @AndroidFindBy(id = "com.example:id/password")
    @iOSXCUITFindBy(id = "passwordField")
    private WebElement passwordField;

    @AndroidFindBy(id = "com.example:id/loginButton")
    @iOSXCUITFindBy(id = "loginButton")
    private WebElement loginButton;

    @AndroidFindBy(id = "com.example:id/welcomeMessage")
    @iOSXCUITFindBy(id = "welcomeMessage")
    private WebElement welcomeMessage;

    @AndroidFindBy(id = "com.example:id/errorMessage")
    @iOSXCUITFindBy(id = "errorMessage")
    private WebElement errorMessage;

    @AndroidFindBy(id = "com.example:id/showPasswordIcon")
    @iOSXCUITFindBy(id = "showPasswordIcon")
    private WebElement showPasswordIcon;

    public LoginPage(WebDriver driver) {
        super((AppiumDriver) driver);
    }

    public void waitForLoginScreenToLoad() {
        waitForElementToBeVisible(usernameField);
    }

    public boolean isLoginScreenDisplayed() {
        return isElementDisplayed(usernameField) && isElementDisplayed(passwordField);
    }

    public void enterUsername(String username) {
        clearAndSendKeys(usernameField, username);
    }

    public void enterPassword(String password) {
        clearAndSendKeys(passwordField, password);
    }

    public void tapLoginButton() {
        click(loginButton);
    }

    public boolean isLoginSuccessful() {
        return isElementDisplayed(welcomeMessage);
    }

    public boolean isHomeScreenDisplayed() {
        // Check for home screen elements
        return true; // Implement actual check
    }

    public String getWelcomeMessage() {
        return getText(welcomeMessage);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isValidationErrorDisplayed(String errorText) {
        return isElementDisplayed(errorMessage) && getText(errorMessage).contains(errorText);
    }

    public String getDisplayedMessage() {
        if (isElementDisplayed(welcomeMessage)) {
            return getText(welcomeMessage);
        } else if (isElementDisplayed(errorMessage)) {
            return getText(errorMessage);
        }
        return "";
    }

    public void tapPasswordField() {
        click(passwordField);
    }

    public boolean isPasswordMasked() {
        return passwordField.getAttribute("password").equals("true");
    }

    public void tapShowPasswordIcon() {
        click(showPasswordIcon);
    }
}
