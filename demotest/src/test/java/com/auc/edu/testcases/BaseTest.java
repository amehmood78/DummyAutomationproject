package com.auc.edu.testcases;

import com.auc.edu.utils.ConfigReader;
import com.auc.edu.utils.LoggerUtil;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    // Flag: ScreenshotExtension sets this to true after it handles driver quit
    protected boolean driverQuitHandled = false;

    private static final Logger log = LoggerUtil.getLogger(BaseTest.class);

    @BeforeEach
    public void setUp(TestInfo testInfo) {
        driverQuitHandled = false;
        log.info("========== TEST STARTING: {} ==========", testInfo.getDisplayName());
        log.info("Initializing Chrome browser...");

        String browser = ConfigReader.getBrowser();
        log.info("Browser configured as: {}", browser);

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
            log.info("ChromeDriver started successfully");
        } else {
            log.warn("Unsupported browser '{}', defaulting to Chrome", browser);
            driver = new ChromeDriver();
        }

        int implicitWait = ConfigReader.getImplicitWait();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        log.info("Implicit wait set to {} seconds", implicitWait);

        int explicitWait = ConfigReader.getExplicitWait();
        wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
        log.info("Explicit wait set to {} seconds", explicitWait);

        String url = ConfigReader.getUrl();
        driver.get(url);
        log.info("Navigated to URL: {}", url);

        driver.manage().window().maximize();
        log.info("Browser window maximized");
    }

    public void quitDriver() {
        if (driver != null) {
            log.info("Closing browser...");
            driver.quit();
            driver = null;
            driverQuitHandled = true;
            log.info("Browser closed successfully");
        }
        log.info("========== TEST FINISHED ==========\n");
    }

    // @AfterEach
    // public void tearDown() {
    //     // Only quit driver if ScreenshotExtension hasn't already handled it
    //     if (!driverQuitHandled && driver != null) {
    //         quitDriver();
    //     }
    }