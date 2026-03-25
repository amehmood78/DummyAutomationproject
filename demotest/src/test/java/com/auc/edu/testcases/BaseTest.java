package com.auc.edu.testcases;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import com.auc.edu.utils.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

     // Protected = accessible by all child test classes
    protected WebDriver driver;
    protected WebDriverWait wait;


    // BaseTest will handle all the setup and teardown for our tests
    @BeforeEach
    public void setUp() {
        // 1. Read browser from config.properties
        String browser = ConfigReader.getBrowser();

        // 2. Launch the correct browser using WebDriverManager
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            // Note: WebDriverManager automatically handles driver binaries, so no need to set system property manually
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
            // Note: WebDriverManager automatically handles driver binaries, so no need to set system property manually
        } else {
            throw new RuntimeException("❌ Browser not supported: " + browser);
        }

        // 3. Apply settings from config.properties
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(
            Duration.ofSeconds(ConfigReader.getImplicitWait())
        );

        // 4. Set up Explicit Wait (used for specific element waits)
        wait = new WebDriverWait(driver,
            Duration.ofSeconds(ConfigReader.getExplicitWait())
        );

        // 5. Navigate to URL from config.properties
        driver.get(ConfigReader.getUrl());
        // 6. Print out the browser and URL for verification
        System.out.println("✅ Browser launched: " + browser);
        System.out.println("✅ Navigated to: " + ConfigReader.getUrl());
    }
// After each test, we want to close the browser to clean up resources
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("✅ Browser closed.");
        }
    }

}
