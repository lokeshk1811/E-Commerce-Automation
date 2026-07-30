# 🛒 SauceDemo Selenium Automation

A Selenium WebDriver automation project built using **Java**, **Maven**, and the **Page Object Model (POM)** to automate the SauceDemo e-commerce website.

## 📌 Project Overview

This project demonstrates end-to-end automation of the SauceDemo application, covering the complete purchase flow from login to order completion. It is designed to showcase Selenium automation skills and clean project organisation using the Page Object Model.

## 🚀 Technologies Used

- Java
- Selenium WebDriver
- Maven
- WebDriverManager
- Page Object Model (POM)
- Eclipse IDE

## 🌐 Application Under Test

**Website:** https://www.saucedemo.com/

## 🔑 Test Scenario

The automation performs the following steps:

- Login with valid credentials
- Add "Sauce Labs Backpack" to the cart
- Open the shopping cart
- Verify the selected product
- Proceed to checkout
- Enter customer information
- Complete the order
- Verify the success message

## 📂 Project Structure

```
EcommerceAutomation
│
├── src
│   └── main
│       └── java
│           └── com.ecommerce
│               ├── base
│               │   └── BrowserSetup.java
│               │
│               ├── pages
│               │   ├── LoginPage.java
│               │   ├── ProductPage.java
│               │   ├── CartPage.java
│               │   ├── CheckoutPage.java
│               │   └── FinishPage.java
│               │
│               ├── tests
│               │   └── LoginTest.java
│               │
│               └── utils
│                   └── ScreenshotUtils.java
│
├── pom.xml
└── README.md
```

## 📸 Features

- Login Automation
- Product Selection
- Add to Cart
- Cart Validation
- Checkout Automation
- Order Confirmation
- Screenshot Capture
- Page Object Model (POM)

## ▶️ How to Run

1. Clone the repository.
2. Open the project in Eclipse or IntelliJ IDEA.
3. Update Maven dependencies.
4. Run `LoginTest.java` as a Java Application.

## ✅ Expected Result

The automation will:

- Launch Chrome
- Log in successfully
- Add a product to the cart
- Complete the checkout process
- Display the order confirmation message
- Capture a screenshot

## 📷 Sample Output

```
Login Successful
Product Added Successfully
TEST PASSED
Customer details entered successfully.
THANK YOU FOR YOUR ORDER
Screenshot saved successfully!
```

## 👨‍💻 Author

**Lukesh Kawde**

- Java Developer
- Selenium Automation Tester

---
