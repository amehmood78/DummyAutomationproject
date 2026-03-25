package com.auc.edu.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Utility class to provide a shared Logger instance.
 * Usage in any class:
 *   private static final Logger log = LoggerUtil.getLogger(YourClassName.class);
 */
public class LoggerUtil {

    // Private constructor - this is a utility class, no need to instantiate it
    private LoggerUtil() {}

    /**
     * Returns a Logger for the given class.
     * @param clazz the class requesting the logger
     * @return Logger instance
     */
    public static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }
}
