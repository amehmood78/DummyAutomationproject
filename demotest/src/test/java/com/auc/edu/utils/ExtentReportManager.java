package com.auc.edu.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.logging.log4j.Logger;

/**
 * Manages the ExtentReports instance for the entire test run.
 * - Call initReports() once before all tests
 * - Call flushReports() once after all tests
 * - Use createTest() per test method
 */
public class ExtentReportManager {

    private static final Logger log = LoggerUtil.getLogger(ExtentReportManager.class);

    // Single shared ExtentReports instance for the whole test run
    private static ExtentReports extent;

    // Thread-safe storage of individual test nodes
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    // Private constructor - static utility class
    private ExtentReportManager() {}

    /**
     * Initializes the HTML report. Call once before all tests start.
     */
    public static void initReports() {
        // Absolute path so report is always found regardless of working directory
        String projectDir  = System.getProperty("user.dir");
        String reportPath  = projectDir + "/reports/ExtentReport.html";

        // SparkReporter creates the visual HTML file
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setDocumentTitle("Test Automation Report");
        sparkReporter.config().setReportName("DemoQA Text Box Tests");
        sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        // Add system info shown at top of report
        extent.setSystemInfo("Project",     "DummyAutomationProject");
        extent.setSystemInfo("Browser",     "Chrome");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("Author",      "Automation Tester");

        log.info("📊 Extent Report initialized at: {}", reportPath);
    }

    /**
     * Creates a new test node in the report for one test method.
     * @param testName the display name of the test
     */
    public static void createTest(String testName) {
        ExtentTest test = extent.createTest(testName);
        testThread.set(test);
        log.info("📝 Report test created: {}", testName);
    }

    /**
     * Returns the ExtentTest for the currently running test.
     */
    public static ExtentTest getTest() {
        return testThread.get();
    }

    /**
     * Writes the report to disk. Call once after all tests finish.
     */
    public static void flushReports() {
        if (extent != null) {
            extent.flush();
            log.info("📊 Extent Report saved to: reports/ExtentReport.html");
        }
    }
}