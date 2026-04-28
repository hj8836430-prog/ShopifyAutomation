package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * EmailLoginPage - Page Object for Email Entry Page (FIXED VERSION)
 * URL: https://accounts.shopify.com/lookup
 */
public class EmailLoginPage extends BasePage {

    // Locators
    @FindBy(css = "input[type='email']")
    private WebElement emailField;

    @FindBy(name = "commit")
    private WebElement continueButton;

    // Constructor
    public EmailLoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Enter email address in email field
     */
    public void enterEmail(String email) {
        WebElement emailElement = null;

        // Try multiple strategies
        try {
            emailElement = waitForElement(By.cssSelector("input[type='email']"));
        } catch (Exception e) {
            try {
                emailElement = waitForElement(By.name("account[email]"));
            } catch (Exception ex) {
                emailElement = waitForElement(By.id("account_email"));
            }
        }

        enterText(emailElement, email);
        System.out.println("✅ Entered email: " + email);

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * Click Continue button with CAPTCHA detection
     */
    public PasswordLoginPage clickContinueWithEmail() {
        WebElement buttonToClick = null;

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("🔍 Looking for Continue button...");

        // Strategy 1: By name (most reliable)
        try {
            buttonToClick = driver.findElement(By.name("commit"));
            System.out.println("✅ Found button: name='commit'");
        } catch (Exception e) {
            // Strategy 2: By type
            try {
                buttonToClick = waitForElement(By.cssSelector("button[type='submit']"));
                System.out.println("✅ Found button: type='submit'");
            } catch (Exception ex) {
                // Strategy 3: By text
                buttonToClick = waitForElement(By.xpath("//button[contains(., 'Continue')]"));
                System.out.println("✅ Found button by text");
            }
        }

        // Click button
        System.out.println("🎯 Clicking Continue...");
        try {
            clickElement(buttonToClick);
        } catch (Exception e) {
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", buttonToClick);
        }
        System.out.println("✅ Clicked Continue");

        // Wait for navigation
        System.out.println("⏳ Waiting for password page...");

        int waited = 0;
        while (waited < 30) {
            try {
                Thread.sleep(1000);
                waited++;

                // Check if password page loaded
                if (driver.getCurrentUrl().contains("/login") ||
                    isElementDisplayed(By.cssSelector("input[type='password']"))) {
                    System.out.println("✅ Password page loaded!");
                    break;
                }

                // Check for CAPTCHA
                if (driver.getPageSource().contains("recaptcha") ||
                    driver.getPageSource().contains("captcha")) {
                    System.out.println("\n" + "=".repeat(60));
                    System.out.println("❌ CAPTCHA DETECTED!");
                    System.out.println("=".repeat(60));
                    System.out.println("💡 USE COOKIE-BASED LOGIN:");
                    System.out.println("   mvn test -Dtest=ShopifyLoginTest#manualCookieSave");
                    System.out.println("=".repeat(60) + "\n");

                    System.out.println("⏳ Waiting 90s for manual solve...");
                    Thread.sleep(90000);
                    break;
                }

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        return new PasswordLoginPage(driver);
    }

    /**
     * Complete email login flow
     */
    public PasswordLoginPage loginWithEmail(String email) {
        enterEmail(email);
        return clickContinueWithEmail();
    }

    public boolean isEmailLoginPageDisplayed() {
        return getPageTitle().contains("Log in");
    }
}
