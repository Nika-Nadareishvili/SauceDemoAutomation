# SauceDemo Selenium Automation Project

This project automates the checkout flow on [SauceDemo](https://www.saucedemo.com/) using Selenium WebDriver, Java, and TestNG. It implements the Page Object Model (POM) and supports parallel execution on Chrome and Firefox.

## Prerequisites

- JDK 17 or higher
- Maven
- Chrome and Firefox browsers installed
- [Allure Commandline](https://allurereport.org/docs/install/) (for report generation)

## Project Structure

- `src/main/java/pages`: Contains Page Object classes for various pages.
- `src/test/java/tests`: Contains test classes and base setup.
- `testng.xml`: Configuration for parallel test execution.
- `pom.xml`: Project dependencies and plugins (Selenium, TestNG, WebDriverManager, Allure).

## Features

- **UC-1**: Checkout flow for a single item ("Sauce Labs Backpack").
- **UC-2**: Checkout flow for multiple items with subtotal price validation.
- **Parallel Execution**: Tests run simultaneously in Chrome and Firefox.
- **POM Pattern**: Modular and maintainable object-oriented structure.
- **Allure Reporting**: High-quality visual reports with test details and severity levels.

## How to Run Tests

### Running all tests via Maven:
```bash
mvn clean test
```
This will execute the tests in parallel using the configuration in `testng.xml`.

### Generating Allure Reports:

1. After running the tests, generate the report:
```bash
allure generate target/allure-results --clean -o target/allure-report
```

2. View the report:
```bash
allure open target/allure-report
```
Alternatively, for a local preview:
```bash
allure serve target/allure-results
```

## Technical Details

- **Locators**: Mix of CSS Selectors and XPath for precise element identification.
- **WebDriver Management**: Automated by `WebDriverManager`.
- **Parallelism**: Managed via TestNG `parallel="tests"` and `ThreadLocal<WebDriver>`.
