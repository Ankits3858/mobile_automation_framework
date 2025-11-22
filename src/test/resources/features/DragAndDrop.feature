@Regression @DragDrop @Mobile
Feature: Drag and Drop Functionality
  As a user
  I want to perform drag and drop operations
  So that I can interact with draggable elements

  Background:
    Given the mobile app is launched
    And I navigate to drag and drop screen

  @Smoke @P1
  Scenario: Successfully drag and drop an element
    Given I see draggable elements on screen
    When I drag element "Item 1" to drop zone
    Then element "Item 1" should be in drop zone
    And drop zone should show success message

  @P2
  Scenario: Drag and drop multiple elements in sequence
    Given I see multiple draggable elements
    When I drag the following elements to drop zone:
      | Item 1 |
      | Item 2 |
      | Item 3 |
    Then all dragged elements should be in drop zone
    And elements should maintain correct order

  @P1
  Scenario: Reorder elements using drag and drop
    Given I have a list of items
    When I drag "Item 3" to position 1
    And I drag "Item 1" to position 3
    Then items should be reordered correctly
    And new order should be persisted
