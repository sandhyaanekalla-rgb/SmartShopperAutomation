# SmartShopper Automation – Selenium POM Framework

A Java-based web UI automation project for testing the [SauceDemo](https://www.saucedemo.com/) application using Selenium WebDriver, TestNG, Maven, and the Page Object Model (POM) design pattern.

The current automated test suite covers login validation, product listing, product sorting, product details, and cart operations.

## Table of Contents

- [Project Overview](#project-overview)
- [Technologies Used](#technologies-used)
- [Framework Design](#framework-design)
- [Project Structure](#project-structure)
- [Automated Test Coverage](#automated-test-coverage)
- [Prerequisites](#prerequisites)
- [Setup Instructions](#setup-instructions)
- [Run the Tests](#run-the-tests)
- [Test Results](#test-results)
- [Current Scope and Notes](#current-scope-and-notes)
- [Future Enhancements](#future-enhancements)

## Project Overview

The objective of this project is to automate important user journeys on SauceDemo and organize the automation code using the Page Object Model.

The framework separates page locators and reusable browser interactions from test scenarios and assertions:

- **Page classes** contain page locators and reusable interaction methods.
- **Test classes** contain test scenarios and TestNG assertions.
- **BaseTest** manages browser setup and teardown.
- **Maven** manages project dependencies and test execution.
- **TestNG** provides test annotations, assertions, and execution support.

This structure helps keep test code organized and makes the framework easier to maintain and extend.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Selenium WebDriver 4.55.0 | Browser automation |
| TestNG 7.12.0 | Test execution and assertions |
| Apache Maven | Dependency and build management |
| Google Chrome | Browser used by the current test setup |
| IntelliJ IDEA | Recommended IDE |

## Framework Design

This project follows the **Page Object Model (POM)** design pattern.

In POM, each application page is represented by a Java class. The class contains the locators and methods required to interact with that page. Test classes use these methods instead of maintaining all page locators and interaction code inside the test methods.

### Execution flow

1. TestNG invokes a test method.
2. `BaseTest` launches Chrome and opens SauceDemo before each test method.
3. The test creates and uses the required page objects.
4. Page-object methods perform browser interactions.
5. TestNG assertions validate the expected behavior.
6. `BaseTest` closes the browser after each test method.

## Project Structure

```text
SmartShopperAutomation_using POM_capstone/
│
├── pom.xml
│
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── com/
│   │       │   └── selenium/
│   │       │       ├── Main.java
│   │       │       └── pages/
│   │       │           ├── LoginPage.java
│   │       │           ├── ProductsPage.java
│   │       │           ├── ProductDetailsPage.java
│   │       │           └── CartPage.java
│   │       │
│   │       └── Pages/
│   │           ├── CheckoutInformationPage.java
│   │           ├── CheckoutOverviewPage.java
│   │           └── OrderCompletePage.java
│   │
│   └── test/
│       └── java/
│           └── tests/
│               ├── BaseTest.java
│               ├── LoginTest.java
│               ├── ProductsTest.java
│               └── ProductDetailsTest.java
│
└── README.md
```

### Main components

| File | Responsibility |
|---|---|
| `BaseTest.java` | Starts Chrome, maximizes the browser, opens SauceDemo, and closes the browser after each test |
| `LoginPage.java` | Provides login form interactions and login error-message verification |
| `ProductsPage.java` | Provides product listing, sorting, product information, and cart operations |
| `ProductDetailsPage.java` | Provides product detail verification and add/remove cart interactions |
| `CartPage.java` | Provides cart item, price, quantity, removal, and navigation methods |
| `CheckoutInformationPage.java` | Contains checkout information form interactions |
| `CheckoutOverviewPage.java` | Contains checkout overview information methods |
| `OrderCompletePage.java` | Placeholder page class for the order completion page |
| `LoginTest.java` | Contains login validation scenarios |
| `ProductsTest.java` | Contains product listing, sorting, and cart scenarios |
| `ProductDetailsTest.java` | Contains product detail and cart scenarios |

## Automated Test Coverage

The current test suite contains **19 test methods** across three TestNG test classes.

### 1. Login tests – `LoginTest.java`

| Test method | Scenario |
|---|---|
| `validLoginTest` | Verifies login with valid credentials |
| `invalidUserTest` | Verifies login with an invalid username |
| `invalidPasswordTest` | Verifies login with an invalid password |
| `emptyUsernameTest` | Verifies login with an empty username |
| `emptyPasswordTest` | Verifies login with an empty password |
| `emptyUsernamePasswordTest` | Verifies login with both fields empty |

### 2. Products tests – `ProductsTest.java`

| Test method | Scenario |
|---|---|
| `verifyProductsTitle` | Verifies that the Products page title is displayed |
| `verifyProductCount` | Verifies that six products are displayed |
| `verifyProductDetails` | Checks the selected product's price and description |
| `verifySortingAtoZ` | Verifies product sorting by name from A to Z |
| `verifySortingLowToHigh` | Verifies product sorting by price from low to high |
| `verifyAddAndRemoveProduct` | Verifies adding and removing a product from the cart |
| `verifyProductDetailsNavigation` | Verifies navigation to a product details page |

### 3. Product details tests – `ProductDetailsTest.java`

| Test method | Scenario |
|---|---|
| `verifyProductName` | Verifies that the expected product is found on the details page |
| `verifyProductDescription` | Verifies that the product description is available |
| `verifyProductPrice` | Verifies that the product price is displayed in the expected format |
| `addProductToCart` | Verifies adding a product to the cart |
| `removeProductFromCart` | Verifies removing a product from the cart |
| `backToProducts` | Verifies navigation back to the Products page |

## Prerequisites

Install the following before running the project:

1. **Java JDK 21**
2. **Apache Maven**
3. **Google Chrome**
4. **IntelliJ IDEA** or another Java IDE

Verify Java:

```bash
java -version
```

Verify Maven:

```bash
mvn -version
```

Make sure Java and Maven are available in your system PATH.

## Setup Instructions

### 1. Clone the repository

```bash
git clone <your-repository-url>
```

Alternatively, download and extract the project ZIP.

### 2. Open the project

Open the project folder in IntelliJ IDEA.

### 3. Configure the JDK

In IntelliJ IDEA:

1. Open **File → Project Structure**.
2. Select **Project**.
3. Set the Project SDK to JDK 21.
4. Set the language level to 21, if required.

### 4. Load Maven dependencies

Open the Maven tool window and select **Reload All Maven Projects**.

Maven will download the dependencies declared in `pom.xml`.

## Run the Tests

### Run the complete test suite

Open a terminal in the project root directory and execute:

```bash
mvn clean test
```

This command:

- Cleans the previous Maven build output.
- Compiles the source and test classes.
- Runs the TestNG tests discovered by Maven Surefire.

### Run an individual test class

Login tests:

```bash
mvn -Dtest=LoginTest test
```

Products tests:

```bash
mvn -Dtest=ProductsTest test
```

Product details tests:

```bash
mvn -Dtest=ProductDetailsTest test
```

You can also run a test class or individual test method from IntelliJ IDEA using its TestNG integration.

## Test Results

Maven Surefire generates test execution result files under:

```text
target/surefire-reports/
```

The directory contains XML and text reports for the executed test classes. These files can be reviewed to identify passed, failed, and skipped tests, along with failure details.

## Current Scope and Notes

- The current browser setup in `BaseTest` uses `ChromeDriver`.
- The test classes currently target the SauceDemo application.
- Checkout page classes are present, but the current test suite does not contain checkout test classes.
- `OrderCompletePage.java` is currently a placeholder.
- The current `pom.xml` includes Selenium and TestNG dependencies. Extent Reports is **not** configured in this project version.
- The source currently uses both `com.selenium.pages` and `Pages` package names, matching the project structure.

## Future Enhancements

Possible improvements for future iterations include:

- Add automated checkout and order-completion test scenarios.
- Add explicit waits where appropriate and reduce reliance on implicit waits.
- Improve page-object encapsulation by using instance-level WebDriver fields consistently.
- Add data-driven testing with TestNG DataProviders.
- Add cross-browser execution.
- Integrate Extent Reports for HTML reporting.
- Capture and attach screenshots when tests fail.
- Add CI execution using Jenkins or GitHub Actions.

---

**Application under test:** [SauceDemo](https://www.saucedemo.com/)  
**Framework:** Selenium WebDriver + TestNG + Maven + Page Object Model
