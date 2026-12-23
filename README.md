# Selenium Automation Framework

[![Tests](https://github.com/Harsha-Vardhan-69/selenium-automation-framework/actions/workflows/tests.yml/badge.svg?branch=main)](https://github.com/Harsha-Vardhan-69/selenium-automation-framework/actions/workflows/tests.yml)

A browser test automation framework in Java, built with Selenium, TestNG, Maven and ExtentReports. The sample tests cover sign-in, cart, checkout and error handling on [saucedemo.com](https://www.saucedemo.com), a public practice shop.

![HTML report showing the checkout test with its screenshots and steps](docs/images/report-tests.png)

## Features

- **Page objects** keep locators and page steps out of the tests
- **Data-driven tests** read their cases from CSV and Excel files
- **HTML reports** show every step, with screenshots, page source and stack traces for failures
- **Chrome, Firefox and Edge** run headless by default, with drivers set up automatically
- **Parallel runs** open up to three browsers at once
- **Environment profiles** switch settings with one option, and environment variables keep passwords out of the code
- **GitHub Actions** runs the tests on every push: Chrome and Firefox on Linux, and Edge on Windows

## Quick start

You need Java 21 or later, Maven 3.6 or later, and Chrome, Firefox or Edge.

```sh
git clone https://github.com/Harsha-Vardhan-69/selenium-automation-framework.git
cd selenium-automation-framework
mvn test
```

Then open `Reports/Run_<timestamp>/Extent Reports/extent-report.html` in your browser.

## What the tests cover

| Test | Checks | Data |
|---|---|---|
| `TC00_LoginSmokeTest` | The login page loads | None |
| `TC01_FrameworkBasicTest` | Signing in opens the shop | Config |
| `TC02_ProductCartJourneyTest` | Product details, and adding two products to the cart | CSV |
| `TC03_CheckoutTest` | A full order, including the total and confirmation | Excel |
| `TC04_LoginErrorsTest` | Errors for a wrong password, a locked-out user and missing login details | CSV |
| `TC05_CheckoutErrorsTest` | Errors for missing customer details | CSV |

Unit tests for the settings and the CSV and Excel readers run first, so simple mistakes fail before a browser opens.

## Running tests

| Goal | Command |
|---|---|
| Run everything | `mvn test` |
| Run only the unit tests, without a browser | `mvn process-test-classes` |
| Watch the browser | `mvn test -Dheadless=false` |
| Use another browser | `mvn test -Dbrowser=firefox` or `mvn test -Dbrowser=edge` |
| Run one test at a time | `mvn test -DthreadCount=1` |
| Run one group | `mvn test -Dgroups=smoke` |
| Use another environment | `mvn test -Denv=prod` |
| Run another suite file | `mvn test -DsuiteXmlFile=path/to/suite.xml` |

Test classes run in parallel, and the cases inside one class run in order. The groups are `smoke`, `login`, `website`, `regression` and `negative`.

## Configuration

Settings are in `src/test/resources/`. `config.properties` holds the defaults, and `config.<env>.properties` overrides them for one environment. The default environment is `uat`.

You can override any setting for one run, in this order of priority:

1. A Maven option, such as `-Dbrowser=edge`
2. An environment variable in capitals, with dots as underscores, such as `LOGIN_PASSWORD` for `login.password`
3. The environment's config file
4. `config.properties`

The checked-in login is the public demo account for saucedemo.com. For a private site, set `LOGIN_USERNAME` and `LOGIN_PASSWORD` as environment variables instead.

If a browser driver can't be downloaded, the framework looks for one in a local `drivers/` folder.

## Reports

Each run gets its own folder, `Reports/Run_<timestamp>/`:

| Folder | Contents |
|---|---|
| `Extent Reports/` | The HTML report, which also works offline |
| `Screenshots/` | Screenshots, grouped by test |
| `Sources/` | Page source from failures |
| `Logs/` | The framework log, and stack traces from failures |

GitHub Actions saves the same folder for each browser, such as `test-report-chrome`.

![Report dashboard showing 11 tests passed and none failed](docs/images/report-dashboard.png)

## Project structure

```text
├── .github/                   # Workflow, and Copilot agents, prompts and skills
├── docs/images/               # README images
├── src/main/java/com/framework/
│   ├── config/                # Loads settings
│   ├── data/                  # CSV and Excel readers, and data providers
│   ├── driver/                # Starts and stops the browser
│   ├── listeners/             # Reports test results and failures
│   ├── reports/               # HTML report and run folders
│   └── utils/                 # Browser actions, waits and screenshots
└── src/test/
    ├── java/com/framework/
    │   ├── config/, data/     # Unit tests
    │   ├── pageLocators/      # Page objects
    │   └── tests/             # Browser tests
    └── resources/             # Settings, test data and suite files
```

## Adding tests

1. Add or extend a page object in `pageLocators/`.
2. Add a test class in `tests/` that extends `BaseTest`.
3. List the class in `src/test/resources/testng.xml`.

To run a test once per CSV row, use the `csv-provider` data provider and name the file after the test method, such as `testdata/loginShowsError.csv`. Add a `case` column to show each row's name in the report.

See `CONTRIBUTING.md` for the full guidelines, and `.github/workflow/agent-user-guide.md` for the Copilot agents and prompts.

## License

Released under the MIT License. See `LICENSE`.
