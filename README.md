# Skyscanner Automation Framework

A production-quality, scalable, maintainable, and reusable Selenium automation framework for testing the Skyscanner website.

## Project Overview

This framework automates UI testing for [Skyscanner](https://www.skyscanner.com) using industry-standard tools and design patterns. It is designed to be modular, configurable, CI/CD ready, and easy to extend with additional pages, scenarios, browsers, and environments.

## Technology Stack

| Category             | Technology               |
| -------------------- | ------------------------ |
| Programming Language | Java 17                  |
| UI Automation        | Selenium WebDriver       |
| BDD Framework        | Cucumber                 |
| Test Framework       | TestNG                   |
| Build Tool           | Maven                    |
| Reporting            | Allure Report            |
| CI/CD                | GitHub Actions           |
| Design Pattern       | Page Object Model        |
| Driver Management    | Singleton Design Pattern |
| Test Lifecycle       | Cucumber Hooks           |
| Logging              | Log4j2                   |

## Project Structure

```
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
│   │               ├── pages
│   │               │   ├── BasePage.java
│   │               │   ├── HomePage.java
│   │               │   ├── FlightSearchPage.java
│   │               │   ├── SearchResultsPage.java
│   │               │   └── LoginPage.java
│   │               └── utils
│   │                   ├── Driver.java
│   │                   ├── ConfigReader.java
│   │                   ├── BrowserUtils.java
│   │                   ├── WaitUtils.java
│   │                   ├── ScreenshotUtils.java
│   │                   └── LoggerUtils.java
│   │
│   └── test
│       ├── java
│       │   └── com
│       │       └── skyscanner
│       │           ├── step_definitions
│       │           │   ├── Hooks.java
│       │           │   ├── HomeStepDefinitions.java
│       │           │   ├── FlightSearchStepDefinitions.java
│       │           │   └── LoginStepDefinitions.java
│       │           └── runners
│       │               ├── SmokeTestRunner.java
│       │               └── RegressionTestRunner.java
│       └── resources
│           ├── features
│           │   ├── flight_search.feature
│           │   └── login.feature
│           ├── config.properties
│           ├── log4j2.xml
│           ├── allure.properties
│           ├── testng.xml
│           └── testng-smoke.xml
│
├── pom.xml
├── README.md
└── .gitignore
```

### Key Directories

- **`src/main/java/com/skyscanner/pages`** - Page Object Model classes representing application pages
- **`src/main/java/com/skyscanner/utils`** - Reusable utilities (driver, config, waits, screenshots, logging)
- **`src/test/java/com/skyscanner/step_definitions`** - Cucumber step definitions and hooks
- **`src/test/java/com/skyscanner/runners`** - TestNG runner classes
- **`src/test/resources/features`** - Gherkin feature files
- **`.github/workflows`** - GitHub Actions CI/CD configuration

## Prerequisites

- **Java 17+**
- **Maven 3.8+**
- **Google Chrome** (or Firefox)
- **Allure CLI** (optional, for local report viewing)

## Installation

```bash
git clone <repository-url>
cd skyscanner-automation-framework
```

## Configuration

Configuration is managed through `src/test/resources/config.properties`:

```properties
url=https://www.skyscanner.com
browser=chrome
headless=false
timeout=15
implicit.wait=0
```

System properties override file values. For example:

```bash
mvn clean test -Dbrowser=firefox -Dheadless=true
```

## Run Tests

### Default (Regression)

```bash
mvn clean test
```

### Smoke Tests

```bash
mvn clean test -Dsuite=testng-smoke.xml
```

### Regression Tests

```bash
mvn clean test -Dsuite=testng.xml
```

### Headless Mode

```bash
mvn clean test -Dheadless=true
```

### Specific Browser

```bash
mvn clean test -Dbrowser=firefox
```

## Generate Allure Report

After running tests, Allure results are generated in `target/allure-results`.

To view the report locally (requires Allure CLI):

```bash
allure serve target/allure-results
```

Or using the Maven plugin:

```bash
mvn allure:serve
```

## Login Credentials

Login tests read credentials from environment variables to avoid hardcoding secrets:

```bash
export SKYSCANNER_USERNAME="your-email@example.com"
export SKYSCANNER_PASSWORD="your-password"
```

**Note:** Skyscanner's login functionality may be region-specific, protected, or unsuitable for stable automation. The framework is designed so authentication tests can be enabled later without redesigning the architecture.

## CI/CD

The GitHub Actions workflow (`.github/workflows/regression.yml`) automatically:

1. Triggers on push to `main`
2. Triggers on pull requests to `main`
3. Supports manual execution via `workflow_dispatch`
4. Sets up JDK 17
5. Caches Maven dependencies
6. Runs regression tests in headless mode
7. Uploads Allure results as artifacts
8. Uploads Cucumber reports as artifacts
9. Uploads failure screenshots when tests fail

## Design Patterns

### Page Object Model (POM)

Each page class represents one logical application page, containing locators and page-specific actions. Assertions are kept in step definitions, not page classes.

### Singleton WebDriver

The `Driver` class uses the Singleton Design Pattern with `ThreadLocal` to ensure one WebDriver instance per test execution context, supporting parallel execution.

### Explicit Waits

All synchronization is centralized in `WaitUtils` and `BasePage` using explicit waits. `Thread.sleep()` is avoided.

## Extending the Framework

### Adding a New Page

1. Create a new page class extending `BasePage`
2. Add private locators and public action methods
3. Use the page in step definitions

### Adding a New Scenario

1. Add a Gherkin scenario to an existing feature file or create a new one
2. Add corresponding step definitions
3. Tag the scenario with `@smoke` and/or `@regression`

### Adding a New Browser

1. Update the `Driver` class to support the new browser
2. Configure via `browser` property in `config.properties` or `-Dbrowser=<name>`

## License

This project is for educational and testing purposes only.