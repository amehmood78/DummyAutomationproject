package com.auc.edu.testcases;

import com.auc.edu.utils.ConfigReader;
import com.auc.edu.utils.LoggerUtil;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    private static final Logger log = LoggerUtil.getLogger(BaseTest.class);

    @BeforeEach
    public void setUp(TestInfo testInfo) {
        log.info("========== TEST STARTING: {} ==========", testInfo.getDisplayName());

        // Read from environment variable first (used by GitHub Actions CI/CD)
        // If not set, fall back to config.properties (used for local runs)
        String browser = System.getenv("BROWSER") != null
                       ? System.getenv("BROWSER")
                       : ConfigReader.getBrowser();

        boolean headless = System.getenv("HEADLESS") != null
                         ? Boolean.parseBoolean(System.getenv("HEADLESS"))
                         : ConfigReader.isHeadless();

        log.info("Browser: {} | Headless: {}", browser, headless);
        log.info("Source: {}", System.getenv("BROWSER") != null ? "Environment Variable (CI/CD)" : "config.properties (Local)");

        driver = createDriver(browser, headless);

        int implicitWait = ConfigReader.getImplicitWait();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        log.info("Implicit wait: {} seconds", implicitWait);

        int explicitWait = ConfigReader.getExplicitWait();
        wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
        log.info("Explicit wait: {} seconds", explicitWait);

        String url = ConfigReader.getUrl();
        driver.get(url);
        log.info("Navigated to: {}", url);

        if (!headless) {
            driver.manage().window().maximize();
            log.info("Window maximized");
        }
    }

    private WebDriver createDriver(String browser, boolean headless) {
        switch (browser.toLowerCase()) {

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (headless) {
                    firefoxOptions.addArguments("--headless");
                    log.info("Firefox running in headless mode");
                }
                log.info("Starting FirefoxDriver...");
                return new FirefoxDriver(firefoxOptions);

            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                if (headless) {
                    edgeOptions.addArguments("--headless");
                    log.info("Edge running in headless mode");
                }
                log.info("Starting EdgeDriver...");
                return new EdgeDriver(edgeOptions);

            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) {
                    chromeOptions.addArguments("--headless=new");
                    chromeOptions.addArguments("--window-size=1920,1080");
                    chromeOptions.addArguments("--no-sandbox");
                    chromeOptions.addArguments("--disable-dev-shm-usage");
                    log.info("Chrome running in headless mode");
                }
                log.info("Starting ChromeDriver...");
                return new ChromeDriver(chromeOptions);
        }
    }

    public void quitDriver() {
        if (driver != null) {
            log.info("Closing browser...");
            driver.quit();
            driver = null;
            log.info("Browser closed");
        }
        log.info("========== TEST FINISHED ==========\n");
    }
}