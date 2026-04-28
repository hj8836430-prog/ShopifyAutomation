package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.*;
import utils.DriverManager;
import utils.CookieManager;

/**
 * ShopifyLoginTest - TestNG test class for Shopify Login Flow
 * Uses Page Object Model (POM) design pattern
 */
public class ShopifyLoginTest extends BaseTest {
    
    private WebDriver driver;
    private StoreLoginPage storeLoginPage;
    private EmailLoginPage emailLoginPage;
    private PasswordLoginPage passwordLoginPage;
    private AdminDashboardPage adminDashboardPage;
    
    // Test Data
    private final String EMAIL = "himanshujoshi@startbitsolutions.com";
    private final String PASSWORD = "Happy4646@";
    
    /**
     * Setup method - Runs before each test
     * Initializes WebDriver and Page Objects
     */
    @BeforeMethod
    public void setup() {
        // Initialize driver
        driver = DriverManager.initializeDriver("chrome");
        
        // Initialize page objects
        storeLoginPage = new StoreLoginPage(driver);
        
        System.out.println("\n========================================");
        System.out.println("🚀 Starting Shopify Login Test");
        System.out.println("========================================\n");
    }
    
    /**
     * Manual Cookie Saving Test - Run this FIRST to save cookies
     * Steps:
     * 1. Run this test
     * 2. Manually complete login in browser (solve CAPTCHA if needed)
     * 3. Cookies will be saved automatically
     */
    @Test(priority = 0, description = "MANUAL_COOKIE_SAVE - Save cookies after manual login")
    public void manualCookieSave() throws InterruptedException {
        
        System.out.println("\n============================================");
        System.out.println("🍪 MANUAL COOKIE SAVING MODE");
        System.out.println("============================================");
        System.out.println("📋 Instructions:");
        System.out.println("1. Browser will open and navigate to Shopify");
        System.out.println("2. Complete login manually (email + password)");
        System.out.println("3. Solve CAPTCHA if it appears");
        System.out.println("4. Wait for dashboard to load");
        System.out.println("5. Cookies will be saved automatically");
        System.out.println("============================================");
        
        // Navigate to login page
        driver.get("https://www.shopify.com/in/store-login");
        
        // Wait for manual login completion (5 minutes)
        System.out.println("⏳ Waiting 5 minutes for manual login completion...");
        Thread.sleep(300000); // 5 minutes
        
        // Check if we're on dashboard
        if (driver.getCurrentUrl().contains("admin.shopify.com")) {
            CookieManager.saveCookies(driver);
            System.out.println("✅ Cookies saved! You can now run automated tests.");
        } else {
            System.out.println("⚠️ Not on dashboard. Cookies not saved.");
            System.out.println("Current URL: " + driver.getCurrentUrl());
        }
    }
    
    /**
     * Test Case: Complete Shopify Login Flow with Cookie Reuse
     * Steps:
     * 1. Try to load saved cookies and check if already logged in
     * 2. If not logged in, perform full login flow
     * 3. Save cookies after successful login
     * 4. Verify admin dashboard is displayed
     */
    @Test(priority = 1, description = "TC_LOGIN_COMPLETE - Full Shopify Login Flow with Cookie Bypass")
    public void testCompleteLoginFlow() {
        
        // Step 1: Try cookie-based login bypass
        boolean loggedInViaCookies = false;
        if (CookieManager.areCookiesSaved()) {
            System.out.println("🍪 Attempting login via saved cookies...");
            driver.get("https://admin.shopify.com");
            CookieManager.loadCookies(driver);
            driver.navigate().refresh(); // Refresh to apply cookies
            
            // Check if we're logged in
            adminDashboardPage = new AdminDashboardPage(driver);
            if (adminDashboardPage.isLoginSuccessful()) {
                loggedInViaCookies = true;
                System.out.println("✅ Successfully logged in via cookies!");
            } else {
                System.out.println("⚠️ Cookie login failed, proceeding with normal login...");
            }
        }
        
        // Step 2: If not logged in via cookies, perform normal login
        if (!loggedInViaCookies) {
            // Step 2a: Navigate to Store Login page
            storeLoginPage = new StoreLoginPage(driver);
            storeLoginPage.navigateToStoreLogin();
            Assert.assertTrue(storeLoginPage.isStoreLoginPageDisplayed(), 
                "❌ Store Login page is not displayed");
            
            // Step 2b: Click Log in button
            emailLoginPage = storeLoginPage.clickLoginButton();
            Assert.assertTrue(emailLoginPage.isEmailLoginPageDisplayed(), 
                "❌ Email Login page is not displayed");
            
            // Step 2c: Enter email and click continue
            passwordLoginPage = emailLoginPage.loginWithEmail(EMAIL);
            Assert.assertTrue(passwordLoginPage.isPasswordLoginPageDisplayed(),
                "❌ Password Login page is not displayed");
            
            // Step 2d: Enter password and click login
            adminDashboardPage = passwordLoginPage.loginWithPassword(PASSWORD);
            
            // Step 2e: Save cookies for future use
            CookieManager.saveCookies(driver);
        }
        
        // Step 3: Verify admin dashboard is loaded
        Assert.assertTrue(adminDashboardPage.isLoginSuccessful(), 
            "❌ Login failed - Admin dashboard not displayed");
        
        System.out.println("\n✅ LOGIN SUCCESSFUL!");
        System.out.println("📍 Current URL: " + driver.getCurrentUrl());
        System.out.println("📄 Page Title: " + driver.getTitle());
        System.out.println("👋 " + adminDashboardPage.getGreetingMessage());
    }
    
