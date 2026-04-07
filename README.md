# Test Automation Project


##  Test Scenario

###  Execution Time
**Approximately 2 minutes

#**Precondition-User must be non-registered**

##  Overview
This project is a Test Automation Framework designed to validate web application functionality 
using modern automation tools and best practices. It follows a structured and scalable architecture
that supports maintainability and reusability.

The framework is built using:

Java
Selenium WebDriver
TestNG
Maven

It implements the Page Object Model (POM) and Page Factory design pattern
to enhance readability and maintainability.



## Project Structure

The project is organized into clear layers based on responsibilities:

```
src
 ├── main
 │   └── java
 │       └── org.tedo
 │           ├── PageFactoryPages
 │           │   ├── BasePageFactory
 │           │   └── HomePageFactory
 │           └── POMpages
 │               ├── BasePage
 │               └── HomePage
 │
 └── test
     └── java
         └── org.tedo
             ├── PageFactoryTests
             │   ├── BaseTestPageFactory
             │   └── HomeTestPageFactory
             ├── POMtests
             │   ├── BaseTest
             │   └── HomeTest
             └── Utils
```

###  Key Components

* **POM pages** → Contains Page Object Model classes
* **PageFactoryPages** → Implements Page Factory pattern
* **POM tests / PageFactoryTests** → Test classes for each implementation
* **Utils** → Helper utilities for test execution
* **FailureScreenshots** → Stores screenshots on test failures

---

##  Technologies Used & Importance

###  Java

* Core programming language used to build the framework
* Provides object-oriented capabilities for scalable test design

###  Selenium WebDriver

* Automates browser interactions
* Simulates real user behavior (clicks, inputs, navigation)
* Supports multiple browsers

###  TestNG

* Testing framework used to organize and execute tests
* Provides annotations, assertions, and reporting
* Supports parallel execution and test grouping

###  Maven

* Build and dependency management tool
* Handles project libraries and plugins
* Ensures consistent project structure and easy setup



###  Purpose

* Validate functionality available to guest users
* Ensure correct navigation and UI behavior

---

##Framework Design Patterns

### ✔ Page Object Model (POM)

* Separates test logic from UI interactions
* Improves maintainability
* Reduces code duplication

### Page Factory

* Uses annotations to initialize elements
* Improves readability and performance



##  Reporting

* Automatically captures screenshots on test failures
* Stored in `FailureScreenshots` directory



##  Author

**Teodor Todorov-Kanovski **

---

##  Summary

This automation framework demonstrates:

* Clean architecture
* Reusable components
* Industry-standard tools
* Scalable test design

It is suitable for both learning purposes and real-world automation testing scenarios.
