# Playwright Automation Framework

A Java-based UI Automation Testing Framework built using **Playwright, TestNG, Maven, Page Object Model (POM), and Apache POI**.

This project automates an e-commerce application and covers the complete user flow from user registration to order placement.

## Application Under Test

Automation Exercise  
https://automationexercise.com/

## Why this website?
Free and open for automation practice.
No CAPTCHA or OTP verification.
Stable website for Selenium testing.
Covers real-world e-commerce functionalities.
Suitable for practicing end-to-end automation.

## Tech Stack

- Java
- Playwright
- TestNG
- Maven
- Apache POI
- Page Object Model (POM)
- Extent Reports
- Git & GitHub
- IntelliJ IDEA

## Modules Automated

- Signup
- Login
- Product Search
- Add Product to Cart
- Cart Validation
- Remove Product from Cart
- Checkout
- Payment
- End-to-End Order Flow
- Logout

## Framework Structure

```text
Sample_playwright
│
├── TestData
│   ├── LoginData.xlsx
│   ├── PaymentData.xlsx
│   ├── ProductData.xlsx
│   └── SignupData.xlsx
│
├── src
│   │
│   ├── main
│   │   ├── java
│   │   │
│   │   ├── Base
│   │   │   ├── BaseTest.java
│   │   │   └── PlaywrightFactory.java
│   │   │
│   │   ├── Constants
│   │   │   ├── BrowserType.java
│   │   │   ├── FilePaths.java
│   │   │   ├── FrameworkConstants.java
│   │   │   └── Timeouts.java
│   │   │
│   │   ├── Listeners
│   │   │   └── TestListener.java
│   │   │
│   │   ├── Pages
│   │   │   ├── BasePage.java
│   │   │   ├── HomePage.java
│   │   │   ├── LoginPage.java
│   │   │   ├── SignupPage.java
│   │   │   ├── ProductsPage.java
│   │   │   ├── CartPage.java
│   │   │   ├── CheckoutPage.java
│   │   │   ├── PaymentPage.java
│   │   │   └── PageManager.java
│   │   │
│   │   └── Utilities
│   │       ├── CommonUtils.java
│   │       ├── ConfigReader.java
│   │       ├── DataGenerator.java
│   │       ├── ExcelReader.java
│   │       ├── ExtentManager.java
│   │       ├── ScreenshotUtil.java
│   │       └── TestHelper.java
│   │
│   └── test
│       └── java
│           └── Tests
│               ├── SignupLoginTest.java
│               ├── ProductTest.java
│               ├── CartTest.java
│               ├── CheckoutTest.java
│               ├── PaymentTest.java
│               └── EndToEndTest.java
│
├── pom.xml
├── testng.xml
├── README.md
└── .gitignore

``` 
## How to Run the Project
How to Run the Project
1. Clone the Repository
   git clone <repository-url>
2. Open the Project
Open the project in IntelliJ IDEA.
3. Install Maven Dependencies
Run: mvn clean install
4. Run the Test Suite

Run: mvn test
Or run: testng.xml

directly from IntelliJ IDEA.

## Expected Test Execution

A successful execution should show: 

Total tests run: 7
Passes: 7
Failures: 0
Skips: 0

## Git & GitHub

Git is used for version control and Github is usedvto host the project.

git status
git add .
git commit -m "Commit message"
git push

## Challenges Faced
Advertisement pop-ups blocked some web elements.
Dynamic elements caused synchronization issues.
Reading multiple test data from Excel.
Integrating screenshots with Extent Reports.
These issues were resolved using JavaScript Executor, Explicit Waits, Apache POI, and proper screenshot handling.

# Author 

MAdhumitha R
B.E.Computer Science and Engineering

Automation Testing Enthusiast

Skills: Java | Selenium | Playwright | TestNG | SQL | Maven | Git | GitHub | Manual Testing | Automation Testing | SDLC | STLC

## ⭐ If you found this project useful, feel free to star the repository.