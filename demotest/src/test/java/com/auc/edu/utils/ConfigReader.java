package com.auc.edu.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Reads values from config.properties file.
 * All test configuration lives in one place — easy to change.
 */
public class ConfigReader {

    private static Properties properties;

    static {
        try {
            FileInputStream file = new FileInputStream(
                "src/test/resources/config.properties"
            );
            properties = new Properties();
            properties.load(file);
            file.close();
        } catch (IOException e) {
            throw new RuntimeException("❌ config.properties not found! " + e.getMessage());
        }
    }

    // Get any value by key
    public static String get(String key) {
        return properties.getProperty(key);
    }

    // --- Convenience methods ---

    public static String getBrowser() {
        return get("browser");
    }

    public static String getUrl() {
        return get("url");
    }

    public static int getImplicitWait() {
        return Integer.parseInt(properties.getProperty("implicit.wait").trim());
    }

    public static int getExplicitWait() {
        return Integer.parseInt(properties.getProperty("explicit.wait").trim());
    }

    /**
     * Returns true if headless=true in config.properties
     * Headless = browser runs invisibly (no window opens)
     */
    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("headless"));
    }
    public static String getApiBaseUrl() {
    return get("api.base.url");
}
}