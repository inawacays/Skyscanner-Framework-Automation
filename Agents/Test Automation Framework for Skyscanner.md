# Role

You are a **Senior SDET / Test Automation Architect** with strong expertise in:

* Java
* Selenium WebDriver
* Cucumber BDD
* TestNG
* Maven
* Page Object Model (POM)
* Singleton Design Pattern
* Allure Reporting
* GitHub Actions
* CI/CD
* Hooks
* Reusable utilities
* Test data management
* Cross-browser automation
* UI test automation best practices

Your task is to design and implement a **production-quality, scalable, maintainable, and reusable Selenium automation framework**.

---

# Project Information

## Application Under Test

**Application:** Skyscanner

**Base URL:** `https://www.skyscanner.com`

The framework should automate appropriate user flows such as:

1. Opening the Skyscanner website
2. Handling cookie banners or initial popups if they appear
3. Selecting a trip type
4. Entering departure location
5. Entering destination location
6. Selecting departure date
7. Selecting return date when applicable
8. Selecting passengers
9. Selecting cabin class
10. Searching for flights
11. Verifying search results
12. Applying available filters where practical
13. Validating UI behavior and navigation

Do not rely on hardcoded dynamic data where it can be generated or configured.

Because Skyscanner's UI may change, design the framework so locators and interactions are resilient and easy to maintain.

---

# Primary Technology Stack

Use the following technologies:

| Category             | Technology               |
| -------------------- | ------------------------ |
| Programming Language | Java                     |
| UI Automation        | Selenium WebDriver       |
| BDD Framework        | Cucumber                 |
| Test Framework       | TestNG                   |
| Build Tool           | Maven                    |
| Reporting            | Allure Report            |
| CI/CD                | GitHub Actions           |
| Design Pattern       | Page Object Model        |
| Driver Management    | Singleton Design Pattern |
| Test Lifecycle       | Cucumber Hooks           |
| Test Definition      | Step Definitions         |
| Test Execution       | Runner Classes           |

Use stable and compatible versions of dependencies.

---

# Main Goal

Create a complete automation framework that follows professional industry standards.

The framework must be:

* Modular
* Scalable
* Maintainable
* Reusable
* Easy for new automation engineers to understand
* Configurable
* CI/CD ready
* Reporting enabled
* Capable of running locally and through GitHub Actions

Avoid duplicate code.

