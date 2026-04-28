
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * AdminDashboardPage - Page Object for Shopify Admin Dashboard
 * URL: https://admin.shopify.com/store/[store-name]
 */
public class AdminDashboardPage extends BasePage {
    
    // Left Navigation Menu Locators
    @FindBy(linkText = "Home")
    private WebElement homeLink;
    
    @FindBy(linkText = "Orders")
    private WebElement ordersLink;
    
    @FindBy(linkText = "Products")
    private WebElement productsLink;
    
    @FindBy(linkText = "Customers")
    private WebElement customersLink;
    
    @FindBy(linkText = "Marketing")
    private WebElement marketingLink;
    
    @FindBy(linkText = "Discounts")
    private WebElement discountsLink;
    
    @FindBy(linkText = "Content")
    private WebElement contentLink;
    
    @FindBy(linkText = "Markets")
    private WebElement marketsLink;
    
    @FindBy(linkText = "Analytics")
    private WebElement analyticsLink;
    
    @FindBy(linkText = "Online Store")
    private WebElement onlineStoreLink;
    
    @FindBy(linkText = "Settings")
    private WebElement settingsLink;
    
    // Top Bar Locators
    @FindBy(css = "input[placeholder='Search']")
    private WebElement searchBox;
    
    @FindBy(css = "button[aria-label='Notifications']")
    private WebElement notificationsIcon;
    
    @FindBy(css = "button[aria-label*='store']")
    private WebElement storeSelector;
    
    // Main Content Area
    @FindBy(xpath = "//h1[contains(text(), 'Good morning') or contains(text(), 'Good afternoon') or contains(text(), 'Good evening')]")
    private WebElement greetingHeading;
    
    @FindBy(css = "input[placeholder*='Ask anything']")
    private WebElement aiAssistantInput;
    
    // Constructor
    public AdminDashboardPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    // Page Actions - Navigation Menu
    
    /**
     * Click on Home link
     */
    public void clickHome() {
        clickElement(homeLink);
        System.out.println("✅ Navigated to Home");
    }
    
    /**
     * Click on Orders link
     */
    public void clickOrders() {
        clickElement(ordersLink);
        System.out.println("✅ Navigated to Orders");
    }
    
    /**
     * Click on Products link
     */
    public void clickProducts() {
        clickElement(productsLink);
        System.out.println("✅ Navigated to Products");
    }
    
    /**
     * Click on Customers link
     */
    public void clickCustomers() {
        clickElement(customersLink);
        System.out.println("✅ Navigated to Customers");
    }
    
    /**
     * Click on Marketing link
     */
    public void clickMarketing() {
        clickElement(marketingLink);
        System.out.println("✅ Navigated to Marketing");
    }
    
    /**
     * Click on Discounts link
     */
    public void clickDiscounts() {
        clickElement(discountsLink);
        System.out.println("✅ Navigated to Discounts");
    }
    
    /**
     * Click on Content link
     */
    public void clickContent() {
        clickElement(contentLink);
        System.out.println("✅ Navigated to Content");
    }
    
    /**
     * Click on Analytics link
     */
    public void clickAnalytics() {
        clickElement(analyticsLink);
        System.out.println("✅ Navigated to Analytics");
    }
    
    /**
     * Click on Settings link
     */
    public void clickSettings() {
        clickElement(settingsLink);
        System.out.println("✅ Navigated to Settings");
    }
    
    // Top Bar Actions
    
    /**
     * Perform search in admin dashboard
     * @param searchQuery - Text to search
     */
    public void performSearch(String searchQuery) {
        enterText(searchBox, searchQuery);
        System.out.println("✅ Searched for: " + searchQuery);
    }
    
    /**
     * Click on Notifications icon
     */
    public void clickNotifications() {
        clickElement(notificationsIcon);
        System.out.println("✅ Clicked Notifications");
    }
    
    // Verification Methods
    
    /**
     * Verify Admin Dashboard is loaded
     * @return true if dashboard is displayed
     */
    public boolean isAdminDashboardDisplayed() {
        return getCurrentUrl().contains("admin.shopify.com") && 
               isElementDisplayed(homeLink);
    }
    
    /**
     * Get greeting message
     * @return Greeting text (Good morning, etc.)
     */
    public String getGreetingMessage() {
        if (isElementDisplayed(greetingHeading)) {
            return greetingHeading.getText();
        }
        return "";
    }
    
    /**
     * Verify successful login by checking URL and page elements
     * @return true if logged in successfully
     */
    public boolean isLoginSuccessful() {
        return getCurrentUrl().contains("admin.shopify.com") && 
               getPageTitle().contains("Shopify") &&
               isElementDisplayed(homeLink);
    }
}
