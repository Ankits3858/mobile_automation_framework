package com.tmb.stepdefinitions;

import com.tmb.context.TestContext;
import com.tmb.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import org.testng.Assert;

public class LoginSteps {

    private final TestContext context;
    private LoginPage loginPage;

    public LoginSteps(TestContext context) {
        this.context = context;
        this.loginPage = context.getPageObjectManager().getLoginPage();
    }

    @Given("the mobile app is launched")
    @Step("Launch the mobile application")
    public void theMobileAppIsLaunched() {
        // App is already launched in hooks
        Assert.assertNotNull(context.getDriver(), "Driver should be initialized");
    }

    @Given("I am on the login screen")
    @Step("Navigate to login screen")
    public void iAmOnTheLoginScreen() {
        loginPage.waitForLoginScreenToLoad();
        Assert.assertTrue(loginPage.isLoginScreenDisplayed(), "Login screen should be displayed");
    }

    @Given("I have valid user credentials")
    @Step("Prepare valid user credentials")
    public void iHaveValidUserCredentials() {
        context.getScenarioContext().setContext("hasValidCredentials", true);
    }

    @When("I enter username {string}")
    @Step("Enter username: {0}")
    public void iEnterUsername(String username) {
        loginPage.enterUsername(username);
        context.getScenarioContext().setContext("username", username);
    }

    @When("I enter password {string}")
    @Step("Enter password")
    public void iEnterPassword(String password) {
        loginPage.enterPassword(password);
        context.getScenarioContext().setContext("password", password);
    }

    @When("I tap on login button")
    @Step("Tap on login button")
    public void iTapOnLoginButton() {
        loginPage.tapLoginButton();
    }

    @Then("I should be logged in successfully")
    @Step("Verify successful login")
    public void iShouldBeLoggedInSuccessfully() {
        Assert.assertTrue(loginPage.isLoginSuccessful(), "User should be logged in successfully");
    }

    @Then("I should see the home screen")
    @Step("Verify home screen is displayed")
    public void iShouldSeeTheHomeScreen() {
        Assert.assertTrue(loginPage.isHomeScreenDisplayed(), "Home screen should be displayed");
    }

    @Then("I should see welcome message {string}")
    @Step("Verify welcome message: {0}")
    public void iShouldSeeWelcomeMessage(String expectedMessage) {
        String actualMessage = loginPage.getWelcomeMessage();
        Assert.assertTrue(actualMessage.contains(expectedMessage), 
            "Welcome message should contain: " + expectedMessage);
    }

    @Then("I should see error message {string}")
    @Step("Verify error message: {0}")
    public void iShouldSeeErrorMessage(String expectedError) {
        String actualError = loginPage.getErrorMessage();
        Assert.assertEquals(actualError, expectedError, "Error message should match");
    }

    @Then("I should remain on login screen")
    @Step("Verify user remains on login screen")
    public void iShouldRemainOnLoginScreen() {
        Assert.assertTrue(loginPage.isLoginScreenDisplayed(), "Should remain on login screen");
    }

    @Then("I should see validation error {string}")
    @Step("Verify validation error: {0}")
    public void iShouldSeeValidationError(String expectedError) {
        Assert.assertTrue(loginPage.isValidationErrorDisplayed(expectedError), 
            "Validation error should be displayed: " + expectedError);
    }

    @Then("login result should be {string}")
    @Step("Verify login result: {0}")
    public void loginResultShouldBe(String expectedResult) {
        boolean isSuccess = loginPage.isLoginSuccessful();
        if ("success".equalsIgnoreCase(expectedResult)) {
            Assert.assertTrue(isSuccess, "Login should be successful");
        } else {
            Assert.assertFalse(isSuccess, "Login should fail");
        }
    }

    @Then("I should see message {string}")
    @Step("Verify message: {0}")
    public void iShouldSeeMessage(String expectedMessage) {
        String actualMessage = loginPage.getDisplayedMessage();
        Assert.assertTrue(actualMessage.contains(expectedMessage), 
            "Message should contain: " + expectedMessage);
    }

    @When("I tap on password field")
    @Step("Tap on password field")
    public void iTapOnPasswordField() {
        loginPage.tapPasswordField();
    }

    @Then("password field should be masked")
    @Step("Verify password field is masked")
    public void passwordFieldShouldBeMasked() {
        Assert.assertTrue(loginPage.isPasswordMasked(), "Password should be masked");
    }

    @When("I tap on show password icon")
    @Step("Tap on show password icon")
    public void iTapOnShowPasswordIcon() {
        loginPage.tapShowPasswordIcon();
    }

    @Then("password should be visible")
    @Step("Verify password is visible")
    public void passwordShouldBeVisible() {
        Assert.assertFalse(loginPage.isPasswordMasked(), "Password should be visible");
    }
}
