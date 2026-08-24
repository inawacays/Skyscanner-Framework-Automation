package com.skyscanner.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Utility class for centralized logging.
 * Provides a consistent way to obtain loggers across the framework.
 */
public final class LoggerUtils {

    private LoggerUtils() {
        // Private constructor to prevent instantiation
    }

    /**
     * Returns a logger for the given class.
     *
     * @param clazz the class to get a logger for
     * @return the Logger instance
     */
    public static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }

    /**
     * Returns a logger for the given name.
     *
     * @param name the logger name
     * @return the Logger instance
     */
    public static Logger getLogger(String name) {
        return LogManager.getLogger(name);
    }
}