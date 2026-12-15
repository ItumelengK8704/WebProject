# Ndosi Web Automation Framework

## Project Overview

This project is a web automation testing framework developed to test the Ndosi Automation website. It uses Selenium WebDriver, Java and Cucumber BDD to automate user registration, login and user management.

The framework follows the Page Object Model (POM) and Behaviour-Driven Development (BDD) approaches to keep automated tests readable, reusable and easy to maintain.

## Project Objectives

- Automate the end-to-end user registration and administration process.
- Reduce repetitive manual testing and support regression testing.
- Generate dynamic test data for new user registrations.
- Provide clear test execution reports and failure screenshots.
- Support automated test execution through GitHub Actions.

## Tools and Technologies

| Tool | Purpose |
| --- | --- |
| Java 21 | Programming language and project target version |
| Selenium WebDriver | Browser automation |
| Cucumber BDD | Readable test scenarios written in Gherkin |
| JUnit 5 | Test execution |
| Maven | Dependency management and build execution |
| Java Faker | Dynamic test data generation |
| Extent Reports | HTML test reporting |
| GitHub Actions | Continuous integration and automated test execution |
| IntelliJ IDEA | Development environment |

## Framework Structure

The framework separates test scenarios, browser interactions, test data and configuration into dedicated components.

| Package / File | Responsibility |
| --- | --- |
| `Pages` | Page objects, element locators and reusable browser actions |
| `Steps` | Step definitions, browser setup and test lifecycle hooks |
| `Runner` | Cucumber test execution configuration |
| `TestData` | Generation of user registration details |
| `Utils` | Browser initialisation and configuration reading |
| `Features` | Test scenarios written in Gherkin |
| `config.properties` | Application URL and test configuration |
| `extent.properties` | Extent Reports configuration |
| `.github/workflows/automation.yml` | GitHub Actions automation pipeline |
| `pom.xml` | Maven dependencies and build configuration |

### Project Directory

```text
WebProject/
├── src/test/
│   ├── java/
│   │   ├── Pages/
│   │   ├── Runner/
│   │   ├── Steps/
│   │   ├── TestData/
│   │   └── Utils/
│   └── resources/
│       ├── Features/
│       ├── config.properties
│       └── extent.properties
├── .github/workflows/automation.yml
├── pom.xml
└── README.md
```

### How the Framework Works

`TestRunner` → Feature files → Step definitions → Page objects → Selenium WebDriver

The runner starts Cucumber, which matches Gherkin steps to Java step definitions. These call page objects to interact with the website. `BasePage` provides shared browser actions, while `Hooks` manages browser setup, cleanup and failure screenshots.

## Automated Test Scenario

The framework automates an end-to-end user registration and administration workflow:

1. Navigate to the Ndosi Automation website.
2. Register a new user using dynamically generated test data.
3. Select the required registration group and create the account.
4. Log in as an existing administrator.
5. Navigate to the Admin Panel and search for the newly registered user.
6. Activate the user and assign the Admin role.
7. Return to the website and log out.
8. Log in using the newly registered user's credentials and verify successful login.

This scenario covers registration, authentication and user management within a single business workflow.

## Framework Features

- **Page Object Model:** Keeps page elements and browser actions separate from test scenarios.
- **Reusable methods:** Common actions such as clicking, entering text and selecting dropdown options are shared across pages.
- **BDD scenarios:** Gherkin feature files describe test steps in a readable format.
- **Explicit waits:** Help synchronise browser actions with page elements.
- **Browser management:** Supports local execution and headless Chrome execution in GitHub Actions.
- **Failure screenshots:** Assist with investigating failed test scenarios.

## Test Data Management

Java Faker is used to generate registration details, including first names, last names and email addresses. Generated credentials are retained during the scenario so that the same user can be located, activated and used for the final login.

Administrator credentials and application settings are managed separately through configuration. Actual passwords should not be committed to source control.

## Getting Started

### Prerequisites

- Java JDK 21
- Apache Maven
- Google Chrome
- IntelliJ IDEA (recommended)
- Valid administrator credentials for the test application

### Project Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/ItumelengK8704/WebProject.git
   cd WebProject
   ```

   Open the project in IntelliJ IDEA as a Maven project.
2. Allow Maven to download the required dependencies.
3. Configure the application URL, registration group and administrator credentials locally in `config.properties`.
4. Ensure the test application is accessible before executing the tests.

### Configuration

Open `src/test/resources/config.properties` and review the existing settings:

| Setting | Purpose |
| --- | --- |
| Application URL | Address of the Ndosi test website |
| Browser | Browser used for test execution |
| Registration group | Group assigned to newly registered users (`Do Not Use (2026)`) |
| `adminUsername` | Existing test administrator login |
| `adminPassword` | Existing test administrator password |

Use the property names already defined in the project. Obtain authorised test credentials from the project owner and keep them local. Do not commit credentials or include them in reports shared outside the team.

### Running the Tests

Run the `TestRunner` class directly from IntelliJ IDEA or execute the following command from the project root:

```bash
mvn clean test -Dtest=TestRunner
```

## Adding a New Test Scenario

1. Create or update a `.feature` file in `src/test/resources/Features`.
2. Describe the scenario using `Given`, `When`, `And` and `Then` steps.
3. Reuse existing step definitions in `Steps` wherever possible.
4. Add page-specific locators and methods in `Pages` if needed, using shared actions from `BasePage`.
5. Implement any missing step definitions and add assertions for the expected results.
6. Run the scenario, review the reports and commit the changes once the tests pass.

### Development Guidelines

- Keep feature files readable and focused on business behaviour.
- Keep element locators and browser actions in page classes, not step definitions.
- Reuse existing methods and steps rather than duplicating code.
- Use explicit waits instead of fixed delays and generate test data where appropriate.
- Keep dependent registration and administration steps in the same scenario; do not assume another scenario has already run.
- Work on a feature branch, verify changes locally and submit a pull request for review.

## Test Reports

The framework generates two HTML reports after test execution:

- **Cucumber Report:** Displays feature scenarios, individual test steps and their execution results. Available at `target/cucumber-report.html`.
- **Extent Report:** Provides a visual summary of test execution, including scenario results and failure details. Available under `test-output/`.

Screenshots are captured when tests fail to assist with troubleshooting.

## CI/CD Pipeline

GitHub Actions is configured to run the Selenium automation tests:

- Automatically on every push to the repository.
- Daily at midnight South African Standard Time (SAST).
- Manually through the GitHub Actions tab.

The pipeline sets up Java, executes the Maven tests and uploads the Cucumber and Extent reports as downloadable artifacts. Report uploads are configured to run even when tests fail, provided the report files were generated. Artifacts are retained for 30 days.

To access the reports, open the repository's **Actions** tab, select a workflow run and download the available report artifacts.

## Troubleshooting

| Issue | What to check |
| --- | --- |
| Maven or compilation errors | Java version, Maven installation and dependencies in `pom.xml` |
| Browser fails to launch | Chrome installation and `BrowserFactory` settings |
| Element not found or not clickable | Page locators, explicit waits and browser window size |
| Login fails | Test administrator credentials and account status |
| Registration fails | Generated user details, email uniqueness and registration group |
| Tests fail in GitHub Actions | Workflow logs, headless Chrome settings and CI configuration |
| Reports are missing | Test runner reporting settings, `extent.properties` and output directories |

Start with the failed step in the report, review the error and screenshot, and reproduce the issue locally before changing the framework.

## Test Application

[Ndosi Automation Website](https://ndosisimplifiedautomation.vercel.app/#practice)
