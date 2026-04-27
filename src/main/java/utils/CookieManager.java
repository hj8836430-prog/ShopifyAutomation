package utils;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import java.io.*;
import java.util.Set;

/**
 * CookieManager - Save and load browser cookies to bypass login
 */
public class CookieManager {
    
    private static final String COOKIE_FILE = "shopify_cookies.data";
    
    /**
     * Save cookies to file after manual login
     * @param driver WebDriver instance
     */
    public static void saveCookies(WebDriver driver) {
        try {
            File file = new File(COOKIE_FILE);
            FileWriter fileWriter = new FileWriter(file);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            
            Set<Cookie> cookies = driver.manage().getCookies();
            for (Cookie cookie : cookies) {
                bufferedWriter.write(
                    cookie.getName() + ";" +
                    cookie.getValue() + ";" +
                    cookie.getDomain() + ";" +
                    cookie.getPath() + ";" +
                    cookie.getExpiry() + ";" +
                    cookie.isSecure()
                );
                bufferedWriter.newLine();
            }
            
            bufferedWriter.close();
            fileWriter.close();
            System.out.println("✅ Cookies saved to: " + COOKIE_FILE);
            
        } catch (Exception e) {
            System.out.println("❌ Error saving cookies: " + e.getMessage());
        }
    }
    
    /**
     * Load cookies from file and add to browser
     * @param driver WebDriver instance
     */
    public static void loadCookies(WebDriver driver) {
        try {
            File file = new File(COOKIE_FILE);
            if (!file.exists()) {
                System.out.println("⚠️  Cookie file not found: " + COOKIE_FILE);
                return;
            }
            
            FileReader fileReader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] cookieData = line.split(";");
                
                if (cookieData.length >= 6) {
                    Cookie.Builder cookieBuilder = new Cookie.Builder(
                        cookieData[0],  // name
                        cookieData[1]   // value
                    );
                    
                    cookieBuilder.domain(cookieData[2]);  // domain
                    cookieBuilder.path(cookieData[3]);    // path
                    
                    // Add expiry if not null
                    if (!cookieData[4].equals("null")) {
                        // Note: Cookie expiry handling may need adjustment
                        // based on your Selenium version
                    }
                    
                    if (cookieData[5].equals("true")) {
                        cookieBuilder.isSecure(true);
                    }
                    
                    driver.manage().addCookie(cookieBuilder.build());
                }
            }
            
            bufferedReader.close();
            fileReader.close();
            System.out.println("✅ Cookies loaded from: " + COOKIE_FILE);
            
        } catch (Exception e) {
            System.out.println("❌ Error loading cookies: " + e.getMessage());
        }
    }
    
    /**
     * Check if cookie file exists
     * @return true if cookies are saved
     */
    public static boolean areCookiesSaved() {
        File file = new File(COOKIE_FILE);
        return file.exists();
    }
    
    /**
     * Delete saved cookies
     */
    public static void deleteCookies() {
        File file = new File(COOKIE_FILE);
        if (file.exists()) {
            file.delete();
            System.out.println("✅ Cookies deleted");
        }
    }
}