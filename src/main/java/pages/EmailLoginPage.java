package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * EmailLoginPage - Page Object for Email Entry Page
 * URL: https://accounts.shopify.com/lookup
 */
public class EmailLoginPage extends BasePage {
    
    // Locators
    @FindBy(css = "input[name='account[email]']")
    private WebElement emailInputField;
    
    @FindBy(css = "input[type='email']")
    private WebElement emailInputFieldAlternate;
    
    @FindBy(xpath = "//input[@type='email' or @name='email']")
    private WebElement emailField;
    
    @FindBy(css = "button[type='submit'][name='commit']")
    private WebElement continueWithEmailButton;

    @FindBy(css = "input[name='account[email]']")
    private WebElement emailFieldDirect;
    
    @FindBy(linkText = "Sign in with passkey")
    private WebElement signInWithPasskeyLink;

    // Get started link - locators removed as per requirement (New to Shopify option should not be used)
    // @FindBy(linkText = "Get started")
    // private WebElement getStartedLink;
    // @FindBy(css = "a[href*='get-started'], a[href*='signup'], a[href*='register']")
    // private WebElement getStartedLinkAlternate;
    
    @FindBy(css = "button[aria-label*='Apple']")
    private WebElement appleLoginButton;
    
    @FindBy(css = "button[aria-label*='Facebook']")
    private WebElement facebookLoginButton;
    
    @FindBy(css = "button[aria-label*='Google']")
    private WebElement googleLoginButton;
    
    // Constructor
    public EmailLoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    // Page Actions
    
    /**
     * Enter email address in email field
     * @param email - Email address to enter
     */
    public void enterEmail(String email) {
        WebElement emailElement = emailField;
        if (!isElementDisplayed(emailElement)) {
            emailElement = emailFieldDirect;
        }
        if (!isElementDisplayed(emailElement)) {
            emailElement = emailInputFieldAlternate;
        }
        enterText(emailElement, email);
        System.out.println("✅ Entered email: " + email);
    }
    
    /**
     * Click "Continue with email" button
     * Returns PasswordLoginPage object
     */
    public PasswordLoginPage clickContinueWithEmail() {
        WebElement buttonToClick = null;

        // Strategy 1: Primary submit button (Shopify's standard)
        try {
            buttonToClick = waitForElement(By.cssSelector("button[type='submit'][name='commit']"));
            if (buttonToClick != null && buttonToClick.isDisplayed()) {
                System.out.println("✅ Found continue button: button[type='submit'][name='commit']");
            }
        } catch (Exception e) {
            // Strategy 2: Try by button text
            try {
                buttonToClick = waitForElement(By.xpath("//button[contains(text(), 'Continue with email') or contains(text(), 'Log in')]"));
                System.out.println("✅ Found continue button by text");
            } catch (Exception ex) {
                // Strategy 3: Fallback to generic submit
                try {
                    buttonToClick = waitForElement(By.cssSelector("button[type='submit']"));
                    System.out.println("✅ Found submit button (fallback)");
                } catch (Exception ex2) {
                    System.out.println("⚠️ Continue button not found with standard locators");
                }
            }
        }

        if (buttonToClick != null) {
            clickElement(buttonToClick);
            System.out.println("✅ Clicked Continue with email button");
        } else {
            throw new RuntimeException("Continue with email button not found - URL: " + driver.getCurrentUrl());
        }

        // Wait for navigation to password page
        try {
            System.out.println("⏳ Waiting for password page (up to 30 seconds)...");
            wait.until(ExpectedConditions.urlContains("/login"));
            System.out.println("✅ Navigated to password page");
        } catch (Exception e) {
            System.out.println("⚠️ URL still at: " + driver.getCurrentUrl());
            String pageSource = driver.getPageSource();
            if (pageSource.contains("recaptcha") || pageSource.contains("captcha")) {
                System.out.println("⚠️ CAPTCHA detected! Manual solve may be required.");
            }
        }

        return new PasswordLoginPage(driver);
    }
    
    /**
     * Complete email entry flow (enter email + click continue)
     * @param email - Email address
     * @return PasswordLoginPage object
     */
    public PasswordLoginPage loginWithEmail(String email) {
        enterEmail(email);
        return clickContinueWithEmail();
    }

    /**
     * Click Sign in with passkey
     */
    public void clickSignInWithPasskey() {
        clickElement(signInWithPasskeyLink);
        System.out.println("✅ Clicked Sign in with passkey");
    }
    
    /**
     * Click Apple login button
     */
    public void clickAppleLogin() {
        clickElement(appleLoginButton);
        System.out.println("✅ Clicked Apple login");
    }
    
    /**
     * Click Facebook login button
     */
    public void clickFacebookLogin() {
        clickElement(facebookLoginButton);
        System.out.println("✅ Clicked Facebook login");
    }
    
    /**
     * Click Google login button
     * Use this to login with Google account
     * @return PasswordLoginPage object
     */
    public PasswordLoginPage clickGoogleLogin() {
        clickElement(googleLoginButton);
        System.out.println("✅ Clicked Continue with Google button");
        System.out.println("⏳ Waiting for password page or Google login...");
        try {
            wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("/login"),
                ExpectedConditions.urlContains("accounts.google.com")
            ));
            if (driver.getCurrentUrl().contains("accounts.google.com")) {
                System.out.println("✅ Redirected to Google login");
            } else {
                System.out.println("✅ Navigated to password page");
            }
        } catch (Exception e) {
            System.out.println("⚠️ URL: " + driver.getCurrentUrl());
        }
        return new PasswordLoginPage(driver);
    }
    
    /**
     * Verify Email Login page is displayed
     */
    public boolean isEmailLoginPageDisplayed() {
        return getPageTitle().contains("Log in");
    }
}
