package com.auc.edu.utils;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    private static final Logger log = LoggerUtil.getLogger(ScreenshotUtil.class);

    // Private constructor - utility class, no instantiation needed
    private ScreenshotUtil() {}

    /**
     * Takes a screenshot and saves it to src/test/resources/screenshots/
     * @param driver   the WebDriver instance
     * @param testName the name of the test (used in filename)
     * @return the full path of the saved screenshot, or null if it failed
     */
    public static String takeScreenshot(WebDriver driver, String testName) {
        // Generate a timestamp so screenshots don't overwrite each other
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        String fileName  = testName + "_" + timestamp + ".png";
        String filePath  = "src/test/resources/screenshots/" + fileName;

        try {
            // Cast driver to TakesScreenshot and capture
            File srcFile  = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);

            // Copy screenshot to destination
            FileUtils.copyFile(srcFile, destFile);
            log.info("📸 Screenshot saved: {}", filePath);
            return filePath;

        } catch (IOException e) {
            log.error("❌ Failed to save screenshot for test '{}': {}", testName, e.getMessage());
            return null;
        }
    }
}