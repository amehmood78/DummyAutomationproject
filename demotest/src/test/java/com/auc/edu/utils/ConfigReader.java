package com.auc.edu.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {


    private static Properties properties;

    // Static block runs once when the class is first loaded
    static {
        // Load the config.properties file
        try {
            FileInputStream file = new FileInputStream(
                "src/test/resources/config.properties"
            );
           // Create a Properties object and load the file
            properties = new Properties();
            // Load the properties from the file
            // Load the properties from the file
            properties.load(file);
            // Close the file input stream
            file.close();
        }
        // Handle exceptions if the file is not found or cannot be read 
        catch (IOException e) {
            throw new RuntimeException("❌ config.properties not found! " + e.getMessage());
        }
    }

    // Get any value by key
    public static String get(String key) {
        return properties.getProperty(key);
    }

    // Convenience methods for common keys
    public static String getBrowser()      { return get("browser"); }
    // Note: Implicit and Explicit wait values are stored as strings in the properties file, so we need to parse them to integers
    public static String getUrl()          { return get("url"); }
    // Convert the string value of implicit.wait to an integer
    public static int getImplicitWait()    { return Integer.parseInt(properties.getProperty("implicit.wait").trim()); }
    // Convert the string value of explicit.wait to an integer
    public static int getExplicitWait()    { return Integer.parseInt(properties.getProperty("explicit.wait").trim()); }
}



