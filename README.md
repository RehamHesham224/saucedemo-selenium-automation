# SauceDemo UI Test Automation

End-to-end UI test automation for [SauceDemo](https://www.saucedemo.com/), a demo e-commerce site built for automation practice, using **Selenium WebDriver**, **Java**, **TestNG**, and the **Page Object Model**.

**17 automated test runs** cover login, product sorting, the cart, and the full checkout flow, including data-driven negative tests and order-total calculations.

## Tech stack

| Tool | Purpose |
|---|---|
| Java 21 | Language |
| Selenium WebDriver 4 | Drives a real Chrome browser |
| TestNG | Test runner, assertions, data providers, suite file |
| Maven (wrapper included) | Dependencies and running tests, no install needed |
| GitHub Actions | Runs the suite headless on every push |

## Test coverage

| ID | Area | Scenario | Type |
|---|---|---|---|
| TC-01 | Login | Valid user logs in and lands on Products | Positive |
| TC-02..05 | Login | Locked-out user, wrong password, empty username, empty password show the correct error | Negative, data-driven |
| TC-06 | Login | User can log out | Positive |
| TC-07 | Products | Sort by price, low to high | Functional |
| TC-08 | Products | Sort by price, high to low | Functional |
| TC-09 | Products | Sort by name, Z to A | Functional |
| TC-10 | Cart | Adding items updates the cart badge and button text | Functional |
| TC-11 | Cart | Removing an item decreases the cart badge | Functional |
| TC-12 | Cart | Cart page lists exactly the added items | Functional |
| TC-13 | Checkout | Full purchase, end to end | E2E |
| TC-14..16 | Checkout | Missing first name, last name, or postal code is blocked | Negative, data-driven |
| TC-17 | Checkout | Item total = sum of prices; total = item total + tax | Calculation |

## How to run

Requirements: **Java 17+** and **Google Chrome**. Maven and ChromeDriver are downloaded automatically.

```bash
# Windows (PowerShell): note the .\ at the start
.\mvnw.cmd test                      # watch Chrome run the tests
.\mvnw.cmd test -Dheadless=true      # run without opening a window

# macOS / Linux
./mvnw test
./mvnw test -Dheadless=true
```

Run one class or one test:

```powershell
.\mvnw.cmd test -Dtest=CheckoutTests
.\mvnw.cmd test -Dtest=LoginTests#userCanLogOut
```

Results: `target/surefire-reports/index.html`. Screenshots of failed tests: `target/screenshots/`.

## Project structure

```
src/test/java/qa/saucedemo/
├── base/BaseTest.java          Opens Chrome before each test, closes it after, screenshots failures
├── pages/                      Page Object Model: one class per screen
│   ├── BasePage.java           Shared helpers with explicit waits
│   ├── LoginPage.java
│   ├── InventoryPage.java
│   ├── CartPage.java
│   ├── CheckoutInfoPage.java
│   ├── CheckoutOverviewPage.java
│   └── CheckoutCompletePage.java
├── tests/                      Test classes: what to check, not how to click
└── utils/                      Test data and screenshot helper
testng.xml                      Suite: which test classes run
```

## Design decisions

- **Page Object Model**: locators live only in page classes. If the UI changes, one page class changes and no test does.
- **Explicit waits only**: no `Thread.sleep`. Every action waits for its element to be ready, and every page object waits for its own URL before it is used. This fixed a real `StaleElementReferenceException` race found while building the suite.
- **Independent tests**: each test gets a fresh browser, so tests can run in any order.
- **Data-driven negatives**: TestNG `@DataProvider` runs one test method against many input rows.
- **Money as `BigDecimal`**: avoids floating-point rounding errors when checking order totals.
- **`data-test` attributes** as locators: stable hooks the site provides for testing, unlike CSS classes that change with styling.

## Author

Reham Hesham — QA Engineer / Software Tester · [LinkedIn](https://linkedin.com/in/reham--hesham) · [Testing portfolio](https://app.notion.com/p/Testing-Projects-2ef5c61c59818036ae6ff5625aa4b1fd)
