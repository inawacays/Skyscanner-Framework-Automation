package com.skyscanner.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Utility class for centralized explicit wait operations.
 * All synchronization logic is managed here to avoid duplication.
 */
public final class WaitUtils {

    private static final Logger logger = LogManager.getLogger(WaitUtils.class);

    private WaitUtils() {
        // Private constructor to prevent instantiation
    }

    /**
     * Creates a WebDriverWait instance with the configured timeout.
     *
     * @return the WebDriverWait instance
     */
    private static WebDriverWait getWait() {
        return new WebDriverWait(Driver.getDriver(),
                Duration.ofSeconds(ConfigReader.getTimeout()));
    }

    /**
     * Creates a WebDriverWait instance with a custom timeout.
     *
     * @param timeoutInSeconds the timeout in seconds
     * @return the WebDriverWait instance
     */
    private static WebDriverWait getWait(int timeoutInSeconds) {
        return new WebDriverWait(Driver.getDriver(),
                Duration.ofSeconds(timeoutInSeconds));
    }

    /**
     * Waits for an element to be visible.
     *
     * @param locator the element locator
     * @return the visible WebElement
     */
    public static WebElement waitForVisibility(By locator) {
        logger.debug("Waiting for visibility of element: {}", locator);
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Checks if an element is visible using a short timeout.
     * This is useful for quick existence checks without waiting the full timeout.
     *
     * @param locator the element locator
     * @return true if the element is visible within the short timeout
     */
    public static boolean isElementVisibleQuick(By locator) {
        logger.debug("Quick visibility check for element: {}", locator);
        try {
            WebDriverWait shortWait = new WebDriverWait(Driver.getDriver(),
                    Duration.ofSeconds(3));
            shortWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if any of multiple locators is visible using a short timeout.
     *
     * @param locators the element locators to check
     * @return true if any element is visible within the short timeout
     */
    public static boolean isAnyElementVisibleQuick(By... locators) {
        for (By locator : locators) {
            if (isElementVisibleQuick(locator)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Waits for an element to be visible.
     *
     * @param element the WebElement
     * @return the visible WebElement
     */
    public static WebElement waitForVisibility(WebElement element) {
        logger.debug("Waiting for visibility of element: {}", element);
        return getWait().until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Waits for an element to be clickable.
     *
     * @param locator the element locator
     * @return the clickable WebElement
     */
    public static WebElement waitForClickable(By locator) {
        logger.debug("Waiting for element to be clickable: {}", locator);
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Waits for an element to be clickable.
     *
     * @param element the WebElement
     * @return the clickable WebElement
     */
    public static WebElement waitForClickable(WebElement element) {
        logger.debug("Waiting for element to be clickable: {}", element);
        return getWait().until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Waits for an element to be present in the DOM.
     *
     * @param locator the element locator
     * @return the present WebElement
     */
    public static WebElement waitForPresence(By locator) {
        logger.debug("Waiting for presence of element: {}", locator);
        return getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Waits for an element to be invisible.
     *
     * @param locator the element locator
     * @return true if element becomes invisible
     */
    public static boolean waitForInvisibility(By locator) {
        logger.debug("Waiting for invisibility of element: {}", locator);
        return getWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Waits for all elements matching the locator to be visible.
     *
     * @param locator the element locator
     * @return the list of visible WebElements
     */
    public static List<WebElement> waitForAllVisible(By locator) {
        logger.debug("Waiting for all elements to be visible: {}", locator);
        return getWait().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    /**
     * Waits for an element to be selected.
     *
     * @param locator the element locator
     * @return true if element is selected
     */
    public static boolean waitForElementSelected(By locator) {
        logger.debug("Waiting for element to be selected: {}", locator);
        return getWait().until(ExpectedConditions.elementToBeSelected(locator));
    }

    /**
     * Waits for the page title to contain the given text.
     *
     * @param title the expected title text
     * @return true if title matches
     */
    public static boolean waitForTitleContains(String title) {
        logger.debug("Waiting for title to contain: {}", title);
        return getWait().until(ExpectedConditions.titleContains(title));
    }

    /**
     * Waits for the page URL to contain the given text.
     *
     * @param urlPart the expected URL fragment
     * @return true if URL matches
     */
    public static boolean waitForUrlContains(String urlPart) {
        logger.debug("Waiting for URL to contain: {}", urlPart);
        return getWait().until(ExpectedConditions.urlContains(urlPart));
    }

    /**
     * Waits for an alert to be present.
     *
     * @return the alert instance
     */
    public static org.openqa.selenium.Alert waitForAlert() {
        logger.debug("Waiting for alert to be present");
        return getWait().until(ExpectedConditions.alertIsPresent());
    }

    /**
     * Waits for a frame to be available and switches to it.
     *
     * @param locator the frame locator
     * @return the WebDriver instance
     */
    public static WebDriver waitForFrameAndSwitch(By locator) {
        logger.debug("Waiting for frame and switching: {}", locator);
        return getWait().until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
    }

    /**
     * Waits for an element to be stale (no longer attached to DOM).
     *
     * @param element the WebElement
     * @return true if element becomes stale
     */
    public static boolean waitForStaleness(WebElement element) {
        logger.debug("Waiting for element to become stale: {}", element);
        return getWait().until(ExpectedConditions.stalenessOf(element));
    }

    /**
     * Waits for the page to be fully loaded by checking document.readyState.
     */
    public static void waitForPageLoad() {
        logger.debug("Waiting for page to load");
        getWait().until(driver -> ((JavascriptExecutor) driver)
                .executeScript("return document.readyState").equals("complete"));
    }

    /**
     * Waits for the page to be fully loaded with a custom timeout.
     *
     * @param timeoutInSeconds the timeout in seconds
     */
    public static void waitForPageLoad(int timeoutInSeconds) {
        logger.debug("Waiting for page to load with {}s timeout", timeoutInSeconds);
        getWait(timeoutInSeconds).until(driver -> ((JavascriptExecutor) driver)
                .executeScript("return document.readyState").equals("complete"));
    }

    /**
     * Waits for an element to be present in the DOM with a custom timeout.
     *
     * @param locator          the element locator
     * @param timeoutInSeconds the timeout in seconds
     * @return the present WebElement
     */
    public static WebElement waitForPresence(By locator, int timeoutInSeconds) {
        logger.debug("Waiting for presence of element: {} with {}s timeout", locator, timeoutInSeconds);
        return getWait(timeoutInSeconds).until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Waits for an element to be visible with a custom timeout.
     *
     * @param locator          the element locator
     * @param timeoutInSeconds the timeout in seconds
     * @return the visible WebElement
     */
    public static WebElement waitForVisibility(By locator, int timeoutInSeconds) {
        logger.debug("Waiting for visibility of element: {} with {}s timeout", locator, timeoutInSeconds);
        return getWait(timeoutInSeconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Waits for an element to be clickable with a custom timeout.
     *
     * @param locator          the element locator
     * @param timeoutInSeconds the timeout in seconds
     * @return the clickable WebElement
     */
    public static WebElement waitForClickable(By locator, int timeoutInSeconds) {
        logger.debug("Waiting for element to be clickable: {} with {}s timeout", locator, timeoutInSeconds);
        return getWait(timeoutInSeconds).until(ExpectedConditions.elementToBeClickable(locator));
    }
}