package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.JavascriptExecutor;

/**
 * PasswordLoginPage - Page Object for Password Entry Page
 * URL: https://accounts.shopify.com/login
 */
public class PasswordLoginPage extends BasePage {

    // Locators
    @FindBy(xpath = "//input[@name='account[password]']")
    private WebElement passwordInputField;

    @FindBy(xpath = "//input[@type='password' or @name='account[password]' or contains(@placeholder, 'Password')]")
    private WebElement passwordField;

    @FindBy(xpath = "//div[contains(@class,'next-input-wrapper') and contains(@class,'lastpass-hidden')]")
    private WebElement passwordWrapper;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(xpath = "//button[contains(text(), 'Log in')]")
    private WebElement loginButtonAlternate;

    @FindBy(linkText = "Forgot password?")
    private WebElement forgotPasswordLink;

    @FindBy(linkText = "Change email")
    private WebElement changeEmailLink;

    @FindBy(xpath = "//button[contains(translate(@aria-label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'show password')]")
    private WebElement showPasswordButton;

    @FindBy(xpath = "//div[contains(., '@')]")
    private WebElement displayedEmail;
    
    // Constructor
    public PasswordLoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    // Page Actions
    
    /**
     * Enter password in password field
     * @param password - Password to enter
     */
    public void enterPassword(String password) {
        WebElement passwordElement = null;

        // Try to find password field with multiple strategies
        // Strategy 1: Find by ID (Shopify's standard)
        try {
            passwordElement = waitForElement(By.id("account_password"));
            if (passwordElement != null && passwordElement.isDisplayed()) {
                System.out.println("✅ Found password field by ID: account_password");
            }
        } catch (Exception e) {
            // Strategy 2: Find by name
            try {
                passwordElement = waitForElement(By.name("account[password]"));
                System.out.println("✅ Found password field by name");
            } catch (Exception ex) {
                // Strategy 3: Find by CSS selector for password input
                try {
                    passwordElement = waitForElement(By.cssSelector("input[type='password'].ui-password__input"));
                    System.out.println("✅ Found password field by CSS class");
                } catch (Exception ex2) {
                    // Strategy 4: Generic password input
                    try {
                        passwordElement = waitForElement(By.cssSelector("input[type='password']"));
                        System.out.println("✅ Found password field via generic CSS selector");
                    } catch (Exception ex3) {
                        System.out.println("⚠️ Password field not found with standard locators");
                    }
                }
            }
        }

        if (passwordElement != null) {
            enterText(passwordElement, password);
            System.out.println("✅ Entered password");
        } else {
            throw new RuntimeException("Password field not found on page - URL: " + driver.getCurrentUrl());
        }
    }
    
    /**
     * Click "Log in" button
     * Returns AdminDashboardPage object
     */
    public AdminDashboardPage clickLoginButton() {
        clickElement(loginButton);
        System.out.println("✅ Clicked Log in button");
        waitForUrlContains("admin.shopify.com");
        return new AdminDashboardPage(driver);
    }
    
    /**
     * Complete password entry and login (enter password + click login)
     * @param password - Password
     * @return AdminDashboardPage object
     */
    public AdminDashboardPage loginWithPassword(String password) {
        enterPassword(password);
        return clickLoginButton();
    }
    
    /**
     * Click "Forgot password?" link
     */
    public void clickForgotPassword() {
        clickElement(forgotPasswordLink);
        System.out.println("✅ Clicked Forgot password link");
    }
    
    /**
     * Click "Change email" link
     * Returns EmailLoginPage object
     */
    public EmailLoginPage clickChangeEmail() {
        clickElement(changeEmailLink);
        System.out.println("✅ Clicked Change email link");
        return new EmailLoginPage(driver);
    }
    
    /**
     * Toggle password visibility (show/hide)
     */
    public void togglePasswordVisibility() {
        clickElement(showPasswordButton);
        System.out.println("✅ Toggled password visibility");
    }
    
    /**
     * Get displayed email on password page
     * @return Email address as string
     */
    public String getDisplayedEmail() {
        return displayedEmail.getText();
    }
    
    /**
     * Verify Password Login page is displayed
     */
    public boolean isPasswordLoginPageDisplayed() {
        return isElementDisplayed(displayedEmail) ||
               isElementDisplayed(passwordInputField) ||
               isElementDisplayed(showPasswordButton);
    }
}
