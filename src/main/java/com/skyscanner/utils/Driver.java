package com.skyscanner.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

/**
 * WebDriver manager using the Singleton Design Pattern.
 * Ensures only one WebDriver instance per thread using ThreadLocal
 * to support parallel test execution.
 */
public final class Driver {

    private static final Logger logger = LogManager.getLogger(Driver.class);

    private static final ThreadLocal<WebDriver> driverPool = new ThreadLocal<>();

    private Driver() {
        // Private constructor to prevent instantiation
    }

    /**
     * Returns the WebDriver instance for the current thread.
     * Initializes a new driver if none exists.
     *
     * @return the WebDriver instance
     */
    public static WebDriver getDriver() {
        if (driverPool.get() == null) {
            driverPool.set(createDriver());
        }
        return driverPool.get();
    }

    /**
     * Creates a new WebDriver instance based on configuration.
     *
     * @return the configured WebDriver
     */
    private static WebDriver createDriver() {
        String browser = ConfigReader.getBrowser().toLowerCase();
        boolean headless = ConfigReader.isHeadless();

        logger.info("Initializing {} browser (headless: {})", browser, headless);

        WebDriver driver;

        switch (browser) {
            case "chrome":
                driver = createChromeDriver(headless);
                break;

            case "firefox":
                driver = createFirefoxDriver(headless);
                break;

            default:
                throw new RuntimeException(
                        "Unsupported browser: " + browser +
                                ". Supported browsers: chrome, firefox"
                );
        }

        configureDriver(driver);
        return driver;
    }

    /**
     * Creates a Chrome WebDriver with appropriate options.
     *
     * @param headless whether to run in headless mode
     * @return the Chrome WebDriver
     */
    private static WebDriver createChromeDriver(boolean headless) {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }

        return new ChromeDriver(options);
    }

    /**
     * Creates a Firefox WebDriver with appropriate options.
     *
     * @param headless whether to run in headless mode
     * @return the Firefox WebDriver
     */
    private static WebDriver createFirefoxDriver(boolean headless) {
        WebDriverManager.firefoxdriver().setup();

        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        if (headless) {
            options.addArguments("--headless");
            options.addArguments("--window-size=1920,1080");
        }

        return new FirefoxDriver(options);
    }

    /**
     * Applies common driver configuration.
     *
     * @param driver the WebDriver to configure
     */
    private static void configureDriver(WebDriver driver) {
        // Set implicit wait (default 0 as per config)
        int implicitWait = ConfigReader.getIntProperty("implicit.wait");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

        // Set page load timeout
        int timeout = ConfigReader.getTimeout();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(timeout));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(timeout));
    }

    /**
     * Closes the WebDriver instance for the current thread
     * and removes it from the pool.
     */
    public static void closeDriver() {
        WebDriver driver = driverPool.get();
        if (driver != null) {
            logger.info("Closing WebDriver instance");
            driver.quit();
            driverPool.remove();
        }
    }
}