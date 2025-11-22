@Regression @Login @Mobile
Feature: Mobile App Login Functionality
  As a user
  I want to login to the mobile application
  So that I can access the app features

  Background:
    Given the mobile app is launched
    And I am on the login screen

  @Smoke @P1
  Scenario: Successful login with valid credentials
    Given I have valid user credentials
    When I enter username "testuser@test.com"
    And I enter password "Test@123"
    And I tap on login button
    Then I should be logged in successfully
    And I should see the home screen
    And I should see welcome message "Welcome back!"

  @P1
  Scenario: Login fails with invalid credentials
    When I enter username "invalid@test.com"
    And I enter password "wrongpass"
    And I tap on login button
    Then I should see error message "Invalid credentials"
    And I should remain on login screen

  @P2
  Scenario: Login fails with empty credentials
    When I tap on login button
    Then I should see validation error "Username is required"
    And I should see validation error "Password is required"

  @P1 @DataDriven
  Scenario Outline: Login with multiple user types
    When I enter username "<username>"
    And I enter password "<password>"
    And I tap on login button
    Then login result should be "<result>"
    And I should see message "<message>"

    Examples:
      | username           | password  | result  | message                    |
      | admin@test.com     | Admin@123 | success | Welcome Admin              |
      | user@test.com      | User@123  | success | Welcome User               |
      | guest@test.com     | Guest@123 | success | Welcome Guest              |
      | invalid@test.com   | wrong123  | failure | Invalid credentials        |
      | locked@test.com    | Lock@123  | failure | Account locked             |

  @Security @P1
  Scenario: Password masking is enabled
    When I tap on password field
    And I enter password "secretpass"
    Then password field should be masked
    When I tap on show password icon
    Then password should be visible