    /**
     * Test Case: Verify Email Page Elements
     */
    @Test(priority = 2, description = "TC_EMAIL_PAGE - Verify Email Login Page Elements")
    public void testEmailPageElements() {
        
        storeLoginPage.navigateToStoreLogin();
        emailLoginPage = storeLoginPage.clickLoginButton();
        
        Assert.assertTrue(emailLoginPage.isEmailLoginPageDisplayed(), 
            "❌ Email Login page is not displayed");
        
        System.out.println("✅ Email Login page verified successfully");
    }
    
    /**
     * Test Case: Verify Password Page Elements
     */
    @Test(priority = 3, description = "TC_PASSWORD_PAGE - Verify Password Page Elements")
    public void testPasswordPageElements() {
        
        storeLoginPage.navigateToStoreLogin();
        emailLoginPage = storeLoginPage.clickLoginButton();
        emailLoginPage.enterEmail(EMAIL);
        passwordLoginPage = emailLoginPage.clickContinueWithEmail();

        Assert.assertTrue(passwordLoginPage.isPasswordLoginPageDisplayed(),
            "❌ Password Login page is not displayed");
        
        String displayedEmail = passwordLoginPage.getDisplayedEmail();
        Assert.assertTrue(displayedEmail.contains("@"), 
            "❌ Email is not displayed on password page");
        
        System.out.println("✅ Password page verified - Email: " + displayedEmail);
    }
    
    /**
     * Test Case: Navigate to Dashboard Sections
     * Prerequisite: User must be logged in
     */
    @Test(priority = 4, description = "TC_DASHBOARD_NAV - Test Dashboard Navigation")
    public void testDashboardNavigation() {
        
        // Perform login
        storeLoginPage.navigateToStoreLogin();
        emailLoginPage = storeLoginPage.clickLoginButton();
        emailLoginPage.enterEmail(EMAIL);
        passwordLoginPage = emailLoginPage.clickContinueWithEmail();
        adminDashboardPage = passwordLoginPage.loginWithPassword(PASSWORD);
        
        // Verify login
        Assert.assertTrue(adminDashboardPage.isLoginSuccessful(), 
            "❌ Login failed");
        
        // Test navigation to different sections
        adminDashboardPage.clickProducts();
        Assert.assertTrue(driver.getCurrentUrl().contains("products"), 
            "❌ Products page not loaded");
        
        adminDashboardPage.clickOrders();
        Assert.assertTrue(driver.getCurrentUrl().contains("orders"), 
            "❌ Orders page not loaded");
        
        System.out.println("✅ Dashboard navigation tested successfully");
    }
    

    /**
     * Debug method - Capture page state after email entry
     */
    @Test(priority = 99, description = "Debug - capture page state after email")
    public void debugEmailPageAfterSubmit() {
        storeLoginPage.navigateToStoreLogin();
        emailLoginPage = storeLoginPage.clickLoginButton();
        emailLoginPage.enterEmail(EMAIL);
        emailLoginPage.clickContinueWithEmail();

        System.out.println("\n=== DEBUG: Page state after clicking Continue ===");
        System.out.println("URL = " + driver.getCurrentUrl());
        System.out.println("Title = " + driver.getTitle());
        System.out.println("Page Source (first 3000 chars) = " + driver.getPageSource().substring(0, Math.min(3000, driver.getPageSource().length())));
        System.out.println("=== END DEBUG ===\n");

        // Find all input fields
        System.out.println("\n=== All Input Fields ===");
        for (WebElement input : driver.findElements(By.cssSelector("input"))) {
            System.out.println("Input: type='" + input.getAttribute("type") + "' name='" + input.getAttribute("name") + "' id='" + input.getAttribute("id") + "' placeholder='" + input.getAttribute("placeholder") + "'");
        }
        System.out.println("=== END Inputs ===\n");

        // Find all buttons
        System.out.println("\n=== All Buttons ===");
        for (WebElement btn : driver.findElements(By.cssSelector("button"))) {
            System.out.println("Button: text='" + btn.getText() + "' type='" + btn.getAttribute("type") + "' class='" + btn.getAttribute("class") + "'");
        }
        System.out.println("=== END Buttons ===\n");

        Assert.fail("DEBUG: Captured page state for analysis");
    }

    /**
     * Teardown method - Runs after each test
     * Closes browser and quits driver
     */
    @AfterMethod
    public void teardown() {
        System.out.println("\n========================================");
        System.out.println("🏁 Test Execution Completed");
        System.out.println("========================================\n");

        // Close browser
        DriverManager.quitDriver();
    }
}