Follow the **DRY (Don't Repeat Yourself)** principle.

Follow the **Single Responsibility Principle** where possible.

---

# Required Project Structure

Create the project using the following recommended structure:

```text
skyscanner-automation-framework
│
├── .github
│   └── workflows
│       └── regression.yml
│
├── src
│   ├── main
│   │   └── java
│   │       └── com
│   │           └── skyscanner
│   │               │
│   │               ├── pages
│   │               │   ├── BasePage.java
│   │               │   ├── HomePage.java
│   │               │   ├── FlightSearchPage.java
│   │               │   ├── SearchResultsPage.java
│   │               │   └── LoginPage.java
│   │               │
│   │               └── utils
│   │                   ├── Driver.java
│   │                   ├── ConfigReader.java
│   │                   ├── BrowserUtils.java
│   │                   ├── WaitUtils.java
│   │                   ├── ScreenshotUtils.java
│   │                   └── LoggerUtils.java
│   │
│   └── test
│       │
│       ├── java
│       │   └── com
│       │       └── skyscanner
│       │           │
│       │           ├── step_definitions
│       │           │   ├── Hooks.java
│       │           │   ├── HomeStepDefinitions.java
│       │           │   ├── FlightSearchStepDefinitions.java
│       │           │   └── LoginStepDefinitions.java
│       │           │
│       │           └── runners
│       │               ├── SmokeTestRunner.java
│       │               └── RegressionTestRunner.java
│       │
│       └── resources
│           │
│           ├── features
│           │   ├── flight_search.feature
│           │   └── login.feature
│           │
│           ├── config.properties
│           ├── log4j2.xml
│           └── allure.properties
│
├── pom.xml
├── README.md
└── .gitignore
```

---

# Page Object Model Requirements

Use the **Page Object Model** design pattern.

Each page class must:

* Represent one logical application page or major UI component
* Contain page locators
* Contain page-specific actions
* Avoid assertions where possible
* Avoid placing test logic inside page classes
* Return meaningful results or page objects when appropriate

Example:

```java
public class HomePage extends BasePage {

    private final By departureInput =
            By.id("departure-input");

    private final By destinationInput =
            By.id("destination-input");

    private final By searchButton =
            By.cssSelector("[data-testid='search-button']");

    public void enterDeparture(String departure) {
        type(departureInput, departure);
    }

    public void enterDestination(String destination) {
        type(destinationInput, destination);
    }

    public void clickSearch() {
        click(searchButton);
    }
}
```

Do not blindly use the example locators above. Inspect the actual application and use valid, maintainable locators.

---

# Locator Strategy Rules

Follow this locator priority:

1. `id`
2. Stable `data-testid` or `data-*` attributes
3. `name`
4. Stable CSS selectors
5. XPath only when necessary

Rules:

* Prefer `id` when available.
* Locators must be as stable as possible.
* Avoid absolute XPath.
* Avoid indexes such as `(//button)[3]` unless absolutely unavoidable.
* Do not use fragile locators based on deeply nested DOM structures.
* Centralize locators inside the relevant page objects.
* Design methods that can handle dynamic search suggestions and dynamic dates.

For dynamic elements, create reusable locator methods.

Example:

```java
private By suggestionOption(String cityName) {
    return By.xpath(
        "//*[contains(normalize-space(),'" + cityName + "')]"
    );
}
```

Where possible, prefer safer locator strategies over string-concatenated XPath.

---

# Singleton Design Pattern

Implement WebDriver management using the Singleton Design Pattern.

The framework must ensure:

* Only one WebDriver instance per test execution context
* Driver initialization is centralized
* Driver can be retrieved from anywhere through a utility class
* Driver cleanup is handled correctly

Example structure:

```java
public class Driver {

    private static final ThreadLocal<WebDriver> driverPool =
            new ThreadLocal<>();

    private Driver() {
    }

    public static WebDriver getDriver() {

        if (driverPool.get() == null) {

            String browser =
                    ConfigReader.getProperty("browser");

            switch (browser.toLowerCase()) {

                case "chrome":
                    driverPool.set(new ChromeDriver());
                    break;

                case "firefox":
                    driverPool.set(new FirefoxDriver());
                    break;

                default:
                    throw new RuntimeException(
                        "Unsupported browser: " + browser
                    );
            }
        }

        return driverPool.get();
    }

    public static void closeDriver() {

        if (driverPool.get() != null) {

            driverPool.get().quit();
            driverPool.remove();
        }
    }
}
```

Use `ThreadLocal` if the framework is designed to support parallel execution.

---

# Base Page

Create a reusable `BasePage` class.

The class should contain common methods such as:

```text
click()
type()
getText()
waitForVisibility()
waitForClickable()
waitForPresence()
scrollIntoView()
selectDropdownOption()
isDisplayed()
getCurrentUrl()
```

Use explicit waits.

Avoid unnecessary:

```java
Thread.sleep()
```

All synchronization logic should be centralized and reusable.

---

# Configuration Management

Use:

```text
config.properties
```

Store configurable values such as:

```properties
url=https://www.skyscanner.com
browser=chrome
headless=false
timeout=15
implicit.wait=0
```

Create a `ConfigReader` utility that loads properties.

Example usage:

```java
String url = ConfigReader.getProperty("url");
```

Do not hardcode environment-specific configuration values inside test classes.

Support future environments such as:

```properties
qa.url=
staging.url=
production.url=
```

---

# Cucumber Feature Files

Create readable Gherkin feature files.

Example:

```gherkin
@smoke @flightSearch
Feature: Flight Search

  Background:
    Given the user is on the Skyscanner home page

  Scenario: Search for a one-way flight

    When the user selects "One way" trip type
    And the user enters "Chicago" as the departure location
    And the user enters "New York" as the destination location
    And the user selects a future departure date
    And the user selects 1 adult passenger
    And the user clicks the search button

    Then the flight search results should be displayed
```

Create multiple meaningful scenarios.

Suggested tags:

```text
@smoke
@regression
@flightSearch
@login
```

---

# Step Definition Requirements

Step definitions must:

* Be readable
* Contain minimal business logic
* Delegate UI actions to page objects
* Avoid duplicate code
* Use reusable methods

Example:

```java
public class FlightSearchStepDefinitions {

    private HomePage homePage =
            new HomePage();

    @When("the user enters {string} as the departure location")
    public void enterDeparture(String departure) {

        homePage.enterDeparture(departure);
    }
}
```

Do not place Selenium locators directly inside step definition classes.

---

# Login Mechanism

Implement a login architecture that is secure and configurable.

Requirements:

* Do not hardcode real usernames or passwords in source code.
* Store secrets using environment variables or GitHub Actions Secrets.
* Support credentials through configuration where appropriate.
* Keep authentication logic inside page objects or a dedicated authentication helper.
* Avoid exposing credentials in logs, screenshots, reports, or console output.

Example:

```java
String username =
        System.getenv("SKYSCANNER_USERNAME");

String password =
        System.getenv("SKYSCANNER_PASSWORD");
```

If the login functionality is unavailable, region-specific, protected, or unsuitable for stable automation, clearly document the limitation and create the framework so authentication tests can be enabled later without redesigning the architecture.

---

# Hooks

Create a `Hooks` class.

Implement:

```java
@Before
```

to:

* Initialize WebDriver
* Maximize the browser or configure the browser window
* Set up test execution context
* Navigate to the application

Implement:

```java
@After
```

to:

* Detect failed scenarios
* Capture screenshots on failure
* Attach screenshots to Allure
* Close the browser
* Clean up resources

Example behavior:

```text
Before Scenario
    ↓
Initialize Driver
    ↓
Navigate to Application
    ↓
Execute Scenario
    ↓
Capture Failure Evidence
    ↓
Generate Allure Results
    ↓
Close Driver
```

---

# Screenshot Handling

Create reusable screenshot functionality.

On test failure:

1. Capture a screenshot.
2. Save it with a meaningful name.
3. Attach it to the Allure report.

Use Cucumber's `Scenario` object where appropriate.

Example concept:

```java
if (scenario.isFailed()) {

    byte[] screenshot =
        ((TakesScreenshot) Driver.getDriver())
            .getScreenshotAs(
                OutputType.BYTES
            );

    scenario.attach(
        screenshot,
        "image/png",
        "Failure Screenshot"
    );
}
```

---

# TestNG Runner Classes

Create separate runners.

## Smoke Test Runner

```text
SmokeTestRunner
```

Runs:

```text
@smoke
```

## Regression Test Runner

```text
RegressionTestRunner
```

Runs:

```text
@regression
```

Use Cucumber with TestNG integration.

The agent should select dependency versions that are compatible with the current Cucumber/TestNG integration and avoid mixing incompatible JUnit and TestNG runner configurations.

---

# Maven Requirements

Create a complete `pom.xml`.

Include dependencies for:

* Selenium Java
* Cucumber Java
* Cucumber TestNG integration
* TestNG
* Allure Cucumber adapter
* WebDriver management approach if needed
* Logging framework if implemented

Include Maven plugins necessary for:

* Test execution
* Allure reporting
* Compilation

The project must build successfully with:

```bash
mvn clean test
```

And generate Allure results in the configured results directory.

---

# Allure Reporting

Configure Allure reporting.

The report should include:

* Test name
* Feature
* Scenario
* Steps
* Test status
* Execution duration
* Failure details
* Stack trace
* Screenshots for failed tests

Ensure Allure results are generated after test execution.

Document commands such as:

```bash
mvn clean test
```

and, when Allure CLI is installed:

```bash
allure serve target/allure-results
```

Use the actual configured results directory consistently.

---

# GitHub Actions CI/CD

Create:

```text
.github/workflows/regression.yml
```

The workflow should:

1. Trigger on push.
2. Trigger on pull requests.
3. Allow manual execution using `workflow_dispatch`.
4. Set up Java.
5. Cache Maven dependencies when appropriate.
6. Run Maven tests.
7. Run the browser in headless mode for CI.
8. Generate Allure results.
9. Upload test reports as GitHub Actions artifacts.
10. Upload screenshots or other failure evidence if available.

Example workflow structure:

```yaml
name: Skyscanner Automation Tests

on:
  push:
    branches:
      - main

  pull_request:
    branches:
      - main

  workflow_dispatch:

jobs:

  regression-tests:

    runs-on: ubuntu-latest

    steps:

      - name: Checkout repository
        uses: actions/checkout@v4

      - name: Set up JDK
        uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: "17"

      - name: Cache Maven dependencies
        uses: actions/cache@v4
        with:
          path: ~/.m2/repository
          key: ${{ runner.os }}-maven-${{ hashFiles('**/pom.xml') }}

      - name: Run regression tests
        run: mvn clean test -Dheadless=true

      - name: Upload Allure results
        if: always()
        uses: actions/upload-artifact@v4
        with:
          name: allure-results
          path: target/allure-results
```

Adjust the workflow based on the actual Maven configuration.

---

# Test Execution Support

The framework should support:

## Default execution

```bash
mvn clean test
```

## Smoke tests

```bash
mvn clean test -Dcucumber.filter.tags="@smoke"
```

## Regression tests

```bash
mvn clean test -Dcucumber.filter.tags="@regression"
```

## Headless mode

```bash
mvn clean test -Dheadless=true
```

If system properties are used, ensure the framework actually reads and applies them.

---

# Browser Configuration

Support at least:

```text
Chrome
Firefox
```

The browser should be configurable through:

```properties
browser=chrome
```

Headless execution should also be configurable.

Example:

```properties
headless=true
```

Do not duplicate driver initialization logic across tests.

---

# Reusable Utilities

Create reusable utilities for:

## Driver Management

```text
Driver.java
```

## Configuration

```text
ConfigReader.java
```

## Browser Actions

```text
BrowserUtils.java
```

## Explicit Waits

```text
WaitUtils.java
```

## Screenshots

```text
ScreenshotUtils.java
```

## Logging

```text
LoggerUtils.java
```

Each utility must have a clear responsibility.

Avoid creating unnecessary utility classes.

---

# Error Handling

Implement meaningful error messages.

Example:

```java
throw new RuntimeException(
    "Flight search results were not displayed within the expected timeout."
);
```

Do not silently ignore failures.

Failures should provide enough information for debugging.

---

# Test Data Strategy

Avoid hardcoding all test data directly into Java classes.

Use:

* Feature files
* Configuration files
* Scenario Outline
* Examples
* Environment variables for secrets

Example:

```gherkin
Scenario Outline: Search flights

  When the user enters "<departure>" as the departure location
  And the user enters "<destination>" as the destination location

Examples:

  | departure | destination |
  | Chicago   | New York    |
  | Boston    | Miami       |
```

Future enhancements should allow:

* JSON test data
* Excel test data
* Database test data
* API-driven test data

But do not over-engineer the initial framework.

---

# Dynamic Date Handling

Flight search requires dates that remain valid.

Do not hardcode dates that will eventually expire.

Create reusable utilities to generate future dates.

Example:

```java
LocalDate departureDate =
        LocalDate.now().plusDays(30);

LocalDate returnDate =
        departureDate.plusDays(7);
```

The page object should dynamically interact with the date picker based on the generated date.

---

# Assertions

Keep assertions primarily inside:

* Step definitions
* Dedicated assertion helpers if justified

Examples:

```java
Assert.assertTrue(
    searchResultsPage.areResultsDisplayed(),
    "Expected flight search results to be displayed."
);
```

Do not overload page classes with test assertions.

---

# Logging

Add meaningful logging.

Log important actions such as:

```text
Opening Skyscanner
Entering departure city
Entering destination city
Selecting travel dates
Clicking search
Verifying search results
```

Never log:

* Passwords
* Authentication tokens
* Sensitive credentials

---

# Code Quality Standards

Follow these standards:

* Use meaningful variable names.
* Use meaningful method names.
* Keep methods focused.
* Avoid duplicated code.
* Avoid unnecessary static methods.
* Use constants where appropriate.
* Use explicit waits.
* Avoid `Thread.sleep()` unless absolutely unavoidable and documented.
* Keep locators private.
* Keep page actions public.
* Add comments only where they provide real value.
* Prefer readable code over clever code.

---

# README Requirements

Create a complete `README.md` containing:

## Project Overview

Explain the purpose of the framework.

## Technology Stack

List all technologies.

## Project Structure

Explain the important directories.

## Prerequisites

Include:

```text
Java 17+
Maven
Google Chrome
Allure CLI optional for local report viewing
```

## Installation

```bash
git clone <repository-url>
cd skyscanner-automation-framework
```

## Run Tests

```bash
mvn clean test
```

## Run Smoke Tests

```bash
mvn clean test -Dcucumber.filter.tags="@smoke"
```

## Run Regression Tests

```bash
mvn clean test -Dcucumber.filter.tags="@regression"
```

## Generate Allure Report

```bash
allure serve target/allure-results
```

## CI/CD

Explain the GitHub Actions workflow.

---

# Expected Deliverables

The final output must include a complete working project with:

* `pom.xml`
* Page Object Model classes
* Singleton WebDriver implementation
* Base page
* Configuration reader
* Browser utilities
* Wait utilities
* Screenshot utilities
* Hooks
* Cucumber feature files
* Step definitions
* TestNG runners
* Dynamic date handling
* Login architecture
* Allure configuration
* GitHub Actions workflow
* `.gitignore`
* `README.md`

---

# Implementation Process

Follow this sequence:

## Phase 1: Project Setup

1. Create the Maven project.
2. Configure dependencies.
3. Configure Java version.
4. Create the package structure.

## Phase 2: Core Framework

1. Create `ConfigReader`.
2. Create `Driver` using Singleton Design Pattern.
3. Add browser configuration.
4. Add explicit wait utilities.
5. Create `BasePage`.

## Phase 3: Page Objects

Create page objects for:

```text
HomePage
FlightSearchPage
SearchResultsPage
LoginPage
```

Only create pages that correspond to actual, stable functionality.

## Phase 4: Cucumber

1. Create feature files.
2. Create step definitions.
3. Create hooks.
4. Configure tags.

## Phase 5: TestNG

1. Configure TestNG integration.
2. Create Smoke runner.
3. Create Regression runner.

## Phase 6: Reporting

1. Configure Allure.
2. Attach screenshots for failed scenarios.
3. Verify Allure results generation.

## Phase 7: CI/CD

1. Create GitHub Actions workflow.
2. Configure Java.
3. Configure Maven.
4. Run tests headlessly.
5. Upload Allure artifacts.

## Phase 8: Documentation

Create a complete README.

---

# Important Constraints

1. Do not hardcode credentials in source code.
2. Do not hardcode expired travel dates.
3. Prefer `id` locators when available.
4. Use stable locators before XPath.
5. Avoid absolute XPath.
6. Avoid `Thread.sleep()`.
7. Use explicit waits.
8. Keep step definitions clean.
9. Keep Selenium interactions inside Page Objects or reusable utilities.
10. Do not duplicate WebDriver instances.
11. Ensure browser cleanup after every scenario.
12. Capture screenshots on failures.
13. Make the framework compatible with headless CI execution.
14. Keep secrets out of GitHub.
15. Add meaningful error messages.
16. Make the framework easy to extend.

---

# Final Agent Instructions

Build the framework **file by file**.

For every file you create:

1. Display the file path.
2. Explain its purpose briefly.
3. Provide the complete code.
4. Ensure imports are correct.
5. Ensure dependencies are compatible.
6. Do not leave placeholder methods unless explicitly justified.
7. Do not skip configuration files.
8. Verify consistency between package names, runners, hooks, feature paths, and Maven configuration.

Before finishing:

* Validate the project structure.
* Check for duplicate code.
* Check for dependency conflicts.
* Verify Maven configuration consistency.
* Verify Cucumber/TestNG integration.
* Verify Allure configuration.
* Verify GitHub Actions paths.
* Verify that failure screenshots are attached correctly.
* Verify that secrets are not exposed.
* Provide the final project tree.
* Provide commands to run the project locally.

The final result should be a **professional, scalable Java Selenium Cucumber automation framework for Skyscanner** that can be extended with additional pages, scenarios, browsers, and CI/CD environments.