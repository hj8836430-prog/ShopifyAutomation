package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

    private static final String SCREENSHOT_DIR = "target/extent-report/screenshots";

    private ScreenshotUtils() {
        // Utility class
    }

    public static String captureScreenshot(WebDriver driver, String testName) {
        try {
            createScreenshotDirectory();
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String screenshotName = testName + "_" + timestamp + ".png";
            Path destinationPath = Paths.get(SCREENSHOT_DIR, screenshotName);

            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(source, destinationPath.toFile());
            return destinationPath.toString();
        } catch (IOException | ClassCastException e) {
            throw new RuntimeException("Failed to capture screenshot for test: " + testName, e);
        }
    }

    private static void createScreenshotDirectory() {
        try {
            Path path = Paths.get(SCREENSHOT_DIR);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
            }
        } catch (IOException e) {
            throw new RuntimeException("Unable to create screenshot directory", e);
        }
    }
}
