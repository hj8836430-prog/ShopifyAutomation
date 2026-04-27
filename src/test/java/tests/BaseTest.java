package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.StoreLoginPage;
import utils.DriverManager;

/**
 * BaseTest - Common setup and teardown for all TestNG tests
 */
public class BaseTest {

    protected WebDriver driver;
    protected StoreLoginPage storeLoginPage;

    @BeforeMethod
    public void baseSetup() {
        driver = DriverManager.initializeDriver("chrome");
        storeLoginPage = new StoreLoginPage(driver);

        System.out.println("\n========================================");
        System.out.println("🚀 Starting Test: " + getClass().getSimpleName());
        System.out.println("========================================\n");
    }

    @AfterMethod
    public void baseTeardown() {
        System.out.println("\n========================================");
        System.out.println("🏁 Test Execution Completed: " + getClass().getSimpleName());
        System.out.println("========================================\n");
        DriverManager.quitDriver();
    }
}
