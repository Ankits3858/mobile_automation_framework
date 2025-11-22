@Regression @API @Integration
Feature: API Integration Testing
  As a mobile app
  I need to integrate with backend APIs
  So that data can be synchronized

  Background:
    Given the API endpoint is configured
    And I have valid authentication token

  @Smoke @P1
  Scenario: Verify user profile API integration
    Given I am logged into the mobile app
    When I fetch user profile from API
    Then API response status should be 200
    And response should contain user details
    And mobile app should display correct user data

  @P1
  Scenario: Verify data synchronization between app and API
    Given I update user profile in mobile app
    When I sync data with backend API
    Then API should reflect updated data
    And GET request should return latest data
    And response time should be less than 2000 ms

  @P2
  Scenario: Handle API error scenarios gracefully
    Given API service is unavailable
    When I try to fetch data from API
    Then app should show appropriate error message
    And cached data should be displayed
    And retry mechanism should be triggered

  @P1 @Performance
  Scenario: Verify API performance metrics
    When I make multiple API calls
      | endpoint         | method | count |
      | /api/users       | GET    | 10    |
      | /api/profile     | GET    | 5     |
      | /api/settings    | POST   | 3     |
    Then all requests should complete successfully
    And average response time should be less than 1000 ms
    And no request should exceed 3000 ms
