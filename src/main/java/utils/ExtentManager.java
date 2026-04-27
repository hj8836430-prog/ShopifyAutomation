package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ExtentManager {

    private static ExtentReports extent;
    private static final String REPORT_FOLDER = "target/extent-report";
    private static final String REPORT_FILE = "target/extent-report/ShopifyAutomationExtentReport.html";

    private ExtentManager() {
        // Utility class
    }

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            createReportDirectory();
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_FILE);
            sparkReporter.config().setDocumentTitle("Shopify Automation Test Report");
            sparkReporter.config().setReportName("Shopify Automation Extent Report");
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setTimelineEnabled(true);

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Framework", "TestNG");
        }
        return extent;
    }

    private static void createReportDirectory() {
        try {
            Path reportPath = Paths.get(REPORT_FOLDER);
            if (!Files.exists(reportPath)) {
                Files.createDirectories(reportPath);
            }
        } catch (Exception e) {
            throw new RuntimeException("Unable to create Extent report directory", e);
        }
    }
}
