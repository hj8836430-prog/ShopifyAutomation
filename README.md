<<<<<<< HEAD
# 🛒 Shopify Automation Framework (POM)

## 📋 Project Overview

**Complete Page Object Model (POM) Framework** for Shopify E-commerce Platform Testing

**Tech Stack:**
- ✅ Selenium WebDriver 4.18.1
- ✅ Java 11+
- ✅ TestNG 7.9.0
- ✅ Maven
- ✅ Page Object Model (POM) Design Pattern

---

## 📁 Project Structure

```
ShopifyAutomation/
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── pages/
│   │       │   ├── BasePage.java                 # Base class with common methods
│   │       │   ├── StoreLoginPage.java           # Landing page
│   │       │   ├── EmailLoginPage.java           # Email entry page
│   │       │   ├── PasswordLoginPage.java        # Password entry page
│   │       │   └── AdminDashboardPage.java       # Admin dashboard
│   │       └── utils/
│   │           └── DriverManager.java            # WebDriver management
│   └── test/
│       └── java/
│           └── tests/
│               └── ShopifyLoginTest.java         # TestNG test class
├── pom.xml                                        # Maven dependencies
├── testng.xml                                     # TestNG configuration
└── README.md                                      # Project documentation
```

---

## 🚀 Setup Instructions

### 1️⃣ Prerequisites
- Java JDK 11 or higher installed
- Maven installed
- Chrome/Firefox/Edge browser installed
- IDE (IntelliJ IDEA / Eclipse recommended)

### 2️⃣ Clone/Download Project
```bash
cd ShopifyAutomation
```

### 3️⃣ Install Dependencies
```bash
mvn clean install
```

### 4️⃣ Update Test Credentials
Edit `ShopifyLoginTest.java` and update:
```java
private final String EMAIL = "your-email@example.com";
private final String PASSWORD = "your-password";
```

---

## ▶️ Run Tests

### Method 1: Using Maven
```bash
mvn test
```

### Method 2: Using TestNG XML
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Method 3: Using IDE
- Right-click on `ShopifyLoginTest.java`
- Select **Run As → TestNG Test**

---

## 🧪 Test Cases Included

| Test Case ID | Test Name | Description |
|--------------|-----------|-------------|
| TC_LOGIN_COMPLETE | testCompleteLoginFlow | Complete login flow from start to dashboard |
| TC_EMAIL_PAGE | testEmailPageElements | Verify email login page elements |
| TC_PASSWORD_PAGE | testPasswordPageElements | Verify password page elements |
| TC_DASHBOARD_NAV | testDashboardNavigation | Test dashboard navigation |

---

## 📦 Page Objects

### 1. **BasePage.java**
- Common methods for all pages
- Click, Enter text, Wait operations
- Reusable WebDriver utilities

### 2. **StoreLoginPage.java**
- Navigate to store login page
- Click "Log in" button
- Click "Start for free" button

### 3. **EmailLoginPage.java**
- Enter email address
- Click "Continue with email"
- Social login options (Apple, Google, Facebook)

### 4. **PasswordLoginPage.java**
- Enter password
- Click "Log in" button
- Forgot password link
- Change email link
- Toggle password visibility

### 5. **AdminDashboardPage.java**
- Navigate to different sections (Orders, Products, etc.)
- Search functionality
- Verify successful login

---

## 🎯 Key Features

✅ **Page Object Model (POM)** - Clean separation of page logic and tests  
✅ **Reusable Components** - BasePage with common methods  
✅ **TestNG Integration** - Data-driven, parallel execution support  
✅ **Maven Build** - Dependency management  
✅ **Cross-browser Support** - Chrome, Firefox, Edge  
✅ **Explicit Waits** - Robust synchronization  
✅ **Method Chaining** - Fluent page navigation  

---

## 📊 Sample Test Execution Output

```
========================================
🚀 Starting Shopify Login Test
========================================

✅ WebDriver initialized: chrome
✅ Navigated to: Shopify Log in | Access Your Store Admin - Shopify India
✅ Clicked on Log in button
✅ Entered email: himanshujoshi@startbitsolutions.com
✅ Clicked Continue with email button
✅ Entered password
✅ Clicked Log in button

✅ LOGIN SUCCESSFUL!
📍 Current URL: https://admin.shopify.com/store/devstore-2794872
📄 Page Title: Devstore · Home · Shopify
👋 Good morning, let's get started.

========================================
🏁 Test Execution Completed
========================================
```

---

## 🔧 Configuration

### Browser Selection
Edit `DriverManager.java` or pass as TestNG parameter:
```java
driver = DriverManager.initializeDriver("chrome");  // chrome, firefox, edge
```

### Timeouts
Modify in `BasePage.java`:
```java
this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
```

---

## 📝 Best Practices Used

1. ✅ **Page Object Model** - All page elements and actions in separate classes
2. ✅ **Single Responsibility** - Each page class handles only its page
3. ✅ **Method Chaining** - Fluent navigation between pages
4. ✅ **Explicit Waits** - Wait for elements before interaction
5. ✅ **Readable Method Names** - Self-documenting code
6. ✅ **TestNG Assertions** - Proper verification points
7. ✅ **Console Logging** - Track test execution flow

---

## 🐛 Troubleshooting

**Issue:** ChromeDriver not found  
**Solution:** Update Chrome browser or add WebDriverManager dependency

**Issue:** Element not clickable  
**Solution:** Increase wait time in BasePage or add explicit wait

**Issue:** Login fails  
**Solution:** Verify credentials are correct in test class

---

## 🚀 Future Enhancements

- [ ] Add ExtentReports for HTML test reports
- [ ] Implement Data Provider for data-driven testing
- [ ] Add Screenshot capture on test failure
- [ ] Implement parallel test execution
- [ ] Add CI/CD pipeline (Jenkins/GitHub Actions)
- [ ] Create utility for Excel test data management
- [ ] Add API testing layer

---

## 👨‍💻 Author

**Himanshu Joshi**  
QA Engineer | Automation Testing | Selenium | TestNG  
Email: himanshujoshi@startbitsolutions.com

---

## 📄 License

This is a testing framework for educational and professional QA purposes.

---

**Happy Testing! 🎯**
=======
# ShopifyAutomation
>>>>>>> 6aaf351fc81cd3c5e4dbfd7798da9e5626fdb57c
