# playwright-cucumber-liverpool

End-to-end UI test suite for the Liverpool MX storefront (`https://www.liverpool.com.mx/tienda/home`), built with **Playwright for Java**, **Cucumber (JUnit 4)**, and the **Page Object Model**.

## Stack

| Layer            | Tool                                       |
| ---------------- | ------------------------------------------ |
| Language         | Java 21                                    |
| Build            | Maven (wrapper included: `./mvnw`)         |
| Browser driver   | Playwright 1.49.0 (Chromium)               |
| BDD framework    | Cucumber 7.20.1 (JUnit 4 runner)           |
| Locator storage  | JSON files loaded via Jackson              |

## Project layout

```
src/test/java/
├── features/                 # Gherkin .feature files
├── runner/TestRunner.java    # JUnit/Cucumber entry point
├── stepsdefinitions/         # Glue between Gherkin and page objects
├── pages/                    # Page Object Model classes
└── utility/
    ├── BrowserDriver.java    # Playwright bootstrap + config loading
    ├── Hooks.java            # @Before/@After lifecycle + screenshot on failure
    ├── Helper.java           # Thin wrapper around Playwright Locator/assertions
    └── JsonLocatorStore.java # Resolves "Block.Key" to a CSS/Playwright selector

src/test/resources/
├── config/configurations.properties   # baseUrl, timeouts, headless flag
└── locatorsDefinition/HomePage.json   # Selectors per page block
```

## How it works

1. `Hooks.setUp()` builds a `BrowserDriver`, which launches Chromium and navigates to `baseUrl`.
2. Each step delegates to a page object (e.g. `HomePage.searchProduct(...)`).
3. The page object asks `Helper` for a `Locator` by `(block, key)`; `Helper` resolves the selector through `JsonLocatorStore` against `HomePage.json` — so selectors live in JSON, not Java.
4. On scenario failure, `Hooks.tearDown()` attaches a screenshot to the Cucumber report.

This keeps step definitions thin, page objects readable, and selectors editable without recompiling Java.

## Configuration

Edit `src/test/resources/config/configurations.properties`:

```properties
baseUrl=https://www.liverpool.com.mx/tienda/home
headless=false
slowMo=0
timeout=30000              # Max time per action (click/fill/expect)
navigationTimeout=60000    # Max time for page.navigate(...)
```

## Running the tests

Install the Playwright browsers once:

```bash
./mvnw exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"
```

Then run the suite:

```bash
./mvnw test
```

Reports land in:

- `target/cucumber-html-report.html` — human-readable run report
- `cucumber.json` — machine-readable report (for CI dashboards, etc.)

## Adding a new test

1. **Locators** — add a new block (or new keys) to `src/test/resources/locatorsDefinition/<Page>.json`.
2. **Page object** — create/extend a class under `src/test/java/pages/` that uses `Helper` against those keys.
3. **Steps** — add Gherkin steps under `stepsdefinitions/` using `io.cucumber.java.en.*` annotations and call the page object.
4. **Feature** — write the scenario in `src/test/java/features/`.

## Notes

- The browser context locale is fixed to `es-MX` because the target site renders Spanish UI text — some locators (e.g. `aria-label='Buscar'`) depend on that.
- The cookie banner doesn't always appear; `HomePage.acceptCookiesIfPresent()` swallows the timeout when it's absent.
