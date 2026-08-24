package com.skyscanner.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Utility class for reading configuration properties.
 * Loads properties from config.properties file and supports
 * system property overrides (e.g., -Dbrowser=firefox).
 */
public final class ConfigReader {

    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static final Properties properties = new Properties();
    private static final String CONFIG_FILE = "config.properties";

    static {
        loadProperties();
    }

    private ConfigReader() {
        // Private constructor to prevent instantiation
    }

    /**
     * Loads properties from the config file.
     */
    private static void loadProperties() {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream(CONFIG_FILE)) {

            if (input == null) {
                throw new RuntimeException(
                        "Unable to find " + CONFIG_FILE + " in classpath."
                );
            }

            properties.load(input);
            logger.info("Configuration file '{}' loaded successfully.", CONFIG_FILE);

        } catch (IOException e) {
            logger.error("Failed to load configuration file: {}", CONFIG_FILE, e);
            throw new RuntimeException(
                    "Failed to load configuration file: " + CONFIG_FILE, e
            );
        }
    }

    /**
     * Retrieves a property value by key.
     * System properties take precedence over file properties.
     *
     * @param key the property key
     * @return the property value, or null if not found
     */
    public static String getProperty(String key) {
        // System property override takes precedence
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isEmpty()) {
            return systemValue;
        }
        return properties.getProperty(key);
    }

    /**
     * Retrieves a property value by key with a default fallback.
     *
     * @param key          the property key
     * @param defaultValue the default value if key not found
     * @return the property value or default
     */
    public static String getProperty(String key, String defaultValue) {
        String value = getProperty(key);
        return (value == null || value.isEmpty()) ? defaultValue : value;
    }

    /**
     * Retrieves a boolean property value.
     *
     * @param key the property key
     * @return the boolean value
     */
    public static boolean getBooleanProperty(String key) {
        return Boolean.parseBoolean(getProperty(key, "false"));
    }

    /**
     * Retrieves an integer property value.
     *
     * @param key the property key
     * @return the integer value
     */
    public static int getIntProperty(String key) {
        try {
            return Integer.parseInt(getProperty(key, "0"));
        } catch (NumberFormatException e) {
            logger.error("Invalid integer value for property '{}'", key, e);
            throw new RuntimeException(
                    "Invalid integer value for property: " + key, e
            );
        }
    }

    /**
     * Retrieves the application base URL.
     *
     * @return the base URL
     */
    public static String getUrl() {
        return getProperty("url");
    }

    /**
     * Retrieves the configured browser.
     *
     * @return the browser name
     */
    public static String getBrowser() {
        return getProperty("browser", "chrome");
    }

    /**
     * Checks if headless mode is enabled.
     *
     * @return true if headless mode is enabled
     */
    public static boolean isHeadless() {
        return getBooleanProperty("headless");
    }

    /**
     * Retrieves the default timeout in seconds.
     *
     * @return the timeout in seconds
     */
    public static int getTimeout() {
        return getIntProperty("timeout");
    }
}