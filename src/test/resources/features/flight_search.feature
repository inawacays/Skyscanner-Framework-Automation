@flightSearch
Feature: Flight Search

  Background:
    Given the user is on the Skyscanner home page
    And the user accepts the cookie banner if present

  @smoke @regression
  Scenario: Search for a one-way flight
    When the user selects "One way" trip type
    And the user enters "Chicago" as the departure location
    And the user enters "New York" as the destination location
    And the user selects a future departure date
    And the user selects 1 adult passenger
    And the user clicks the search button
    Then the flight search results should be displayed

  @regression
  Scenario: Search for a round-trip flight
    When the user selects "Round trip" trip type
    And the user enters "London" as the departure location
    And the user enters "Paris" as the destination location
    And the user selects a future departure date
    And the user selects a future return date
    And the user selects 2 adult passengers
    And the user clicks the search button
    Then the flight search results should be displayed

  @regression
  Scenario Outline: Search for flights between multiple cities
    When the user selects "One way" trip type
    And the user enters "<departure>" as the departure location
    And the user enters "<destination>" as the destination location
    And the user selects a future departure date
    And the user selects 1 adult passenger
    And the user clicks the search button
    Then the flight search results should be displayed

    Examples:
      | departure | destination |
      | Boston    | Miami       |
      | Seattle   | Los Angeles |

  @regression
  Scenario: Apply a filter to search results
    When the user selects "One way" trip type
    And the user enters "Chicago" as the departure location
    And the user enters "New York" as the destination location
    And the user selects a future departure date
    And the user selects 1 adult passenger
    And the user clicks the search button
    Then the flight search results should be displayed
    When the user applies the "Non-stop" filter
    Then the search results should still be displayed