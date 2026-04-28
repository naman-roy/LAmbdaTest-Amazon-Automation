# LAmbdaTest-Amazon-Automation
# Amazon Selenium Automation Tests

This project contains automated test cases for basic user flows on Amazon using Selenium WebDriver with Java and TestNG. It demonstrates searching for products, navigating to product pages, extracting prices, and adding items to the cart.

---

## 🚀 Features

* Search for products (e.g., iPhone, Samsung Galaxy)
* Select product from search results
* Extract product title and price
* Add product to cart
* Parallel test execution using TestNG
* Page Object Model (POM) design pattern
* Thread-safe WebDriver handling using ThreadLocal

---

## 🛠️ Tech Stack

* Java
* Selenium WebDriver
* TestNG
* Maven
* WebDriverManager

---

## 📁 Project Structure

```
amazon-selenium-tests/
│── src/
│   ├── main/java/com/amazon/
│   │   ├── pages/        # Page classes (POM)
│   │   ├── utils/        # Utilities (Driver, Waits)
│   │
│   ├── test/java/com/amazon/tests/
│   │   ├── IPhoneTest.java
│   │   ├── GalaxyTest.java
│   │
│   ├── test/resources/
│       └── testng-parallel.xml
│
│── pom.xml
```

---

## ▶️ How to Run

### 1. Clone the repository

```
git clone https://github.com/your-username/amazon-selenium-tests.git
cd amazon-selenium-tests
```

### 2. Install dependencies

```
mvn clean install
```

### 3. Run tests

```
mvn test
```

Or run `testng-parallel.xml` directly from your IDE.

---

## ⚙️ Test Cases

### ✅ Test Case 1

* Search for "iPhone 15"
* Open first product
* Print price
* Add to cart

### ✅ Test Case 2

* Search for "Samsung Galaxy S24"
* Open first product
* Print price
* Add to cart

---

## ⚠️ Notes

* Amazon may block automated requests or change page structure, which can affect test stability.
* Tests are intended for learning/demo purposes and may require locator updates over time.
* Parallel execution may not always work reliably due to website restrictions.

---

## 📌 Future Improvements

* Add retry mechanism for failed tests
* Integrate reporting (Extent Reports / Allure)
* Add screenshots on failure
* Improve handling of dynamic elements

---

## 👤 Author

Naman Roy

* Java | Selenium | Backend Developer
* GitHub: https://github.com/naman-roy
