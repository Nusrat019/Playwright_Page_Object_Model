# Playwright Page Object Model (Java)

Web UI test automation framework built with **Java**, **Playwright**, **TestNG**, and **Maven** using the **Page Object Model (POM)** design pattern. This repository separates page locators and user actions from test assertions to keep UI automation modular, readable, and maintainable.

## Tech Stack & Tools
- **Language:** Java
- **Test Automation:** Playwright for Java
- **Design Pattern:** Page Object Model (POM)
- **Test Runner:** TestNG
- **Build & Dependency Management:** Maven
- **IDE / Version Control:** IntelliJ IDEA, Git & GitHub

## Key Highlights
- **Page Object Encapsulation:** Isolates UI element locators and page-level actions into dedicated page classes so UI changes require updates in one place
- **Clean Test Separation:** Keeps TestNG test classes focused on end-to-end test scenarios, test data, and assertions
- **Reusable Browser & Context Setup:** Centralizes Playwright browser/context initialization and teardown across test runs
- **Scalable Maven Structure:** Ready for local execution and CI/CD pipeline integration

## Project Structure
```text
Playwright_Page_Object_Model/
├── src/
│   ├── main/java/        # Page object classes and reusable browser/helper utilities
│   └── test/java/        # TestNG test classes and test flows
├── pom.xml               # Maven dependencies and TestNG build configuration
└── README.md
