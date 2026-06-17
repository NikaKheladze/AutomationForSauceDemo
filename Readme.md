# SauceDemo QA Automation Framework

> **Production-quality BDD UI automation** for [saucedemo.com](https://www.saucedemo.com)  
> Built with **Java 11 · Selenide · Cucumber 7 · TestNG · Allure Reports · Maven**

---

## 📐 Architecture

```
saucedemo-qa/
├── src/test/
│   ├── java/com/saucedemo/
│   │   ├── config/
│   │   │   ├── ConfigManager.java       # Owner-based config reader
│   │   │   └── DriverManager.java       # Selenide/WebDriver lifecycle
│   │   ├── pages/
│   │   │   ├── BasePage.java            # Shared helpers & assertions
│   │   │   ├── LoginPage.java           # Login screen POM
│   │   │   ├── InventoryPage.java       # Products listing POM
│   │   │   ├── CartPage.java            # Shopping cart POM
│   │   │   └── CheckoutPage.java        # All 3 checkout steps POM
│   │   ├── steps/
│   │   │   ├── LoginSteps.java          # Login step definitions
│   │   │   ├── CartSteps.java           # Cart step definitions
│   │   │   └── CheckoutSteps.java       # Checkout step definitions
│   │   ├── runner/
│   │   │   └── TestRunner.java          # TestNG + Cucumber runner
│   │   └── utils/
│   │       ├── Hooks.java               # Before/After + screenshot hooks
│   │       └── ScenarioContext.java     # Cross-step data sharing
│   └── resources/
│       ├── features/
│       │   ├── login.feature            # Login scenarios
│       │   ├── add_to_cart.feature      # Cart scenarios
│       │   └── checkout.feature         # Full checkout E2E
│       ├── config.properties            # Test configuration
│       └── allure.properties            # Allure output path
├── pom.xml                              # Maven build + all dependencies
├── testng.xml                           # TestNG suite definition
└── README.md
```

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 11 |
| Browser automation | Selenide 6.x (wraps Selenium 4) |
| BDD | Cucumber 7 (Gherkin) |
| Test runner | TestNG 7 |
| Build tool | Maven 3.8+ |
| Reporting | Allure 2.x |
| Config | Owner 1.0 |
| DI (steps) | Cucumber PicoContainer |

---

## ✅ Test Coverage

| Feature | Tag | Scenarios |
|---|---|---|
| Valid login | `@valid-login` | Standard user successful login |
| Invalid login | `@invalid-login` | Locked user, wrong credentials, empty fields |
| Add to cart | `@add-product` | Single item, multiple items, cart verification |
| Full checkout E2E | `@e2e` | End-to-end order placement |
| Checkout validation | `@checkout-validation` | Missing first/last name, postal code |
| Order summary | `@checkout-summary` | Total amount display |

---

## ⚙️ Prerequisites

| Requirement | Version |
|---|---|
| Java JDK | 11 or higher |
| Maven | 3.8+ |
| Google Chrome | Latest stable |
| ChromeDriver | Auto-managed by Selenide |
| Allure CLI (optional) | 2.x (for HTML report) |

> **Selenide auto-downloads the correct ChromeDriver** — no manual driver setup needed.

---

## 🚀 Running the Tests

### 1. Clone the Repository

```bash
git clone <your-repo-url>
cd saucedemo-qa
```

### 2. Run All Tests

```bash
mvn clean test
```

### 3. Run by Tag

```bash
# Smoke tests only
mvn clean test -Dcucumber.filter.tags="@smoke"

# Full E2E checkout
mvn clean test -Dcucumber.filter.tags="@e2e"

# Login scenarios only
mvn clean test -Dcucumber.filter.tags="@login"

# All regression tests
mvn clean test -Dcucumber.filter.tags="@regression"

# Combined tags
mvn clean test -Dcucumber.filter.tags="@smoke and @cart"
```

### 4. Run Headless (CI/CD)

```bash
mvn clean test -Dheadless=true
```

### 5. Override Config via CLI

```bash
# Change browser
mvn clean test -Dbrowser=firefox

# Change base URL
mvn clean test -Dbase.url=https://staging.saucedemo.com
```

---

## 📊 Allure Report

### Generate & Open Report

```bash
# Run tests first
mvn clean test

# Serve the Allure report (auto-opens in browser)
mvn allure:serve

# Or generate static HTML
mvn allure:report
# Report appears at: target/site/allure-maven-plugin/index.html
```

### Install Allure CLI (One-time)

```bash
# macOS
brew install allure

# Windows (Scoop)
scoop install allure

# Linux
sudo apt-get install allure
```

### Open Report via CLI

```bash
allure serve target/allure-results
```

---

## 🔧 Configuration

Edit `src/test/resources/config.properties` to customise the run:

```properties
# Target site
base.url=https://www.saucedemo.com

# Credentials
valid.username=standard_user
valid.password=secret_sauce

# Browser: chrome | firefox | edge
browser=chrome

# Run headless (true for CI)
headless=false

# Timeouts in seconds
explicit.wait=15
page.load.timeout=30
```

All properties can be overridden at runtime with `-Dproperty.name=value`.

---

## 📁 Reports Location

| Report | Path |
|---|---|
| Allure raw results | `target/allure-results/` |
| Allure HTML report | `target/site/allure-maven-plugin/index.html` |
| Cucumber HTML | `target/cucumber-reports/cucumber-report.html` |
| Cucumber JSON | `target/cucumber-reports/cucumber-report.json` |
| Selenide screenshots | `target/selenide-reports/` |
| Rerun failed tests | `target/cucumber-reports/rerun.txt` |

---

## 🔁 Rerunning Failed Tests

```bash
# Run only scenarios that failed in the last run
mvn test -Dcucumber.features="@target/cucumber-reports/rerun.txt"
```

---

## 🏗️ Design Decisions

### Page Object Model (POM)
Each screen has a dedicated page class. Locators are **declared once** as private fields and never duplicated. All page actions return `this` (fluent API) or the next page for natural chaining:

[//]: # (```java)

[//]: # (new LoginPage&#40;&#41;)

[//]: # (    .open&#40;&#41;)

[//]: # (    .enterUsername&#40;"standard_user"&#41;)

[//]: # (    .enterPassword&#40;"secret_sauce"&#41;)

[//]: # (    .clickLogin&#40;&#41;           // → returns InventoryPage)

[//]: # (    .assertPageLoaded&#40;&#41;;)

[//]: # (```)

### Locator Strategy
Priority order: `data-test` attributes → `id` → CSS class — no XPath.  
This mirrors the [Testing Library](https://testing-library.com/docs/queries/about) recommendation and makes selectors resilient to DOM restructuring.

### Dependency Injection (PicoContainer)
Step definition classes receive `ScenarioContext` via constructor injection. This avoids static state while allowing data to flow between step classes in the same scenario.

### Allure Integration
Screenshots are automatically attached on **step failure** and **scenario failure** via Cucumber `@AfterStep` / `@After` hooks. Steps are annotated with `@Step` for rich Allure report navigation.

---

## 🤝 Contributing

1. Create a feature branch: `git checkout -b feature/new-scenario`
2. Add Gherkin scenarios in `src/test/resources/features/`
3. Implement step definitions in `src/test/java/com/saucedemo/steps/`
4. Add page methods in `src/test/java/com/saucedemo/pages/`
5. Run `mvn clean test` and verify Allure report
6. Open a pull request

---

## 📜 License

MIT — free to use and modify.