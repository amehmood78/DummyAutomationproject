package com.auc.edu.testcases;

import com.auc.edu.utils.ExtentReportManager;
import com.auc.edu.utils.LoggerUtil;
import com.auc.edu.utils.ScreenshotUtil;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.extension.AfterAllCallback;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.WebDriver;

import java.util.Optional;

public class ScreenshotExtension
        implements TestWatcher, BeforeAllCallback, AfterAllCallback,
                   BeforeEachCallback, AfterEachCallback {

    private static final Logger log = LoggerUtil.getLogger(ScreenshotExtension.class);

    // ── Report lifecycle ────────────────────────────────────────────────────

    @Override
    public void beforeAll(ExtensionContext context) {
        ExtentReportManager.initReports();
    }

    @Override
    public void afterAll(ExtensionContext context) {
        ExtentReportManager.flushReports();
    }

    // ── Per-test setup ──────────────────────────────────────────────────────

    @Override
    public void beforeEach(ExtensionContext context) {
        String testName = context.getDisplayName();
        ExtentReportManager.createTest(testName);
        log.info("📝 Report node created for: {}", testName);
    }

    // ── Screenshot + driver quit ────────────────────────────────────────────

    @Override
    public void afterEach(ExtensionContext context) {
        Optional<Object> testInstance = context.getTestInstance();

        if (testInstance.isPresent() && testInstance.get() instanceof BaseTest) {
            BaseTest baseTest = (BaseTest) testInstance.get();
            WebDriver driver  = baseTest.driver;

            if (driver != null) {
                Optional<Throwable> exception = context.getExecutionException();

                if (exception.isPresent()) {
                    // Test FAILED - take screenshot and log to report
                    String testName = context.getTestMethod()
                            .map(m -> m.getName())
                            .orElse("unknown_test");

                    log.warn("❌ Test FAILED - taking screenshot: {}", testName);
                    String screenshotPath = ScreenshotUtil.takeScreenshot(driver, testName);
                    log.warn("📸 Screenshot saved at: {}", screenshotPath);

                    // Attach screenshot to report
                    ExtentTest test = ExtentReportManager.getTest();
                    if (test != null && screenshotPath != null) {
                        try {
                            test.fail("Test failed: " + exception.get().getMessage(),
                                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
                        } catch (Exception e) {
                            test.fail("Test failed: " + exception.get().getMessage());
                            log.error("Could not attach screenshot to report: {}", e.getMessage());
                        }
                    }
                }

                // Quit driver regardless of pass/fail
                baseTest.quitDriver();
            }
        }
    }

    // ── TestWatcher - log final status to report ────────────────────────────

    @Override
    public void testSuccessful(ExtensionContext context) {
        log.info("✅ Test PASSED: {}", context.getDisplayName());
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.pass("Test passed successfully ✅");
        }
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        log.warn("❌ Test FAILED: {}", context.getDisplayName());
        // Screenshot and report logging already handled in afterEach
    }

    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {
        log.info("⏭️ Test SKIPPED: {}", context.getDisplayName());
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.skip("Test skipped: " + reason.orElse("No reason provided"));
        }
    }
}