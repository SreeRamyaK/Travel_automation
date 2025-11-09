# ✈️ Travel Automation Framework — Find the Cheapest Flights

[![Build Status](https://img.shields.io/badge/build-passing-brightgreen?style=flat-square)]()  
[![Java](https://img.shields.io/badge/Java-11%2B-blue?style=flat-square&logo=java)]()  
[![Selenium](https://img.shields.io/badge/Selenium-4.11.0-brightgreen?style=flat-square&logo=selenium)]()  
[![TestNG](https://img.shields.io/badge/TestNG-7.8.0-orange?style=flat-square)]()  
[![Maven](https://img.shields.io/badge/Maven-3.9.0+-blue?style=flat-square&logo=apache-maven)]()  
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=flat-square)](LICENSE)

---

## 🧭 Overview

**Travel Automation Framework** is a robust **Selenium-TestNG automation framework** built in **Java** using the **Page Object Model (POM)** design pattern.  
It automates the process of searching for flights on a travel website, extracts the **cheapest** and **second-cheapest** fares, and demonstrates multi-tab browser handling.

---

## ⚙️ Tech Stack

| Category          | Tool / Library          |
| ----------------- | ----------------------- |
| Language          | Java 11+                |
| Automation        | Selenium WebDriver      |
| Test Framework    | TestNG                  |
| Build Tool        | Apache Maven            |
| Driver Management | WebDriverManager        |
| Design Pattern    | Page Object Model (POM) |
| Reporting         | TestNG default reports  |
| Configurations    | `config.properties`     |

---

## 🚀 Features

✅ Implements **Page Object Model (POM)**  
✅ Searches and compares flight prices automatically  
✅ Extracts **cheapest** and **second-cheapest** flight details  
✅ Supports **interactive/manual mode** for user input  
✅ **Explicit waits** for reliable synchronization  
✅ **Opens and switches tabs** in the same browser session  
✅ Easy to maintain, extend, and integrate with CI/CD pipelines

---

## 🧱 Project Structure

```bash
travel-automation/
├─ pom.xml
├─ testng.xml
├─ src/
│  ├─ main/java/com/example/framework/
│  │  ├─ config/
│  │  │  └─ ConfigManager.java
│  │  ├─ driver/
│  │  │  └─ DriverFactory.java
│  │  ├─ pages/
│  │  │  ├─ BasePage.java
│  │  │  ├─ HomePage.java
│  │  │  ├─ FlightsPage.java
│  │  │  └─ SearchResultsPage.java
│  │  └─ utils/
│  │     └─ CalendarUtils.java
│  └─ test/java/com/example/tests/
│     └─ FlightsTest.java
└─ src/main/resources/
   └─ config.properties

## 💻 Run the Tests

### ▶️ Run All Tests
To execute all TestNG test cases in the framework, run the following command:
```bash
mvn clean test

