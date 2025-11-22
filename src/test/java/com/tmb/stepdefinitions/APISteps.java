package com.tmb.stepdefinitions;

import com.tmb.context.TestContext;
import com.tmb.utils.APIUtils;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class APISteps {

    private final TestContext context;
    private APIUtils apiUtils;
    private Response apiResponse;

    public APISteps(TestContext context) {
        this.context = context;
        this.apiUtils = new APIUtils();
    }

    @Given("the API endpoint is configured")
    @Step("Configure API endpoint")
    public void theAPIEndpointIsConfigured() {
        apiUtils.setBaseURI(context.getConfigReader().getApiBaseUrl());
    }

    @And("I have valid authentication token")
    @Step("Set authentication token")
    public void iHaveValidAuthenticationToken() {
        String token = apiUtils.getAuthToken();
        context.getScenarioContext().setContext("authToken", token);
    }

    @Given("I am logged into the mobile app")
    @Step("Login to mobile app")
    public void iAmLoggedIntoTheMobileApp() {
        // Mobile app login already handled
        context.getScenarioContext().setContext("isLoggedIn", true);
    }

    @When("I fetch user profile from API")
    @Step("Fetch user profile from API")
    public void iFetchUserProfileFromAPI() {
        apiResponse = apiUtils.getUserProfile();
        context.getScenarioContext().setContext("apiResponse", apiResponse);
    }

    @Then("API response status should be {int}")
    @Step("Verify API response status is {0}")
    public void apiResponseStatusShouldBe(int expectedStatus) {
        Assert.assertEquals(apiResponse.getStatusCode(), expectedStatus, 
            "API response status should be: " + expectedStatus);
    }

    @And("response should contain user details")
    @Step("Verify response contains user details")
    public void responseShouldContainUserDetails() {
        Assert.assertNotNull(apiResponse.jsonPath().get("user"), 
            "Response should contain user details");
        Assert.assertNotNull(apiResponse.jsonPath().get("user.email"), 
            "Response should contain user email");
    }

    @And("mobile app should display correct user data")
    @Step("Verify mobile app displays correct user data")
    public void mobileAppShouldDisplayCorrectUserData() {
        String apiEmail = apiResponse.jsonPath().getString("user.email");
        String appEmail = context.getPageObjectManager().getProfilePage().getUserEmail();
        Assert.assertEquals(appEmail, apiEmail, "App should display correct email from API");
    }

    @Given("I update user profile in mobile app")
    @Step("Update user profile in mobile app")
    public void iUpdateUserProfileInMobileApp() {
        context.getPageObjectManager().getProfilePage().updateProfile("Updated Name");
        context.getScenarioContext().setContext("updatedName", "Updated Name");
    }

    @When("I sync data with backend API")
    @Step("Sync data with backend API")
    public void iSyncDataWithBackendAPI() {
        apiResponse = apiUtils.syncUserProfile((String) context.getScenarioContext().getContext("updatedName"));
    }

    @Then("API should reflect updated data")
    @Step("Verify API reflects updated data")
    public void apiShouldReflectUpdatedData() {
        String updatedName = apiResponse.jsonPath().getString("user.name");
        Assert.assertEquals(updatedName, context.getScenarioContext().getContext("updatedName"), 
            "API should reflect updated data");
    }

    @And("GET request should return latest data")
    @Step("Verify GET request returns latest data")
    public void getRequestShouldReturnLatestData() {
        Response getResponse = apiUtils.getUserProfile();
        String latestName = getResponse.jsonPath().getString("user.name");
        Assert.assertEquals(latestName, context.getScenarioContext().getContext("updatedName"), 
            "GET should return latest data");
    }

    @And("response time should be less than {int} ms")
    @Step("Verify response time is less than {0} ms")
    public void responseTimeShouldBeLessThanMs(int maxTime) {
        long responseTime = apiResponse.getTime();
        Assert.assertTrue(responseTime < maxTime, 
            "Response time should be less than " + maxTime + " ms. Actual: " + responseTime);
    }

    @Given("API service is unavailable")
    @Step("Simulate API service unavailable")
    public void apiServiceIsUnavailable() {
        apiUtils.setBaseURI("http://invalid-url-for-testing.com");
    }

    @When("I try to fetch data from API")
    @Step("Try to fetch data from API")
    public void iTryToFetchDataFromAPI() {
        try {
            apiResponse = apiUtils.getUserProfile();
        } catch (Exception e) {
            context.getScenarioContext().setContext("apiException", e);
        }
    }

    @Then("app should show appropriate error message")
    @Step("Verify app shows appropriate error message")
    public void appShouldShowAppropriateErrorMessage() {
        Assert.assertTrue(context.getPageObjectManager().getProfilePage().isErrorMessageDisplayed(), 
            "App should show error message");
    }

    @And("cached data should be displayed")
    @Step("Verify cached data is displayed")
    public void cachedDataShouldBeDisplayed() {
        Assert.assertTrue(context.getPageObjectManager().getProfilePage().isCachedDataDisplayed(), 
            "Cached data should be displayed");
    }

    @And("retry mechanism should be triggered")
    @Step("Verify retry mechanism is triggered")
    public void retryMechanismShouldBeTriggered() {
        int retryCount = (int) context.getScenarioContext().getContext("retryCount");
        Assert.assertTrue(retryCount > 0, "Retry mechanism should be triggered");
    }

    @When("I make multiple API calls")
    @Step("Make multiple API calls")
    public void iMakeMultipleAPICalls(DataTable dataTable) {
        List<Map<String, String>> requests = dataTable.asMaps();
        for (Map<String, String> request : requests) {
            String endpoint = request.get("endpoint");
            String method = request.get("method");
            int count = Integer.parseInt(request.get("count"));
            
            for (int i = 0; i < count; i++) {
                apiUtils.makeRequest(endpoint, method);
            }
        }
    }

    @Then("all requests should complete successfully")
    @Step("Verify all requests completed successfully")
    public void allRequestsShouldCompleteSuccessfully() {
        Assert.assertTrue(apiUtils.areAllRequestsSuccessful(), 
            "All requests should complete successfully");
    }

    @And("average response time should be less than {int} ms")
    @Step("Verify average response time is less than {0} ms")
    public void averageResponseTimeShouldBeLessThanMs(int maxAvgTime) {
        double avgResponseTime = apiUtils.getAverageResponseTime();
        Assert.assertTrue(avgResponseTime < maxAvgTime, 
            "Average response time should be less than " + maxAvgTime + " ms. Actual: " + avgResponseTime);
    }

    @And("no request should exceed {int} ms")
    @Step("Verify no request exceeds {0} ms")
    public void noRequestShouldExceedMs(int maxTime) {
        long maxResponseTime = apiUtils.getMaxResponseTime();
        Assert.assertTrue(maxResponseTime < maxTime, 
            "No request should exceed " + maxTime + " ms. Max: " + maxResponseTime);
    }
}
