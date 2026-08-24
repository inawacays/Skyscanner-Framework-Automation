@login
Feature: Login

  Background:
    Given the user is on the Skyscanner home page
    And the user accepts the cookie banner if present

  @regression
  Scenario: Login page should be accessible
    When the user opens the login page
    Then the login page should be displayed

  @regression
  Scenario: Login with environment credentials
    When the user opens the login page
    And the user logs in with environment credentials
    Then the user should be logged in