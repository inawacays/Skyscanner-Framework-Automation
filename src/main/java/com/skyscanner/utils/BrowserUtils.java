package com.skyscanner.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.util.Set;

/**
 * Utility class for common browser actions and interactions.
 */
public final class BrowserUtils {

    private static final Logger logger = LogManager.getLogger(BrowserUtils.class);

    private BrowserUtils() {
        // Private constructor to prevent instantiation
    }

    /**
     * Navigates to the specified URL.
     *
     * @param url the URL to navigate to
     */
    public static void navigateTo(String url) {
        logger.info("Navigating to URL: {}", url);
        Driver.getDriver().get(url);
    }

    /**
     * Gets the current page title.
     *
     * @return the current page title
     */
    public static String getPageTitle() {
        return Driver.getDriver().getTitle();
    }

    /**
     * Gets the current page URL.
     *
     * @return the current page URL
     */
    public static String getCurrentUrl() {
        return Driver.getDriver().getCurrentUrl();
    }

    /**
     * Scrolls the element into view using JavaScript.
     *
     * @param element the element to scroll to
     */
    public static void scrollIntoView(WebElement element) {
        logger.debug("Scrolling element into view");
        JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Scrolls to the top of the page.
     */
    public static void scrollToTop() {
        logger.debug("Scrolling to top of page");
        JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
        js.executeScript("window.scrollTo(0, 0);");
    }

    /**
     * Scrolls to the bottom of the page.
     */
    public static void scrollToBottom() {
        logger.debug("Scrolling to bottom of page");
        JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    /**
     * Scrolls the page by a specified amount.
     *
     * @param x horizontal scroll amount
     * @param y vertical scroll amount
     */
    public static void scrollBy(int x, int y) {
        logger.debug("Scrolling by ({}, {})", x, y);
        JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
        js.executeScript("window.scrollBy(arguments[0], arguments[1]);", x, y);
    }

    /**
     * Selects an option from a dropdown by visible text.
     *
     * @param element the dropdown WebElement
     * @param text    the visible text to select
     */
    public static void selectDropdownByText(WebElement element, String text) {
        logger.debug("Selecting dropdown option by text: {}", text);
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    /**
     * Selects an option from a dropdown by value.
     *
     * @param element the dropdown WebElement
     * @param value   the value to select
     */
    public static void selectDropdownByValue(WebElement element, String value) {
        logger.debug("Selecting dropdown option by value: {}", value);
        Select select = new Select(element);
        select.selectByValue(value);
    }

    /**
     * Selects an option from a dropdown by index.
     *
     * @param element the dropdown WebElement
     * @param index   the index to select
     */
    public static void selectDropdownByIndex(WebElement element, int index) {
        logger.debug("Selecting dropdown option by index: {}", index);
        Select select = new Select(element);
        select.selectByIndex(index);
    }

    /**
     * Hovers over an element.
     *
     * @param element the element to hover over
     */
    public static void hoverOver(WebElement element) {
        logger.debug("Hovering over element");
        Actions actions = new Actions(Driver.getDriver());
        actions.moveToElement(element).perform();
    }

    /**
     * Performs a double-click on an element.
     *
     * @param element the element to double-click
     */
    public static void doubleClick(WebElement element) {
        logger.debug("Double-clicking element");
        Actions actions = new Actions(Driver.getDriver());
        actions.doubleClick(element).perform();
    }

    /**
     * Performs a right-click (context click) on an element.
     *
     * @param element the element to right-click
     */
    public static void rightClick(WebElement element) {
        logger.debug("Right-clicking element");
        Actions actions = new Actions(Driver.getDriver());
        actions.contextClick(element).perform();
    }

    /**
     * Switches to a new window/tab.
     *
     * @return the handle of the new window
     */
    public static String switchToNewWindow() {
        logger.debug("Switching to new window");
        WebDriver driver = Driver.getDriver();
        String currentHandle = driver.getWindowHandle();
        Set<String> allHandles = driver.getWindowHandles();

        for (String handle : allHandles) {
            if (!handle.equals(currentHandle)) {
                driver.switchTo().window(handle);
                return handle;
            }
        }
        throw new RuntimeException("No new window found to switch to.");
    }

    /**
     * Switches back to the main window.
     *
     * @param mainWindowHandle the main window handle
     */
    public static void switchToMainWindow(String mainWindowHandle) {
        logger.debug("Switching to main window");
        Driver.getDriver().switchTo().window(mainWindowHandle);
    }

    /**
     * Accepts an alert if present.
     */
    public static void acceptAlert() {
        logger.debug("Accepting alert");
        Driver.getDriver().switchTo().alert().accept();
    }

    /**
     * Dismisses an alert if present.
     */
    public static void dismissAlert() {
        logger.debug("Dismissing alert");
        Driver.getDriver().switchTo().alert().dismiss();
    }

    /**
     * Refreshes the current page.
     */
    public static void refreshPage() {
        logger.debug("Refreshing page");
        Driver.getDriver().navigate().refresh();
    }

    /**
     * Navigates back in browser history.
     */
    public static void navigateBack() {
        logger.debug("Navigating back");
        Driver.getDriver().navigate().back();
    }

    /**
     * Navigates forward in browser history.
     */
    public static void navigateForward() {
        logger.debug("Navigating forward");
        Driver.getDriver().navigate().forward();
    }

    /**
     * Checks if an element is displayed on the page.
     *
     * @param element the element to check
     * @return true if element is displayed
     */
    public static boolean isElementDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (org.openqa.selenium.NoSuchElementException |
                 org.openqa.selenium.StaleElementReferenceException e) {
            return false;
        }
    }
}