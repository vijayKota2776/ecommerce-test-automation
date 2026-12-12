# nopCommerce E-commerce Test Automation Framework

A comprehensive software testing and automation project for the [nopCommerce Demo Store](https://demo.nopcommerce.com/), designed to validate critical e-commerce workflows through functional automation, cross-framework testing, performance testing, defect tracking, and Continuous Integration.

## Overview

This project focuses on testing an e-commerce application using industry-standard software testing tools and automation practices.

The framework combines Selenium WebDriver with the Page Object Model (POM) design pattern to automate critical user journeys. Cypress is used for an additional end-to-end test, while Apache JMeter evaluates application performance under different load conditions.

The project also integrates Extent Reports, automated screenshots, logging, defect documentation, a Requirements Traceability Matrix (RTM), and Jenkins CI/CD.

**Target Application:** https://demo.nopcommerce.com/

## Project Objectives

- Automate six critical e-commerce scenarios using Selenium WebDriver.
- Implement a maintainable Page Object Model framework.
- Automate one end-to-end scenario using Cypress.
- Perform three performance testing scenarios using Apache JMeter.
- Generate detailed HTML execution reports using Extent Reports.
- Capture screenshots automatically during test failures.
- Implement structured logging for debugging and execution tracking.
- Document identified defects with reproducible test steps.
- Create a Requirements Traceability Matrix (RTM).
- Integrate automated test execution through Jenkins.

## Technology Stack

| Category | Technology |
|---|---|
| Programming Language | Java |
| Browser Automation | Selenium WebDriver |
| Test Framework | TestNG |
| Design Pattern | Page Object Model (POM) |
| Build Tool | Maven |
| Secondary Automation | Cypress |
| Scripting Language | JavaScript |
| Performance Testing | Apache JMeter |
| Test Reporting | Extent Reports |
| Logging | Log4j2 |
| CI/CD | Jenkins |
| Version Control | Git & GitHub |

## 1. Selenium Automation – Page Object Model

The Selenium framework follows the Page Object Model (POM) design pattern to separate test logic from page-specific elements and interactions.

Each application page is represented by a dedicated Java class containing its locators and reusable methods.

### Automated Test Scenarios

| Test ID | Scenario | Expected Result |
|---|---|---|
| TC-001 | Product Search | Relevant search results are displayed. |
| TC-002 | User Registration | A new customer account is created. |
| TC-003 | User Login | Registered customer logs in successfully. |
| TC-004 | Wishlist Management | Selected product appears in the wishlist. |
| TC-005 | Shopping Cart | Selected product is added to the cart. |
| TC-006 | Checkout Process | Customer successfully completes the order. |

### POM Architecture

- Pages: Page-specific locators and reusable actions.
- Tests: TestNG test cases and assertions.
- Base: Browser initialization and teardown.
- Utilities: Waits, screenshots, configuration and common methods.
- Listeners: Test execution events and failure handling.
- Reports: Extent Reports integration.

## 2. Cypress Automation

One independent end-to-end test is implemented using Cypress and JavaScript.

**Selected Scenario:** Product Search

Test flow:

1. Open the nopCommerce website.
2. Locate the product search field.
3. Enter a product keyword.
4. Submit the search.
5. Verify that relevant search results are displayed.

## 3. Performance Testing – Apache JMeter

Apache JMeter is used to evaluate application responsiveness and stability under different simulated traffic conditions.

### Performance Test Scenarios

| Scenario | Virtual Users | Objective |
|---|---:|---|
| Normal Load | 10 | Evaluate performance under normal traffic. |
| Moderate Load | 50 | Evaluate performance under increased traffic. |
| Stress Test | 100 | Observe system behavior under higher traffic. |

### Performance Metrics

- Average Response Time
- Minimum Response Time
- Maximum Response Time
- Throughput (Requests/Second)
- Error Percentage
- 90th and 95th Percentile Response Time

Note: Load testing should be performed against an authorized, controlled environment. The public demo website should not be subjected to stress testing without permission.

## 4. Extent Reports

Extent Reports provides detailed and interactive HTML test execution reports.

Reports include:

- Total test cases executed.
- Passed and failed test cases.
- Test execution duration.
- Failure descriptions.
- Execution timestamps.
- Screenshots attached to failed tests.

## 5. Screenshots and Logging

### Screenshot Automation

Screenshots are captured automatically when a Selenium test fails.

### Logging

Log4j2 is used to record test execution activities, errors, warnings, and debugging information.

Example:

```text
[INFO] Browser initialized
[INFO] Navigating to nopCommerce
[INFO] Searching for Laptop
[INFO] Search results displayed
[PASS] Product search completed
[ERROR] Checkout validation failed
```

## 6. Defect Reporting

Defects discovered during execution are documented with reproducible steps and supporting evidence.

Each defect report contains:

- Defect ID
- Defect Title
- Description
- Environment
- Steps to Reproduce
- Expected Result
- Actual Result
- Severity
- Priority
- Status
- Supporting Screenshots

Defect records will reflect actual observations from test execution.

## 7. Requirements Traceability Matrix (RTM)

The RTM establishes a relationship between project requirements, test cases, automation tools, and execution results.

| Requirement | Test Case | Testing Tool |
|---|---|---|
| Product Search | TC-001 | Selenium |
| User Registration | TC-002 | Selenium |
| User Login | TC-003 | Selenium |
| Wishlist | TC-004 | Selenium |
| Shopping Cart | TC-005 | Selenium |
| Checkout | TC-006 | Selenium |
| Product Search | CY-001 | Cypress |
| Normal Load | PT-001 | JMeter |
| Moderate Load | PT-002 | JMeter |
| Stress Test | PT-003 | JMeter |

Execution status will be maintained in the project documentation.

## 8. Jenkins CI/CD Integration

Jenkins is used to automate the testing workflow.

### Pipeline Stages

1. **Checkout:** Retrieve the latest source code from GitHub.
2. **Build:** Compile the Selenium Maven project.
3. **Selenium Tests:** Execute TestNG test cases.
4. **Cypress Tests:** Execute the Cypress end-to-end test.
5. **Performance Tests:** Run the configured JMeter test plans in an authorized environment.
6. **Reporting:** Generate and publish test reports.
7. **Artifacts:** Archive screenshots, logs, and execution reports.

A Jenkinsfile will define and manage the automated pipeline.

## Project Structure

```text
nopcommerce-ecommerce-test-automation/
│
├── selenium-automation/
│   ├── src/
│   │   ├── main/java/
│   │   │   ├── pages/
│   │   │   ├── utilities/
│   │   │   ├── config/
│   │   │   └── reports/
│   │   │
│   │   └── test/java/
│   │       ├── base/
│   │       ├── tests/
│   │       └── listeners/
│   │
│   ├── screenshots/
│   ├── logs/
│   ├── reports/
│   ├── testng.xml
│   └── pom.xml
│
├── cypress-automation/
│   ├── cypress/
│   │   ├── e2e/
│   │   ├── fixtures/
│   │   └── support/
│   ├── cypress.config.js
│   └── package.json
│
├── performance-testing/
│   ├── test-plans/
│   └── reports/
│
├── documentation/
│   ├── defect-report.pdf
│   ├── project-report.pdf
│   ├── traceability-matrix.pdf
│   ├── test-plan.pdf
│   └── test-cases.pdf
│
├── screenshots/
├── Jenkinsfile
├── .gitignore
└── README.md
```

## Prerequisites

Install the following tools before executing the project:

- Java JDK (17 or compatible version)
- Apache Maven
- Google Chrome
- Node.js and npm
- Apache JMeter
- Jenkins
- Git

## Execution Instructions

### Selenium Automation

Navigate to the Selenium project:

```bash
cd selenium-automation
```

Execute the test suite:

```bash
mvn clean test
```

### Cypress Automation

Navigate to the Cypress project:

```bash
cd cypress-automation
```

Install dependencies:

```bash
npm install
```

Open Cypress:

```bash
npx cypress open
```

Execute tests in headless mode:

```bash
npx cypress run
```

### JMeter Performance Testing

Execute a test plan in non-GUI mode:

```bash
jmeter -n -t performance-testing/test-plans/normal-load.jmx \
-l performance-testing/reports/normal-load-results.jtl
```

The test plan and output paths should be adjusted according to the execution environment.

## Project Deliverables

| Deliverable | Description |
|---|---|
| Selenium Framework | POM-based Java automation framework |
| Selenium Test Suite | Six critical automated scenarios |
| Cypress Test | One independent end-to-end test |
| JMeter Test Plans | Three performance testing scenarios |
| Extent Reports | HTML execution reports |
| Screenshots | Automated failure evidence |
| Logs | Execution and debugging records |
| Defect Report | Documented and reproducible defects |
| RTM | Requirement-to-test-case mapping |
| Jenkinsfile | CI/CD pipeline configuration |

## Learning Outcomes

This project demonstrates practical understanding of:

- Software Testing Life Cycle (STLC).
- Functional and regression testing.
- Test automation framework design.
- Selenium WebDriver and POM.
- TestNG and Maven.
- JavaScript-based end-to-end testing.
- Performance and load testing.
- Test reporting and debugging.
- Defect lifecycle and traceability.
- Continuous Integration and Continuous Testing.

## Important Notes

- This project targets the publicly available nopCommerce demo application.
- Test data should be generated carefully, especially for registration and login.
- Registration tests should use unique email addresses where required.
- Checkout testing must respect the demo application's available payment and shipping configurations.
- Performance testing should use a controlled environment with authorization.
- Test results and defect reports should represent actual execution observations.

## Disclaimer

This project is developed for educational purposes and software testing practice. nopCommerce is the target application and is not owned or maintained by this project.

---

**Project:** nopCommerce E-commerce Test Automation Framework  
**Focus:** Functional Testing | Automation Testing | Performance Testing | CI/CD  
**Repository:** `nopcommerce-ecommerce-test-automation`