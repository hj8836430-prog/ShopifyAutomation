package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * StoreLoginPage - Page Object for Shopify Store Login Landing Page
 * URL: https://www.shopify.com/in/store-login
 */
public class StoreLoginPage extends BasePage {
    
    // Locators using @FindBy annotation
    @FindBy(linkText = "Log in")
    private WebElement loginButton;
    
    @FindBy(linkText = "Start for free")
    private WebElement startFreeTrialButton;
    
    @FindBy(css = "a[href*='/login']")
    private WebElement topNavLoginLink;
    
    // Constructor
    public StoreLoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    // Page Actions/Methods
    
    /**
     * Navigate to Store Login page
     */
    public void navigateToStoreLogin() {
        driver.get("https://www.shopify.com/in/store-login");
        System.out.println("✅ Navigated to: " + getPageTitle());
    }
    
    /**
     * Click on main "Log in" button
     * Returns EmailLoginPage object
     */
    public EmailLoginPage clickLoginButton() {
        clickElement(loginButton);
        System.out.println("✅ Clicked on Log in button");
        return new EmailLoginPage(driver);
    }
    
    /**
     * Click on "Start for free" button
     */
    public void clickStartFreeTrialButton() {
        clickElement(startFreeTrialButton);
        System.out.println("✅ Clicked on Start for free button");
    }
    
    /**
     * Verify Store Login page is loaded
     */
    public boolean isStoreLoginPageDisplayed() {
        return getPageTitle().contains("Shopify Log in");
    }
}
