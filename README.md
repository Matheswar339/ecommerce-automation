# E-Commerce Automation Testing Project

## Project Overview

This project demonstrates automated functional and regression testing of the SauceDemo e-commerce web application using Selenium WebDriver, Java, TestNG, Maven, and GitHub Actions.

The project includes Page Object Model (POM), positive and negative testing, automated test execution, and Continuous Integration (CI).

## Application Under Test

https://www.saucedemo.com/

## Tools and Technologies

- Java 17
- Selenium WebDriver
- TestNG
- Maven
- Eclipse IDE
- Page Object Model (POM)
- WebDriverManager
- Git and GitHub
- GitHub Actions (CI)
- TestNG HTML Reports

## Test Scenarios

| Test ID | Test Scenario | Status |
|---------|---------------|--------|
| TC001 | Valid Login | Passed |
| TC002 | Invalid Login | Passed |
| TC003 | Add Product to Cart | Passed |
| TC004 | Remove Product from Cart | Passed |
| TC005 | Checkout Functionality | Passed |
| TC006 | Complete Order | Passed |

## Framework Features

- Page Object Model (POM)
- Reusable page methods
- Positive and negative testing
- Automated functional testing
- TestNG assertions
- Explicit waits
- Stale element exception handling
- Maven dependency management
- Automated test reporting
- Continuous Integration using GitHub Actions

## Project Structure

    ecommerce-automation/
    ├── .github/
    │   └── workflows/
    ├── src/test/java/com/matheswar/
    │   ├── pages/
    │   └── tests/
    │       ├── LoginTest.java
    │       ├── NegativeLoginTest.java
    │       ├── AddToCartTest.java
    │       ├── RemoveFromCartTest.java
    │       ├── CheckoutTest.java
    │       └── CheckoutCompleteTest.java
    ├── pom.xml
    └── README.md

## Continuous Integration (CI)

GitHub Actions is integrated to automate test execution when code changes are pushed to the repository.

### CI Workflow

1. Checkout source code
2. Set up Java 17
3. Install virtual display
4. Execute Selenium TestNG tests using Maven
5. Generate test execution reports
6. Upload reports as GitHub Actions artifacts

## Test Execution Results

Verified CI execution: January 1, 2027

| Metric | Result |
|--------|--------|
| Total Tests | 6 |
| Passed | 6 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Pass Rate | 100% |
| Build Status | SUCCESS |

## Test Reports

TestNG HTML reports are automatically generated and uploaded as artifacts after CI execution.

To view the reports:

1. Open the GitHub Actions tab.
2. Select a successful workflow run.
3. Download the Selenium-TestNG-Reports artifact.
4. Extract the downloaded ZIP file.
5. Open index.html in a browser.

## How to Run Locally

Prerequisites:

- Java 17
- Maven
- Google Chrome
- Git

Clone the repository:

    git clone https://github.com/Matheswar339/ecommerce-automation.git

Navigate to the project directory:

    cd ecommerce-automation

Execute the automated tests:

    mvn clean test

## Project Objective

To demonstrate practical software testing skills in Selenium automation, Java programming, framework design, test execution, debugging, Continuous Integration, and automated test reporting.

## Project Scope

This project focuses on automated testing and Continuous Integration. Application deployment (CD) is outside the scope because SauceDemo is a third-party demo application.

## Author

Matheswar R

Software Testing and QA Automation Portfolio Project

