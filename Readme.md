
End-to-end automation of the OrangeHRM Employee Lifecycle using Selenium, Java, TestNG, Rest Assured and Maven.

Workflow
Login to OrangeHRM
Add employee using JSON test data
Upload profile picture
Search employee by Employee ID
Validate employee using API
Delete employee
Verify deletion
Logout and verify session invalidation

Tech Stack
Java 17
Selenium WebDriver
TestNG
Maven
Rest Assured
Jackson
Page Object Model (POM)

Framework Structure
src
├── main/java
│   └── com.orangehrm
│       ├── base
│       ├── pages
│       ├── api
│       ├── model
│       └── utils
│
├── main/resources
│   ├── config.properties
│   └── employee.json
│
└── test/java
    └── com.orangehrm.tests
        └── EmployeeLifecycleTest.java

testng.xml
pom.xml
README.md
Setup

Prerequisites:

Java 17+
Maven
Chrome
Eclipse/IntelliJ

Clone the project and update:

src/main/resources/config.properties

with application URL, username, password and browser details.

Employee test data is maintained in:

src/main/resources/employee.json
Run Tests

Using Maven:
mvn clean test

Using Eclipse:
Right Click testng.xml
→ Run As
→ TestNG Suite

Videos:
test-output/TestRunVideo

Dependencies
Dependency	Purpose
Selenium	UI automation
TestNG	Test execution & assertions
Rest Assured	API validation
Jackson	JSON test data
Maven	Build & dependency management

The framework follows Page Object Model (POM) with reusable page classes, externalized test data, configuration management, API validation, meaningful assertions and reporting.

Application: OrangeHRM Demo
URL: https://opensource-demo.orangehrmlive.com/
