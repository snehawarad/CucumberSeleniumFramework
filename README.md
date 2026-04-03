# 🚀 Cucumber Selenium Automation Framework (OrangeHRM)

## 📌 Project Overview

This project is a **BDD Automation Framework** built using **Selenium, Cucumber, and Java**.
It automates the login functionality of the OrangeHRM application using industry-standard practices.

---

## 🛠️ Tech Stack

* Java
* Selenium WebDriver
* Cucumber (BDD)
* JUnit
* Maven
* WebDriverManager

---

## 📂 Project Structure

```
src/test/java
 ├── stepDefinitions
 ├── runners
 └── hooks (optional)

src/test/resources
 └── Features (Feature files)

pom.xml
```

---

## ✅ Features Implemented

* BDD framework using Cucumber
* Login automation for OrangeHRM
* Scenario Outline for multiple test data
* Explicit Wait for synchronization
* Maven build integration
* Cucumber HTML Reports

---

## ▶️ How to Run the Project

### 1. Clone the repository

```
git clone https://github.com/snehawarad/CucumberSeleniumFramework.git
```

### 2. Navigate to project folder

```
cd CucumberSeleniumFramework
```

### 3. Run tests using Maven

```
mvn clean test
```

---

## 📊 Test Scenario Covered

### 🔹 Login Test

* Open OrangeHRM login page
* Enter username & password
* Click login button
* Validate successful login

---

## 📸 Sample Test Data

| Username | Password |
| -------- | -------- |
| Admin    | admin123 |

---

## 📈 Reports

* Cucumber HTML Report generated after execution
* Shows:

    * Passed/Failed scenarios
    * Step execution details

---

## ⚡ Key Highlights

* Implemented **Explicit Wait** to handle dynamic elements
* Used **Scenario Outline** for data-driven testing
* Followed clean and maintainable structure
* Integrated **WebDriverManager** (no manual driver setup)

---

## 🚧 Future Enhancements

* Page Object Model (POM) implementation
* Hooks for setup & teardown
* Extent Reports integration
* Cross-browser testing
* CI/CD integration (Jenkins)

---

## 👩‍💻 Author

**Sneha Warad**

---

## ⭐ If you like this project

Give it a ⭐ on GitHub!
