package com.skyscanner.pages;

import com.skyscanner.utils.BrowserUtils;
import com.skyscanner.utils.Driver;
import com.skyscanner.utils.WaitUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

/**
 * Base page class providing common methods for all page objects.
 * All page objects should extend this class to inherit reusable actions.
 */
public abstract class BasePage {

    protected final Logger logger = LogManager.getLogger(getClass());

    /**
     * Clicks on an element identified by the given locator.
     * Falls back to JavaScript click if standard click fails.
     *
     * @param locator the element locator
     */
    protected void click(By locator) {
        logger.debug("Clicking element: {}", locator);
        try {
            WebElement element = WaitUtils.waitForClickable(locator);
            element.click();
        } catch (Exception e) {
            logger.debug("Standard click failed, trying JavaScript click: {}", locator);
            try {
                WebElement element = WaitUtils.waitForPresence(locator);
                JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
                js.executeScript("arguments[0].click();", element);
            } catch (Exception e2) {
                logger.error("Failed to click element: {}", locator, e2);
                throw e2;
            }
        }
    }

    /**
     * Clicks on a WebElement.
     * Falls back to JavaScript click if standard click fails.
     *
     * @param element the element to click
     */
    protected void click(WebElement element) {
        logger.debug("Clicking element: {}", element);
        try {
            WebElement clickable = WaitUtils.waitForClickable(element);
            clickable.click();
        } catch (Exception e) {
            logger.debug("Standard click failed, trying JavaScript click: {}", element);
            try {
                JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
                js.executeScript("arguments[0].click();", element);
            } catch (Exception e2) {
                logger.error("Failed to click element: {}", element, e2);
                throw e2;
            }
        }
    }

    /**
     * Clicks an element by its visible text using JavaScript.
     * This is a robust fallback for elements that may not have stable locators.
     *
     * @param text the visible text of the element to click
     */
    protected void clickByText(String text) {
        logger.debug("Clicking element with text: {}", text);
        try {
            // Try standard XPath first
            By locator = By.xpath(
                    "//*[contains(normalize-space(text()), '" + text + "')] | " +
                    "//*[contains(normalize-space(.), '" + text + "')]"
            );
            WebElement element = WaitUtils.waitForClickable(locator);
            element.click();
        } catch (Exception e) {
            logger.debug("Standard text click failed, trying JavaScript: {}", text);
            try {
                JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
                js.executeScript(
                        "var elements = document.querySelectorAll('button, a, [role=\"button\"], [data-testid]');" +
                        "for (var i = 0; i < elements.length; i++) {" +
                        "  var el = elements[i];" +
                        "  var text = el.textContent || el.innerText || '';" +
                        "  if (text.trim().toLowerCase().indexOf('" + text.toLowerCase() + "') !== -1) {" +
                        "    el.click();" +
                        "    return;" +
                        "  }" +
                        "}"
                );
            } catch (Exception e2) {
                logger.error("Failed to click element with text: {}", text, e2);
                throw e2;
            }
        }
    }

    /**
     * Types text into an input field.
     * Falls back to JavaScript to find and fill the input if standard locator fails.
     *
     * @param locator the input field locator
     * @param text    the text to type
     */
    protected void type(By locator, String text) {
        logger.debug("Typing '{}' into element: {}", text, locator);
        try {
            // Use a short timeout for the initial attempt
            WebElement element = WaitUtils.waitForVisibility(locator, 3);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            logger.debug("Standard type failed, trying JavaScript: {}", locator);
            try {
                JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
                // Try to find the input by various means and set its value
                js.executeScript(
                        "var inputs = document.querySelectorAll('input');" +
                        "for (var i = 0; i < inputs.length; i++) {" +
                        "  var el = inputs[i];" +
                        "  var ph = el.placeholder || '';" +
                        "  var name = el.name || '';" +
                        "  var aria = el.getAttribute('aria-label') || '';" +
                        "  var testid = el.getAttribute('data-testid') || '';" +
                        "  var combined = (ph + ' ' + name + ' ' + aria + ' ' + testid).toLowerCase();" +
                        "  if (combined.indexOf('" + getInputHint(locator).toLowerCase() + "') !== -1) {" +
                        "    el.focus();" +
                        "    el.value = '" + text + "';" +
                        "    el.dispatchEvent(new Event('input', {bubbles: true}));" +
                        "    el.dispatchEvent(new Event('change', {bubbles: true}));" +
                        "    return;" +
                        "  }" +
                        "}"
                );
            } catch (Exception e2) {
                logger.error("Failed to type '{}' into element: {}", text, locator, e2);
                throw e2;
            }
        }
    }

    /**
     * Types text into a WebElement input field.
     *
     * @param element the input field element
     * @param text    the text to type
     */
    protected void type(WebElement element, String text) {
        logger.debug("Typing '{}' into element: {}", text, element);
        try {
            WebElement visible = WaitUtils.waitForVisibility(element);
            visible.clear();
            visible.sendKeys(text);
        } catch (Exception e) {
            logger.debug("Standard type failed, trying JavaScript: {}", element);
            try {
                JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
                js.executeScript("arguments[0].value = arguments[1];", element, text);
                js.executeScript(
                        "arguments[0].dispatchEvent(new Event('input', {bubbles: true}));" +
                        "arguments[0].dispatchEvent(new Event('change', {bubbles: true}));",
                        element
                );
            } catch (Exception e2) {
                logger.error("Failed to type '{}' into element: {}", text, element, e2);
                throw e2;
            }
        }
    }

    /**
     * Extracts a hint from a locator for JavaScript-based input finding.
     *
     * @param locator the locator
     * @return the hint text
     */
    private String getInputHint(By locator) {
        String locatorStr = locator.toString();
        // Extract meaningful keywords from the locator
        if (locatorStr.contains("origin") || locatorStr.contains("From")) {
            return "from";
        }
        if (locatorStr.contains("destination") || locatorStr.contains("To")) {
            return "to";
        }
        if (locatorStr.contains("departure")) {
            return "depart";
        }
        if (locatorStr.contains("return")) {
            return "return";
        }
        if (locatorStr.contains("email")) {
            return "email";
        }
        if (locatorStr.contains("password")) {
            return "password";
        }
        return "";
    }

    /**
     * Gets the text content of an element.
     *
     * @param locator the element locator
     * @return the element text
     */
    protected String getText(By locator) {
        logger.debug("Getting text from element: {}", locator);
        return WaitUtils.waitForVisibility(locator).getText();
    }

    /**
     * Gets the text content of a WebElement.
     *
     * @param element the element
     * @return the element text
     */
    protected String getText(WebElement element) {
        logger.debug("Getting text from element: {}", element);
        return WaitUtils.waitForVisibility(element).getText();
    }

    /**
     * Checks if an element is displayed on the page.
     *
     * @param locator the element locator
     * @return true if element is displayed
     */
    protected boolean isDisplayed(By locator) {
        try {
            return WaitUtils.waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if a WebElement is displayed on the page.
     *
     * @param element the element
     * @return true if element is displayed
     */
    protected boolean isDisplayed(WebElement element) {
        return BrowserUtils.isElementDisplayed(element);
    }

    /**
     * Gets the current page URL.
     *
     * @return the current URL
     */
    protected String getCurrentUrl() {
        return BrowserUtils.getCurrentUrl();
    }

    /**
     * Gets the current page title.
     *
     * @return the current page title
     */
    protected String getPageTitle() {
        return BrowserUtils.getPageTitle();
    }

    /**
     * Scrolls an element into view.
     *
     * @param locator the element locator
     */
    protected void scrollIntoView(By locator) {
        WebElement element = WaitUtils.waitForPresence(locator);
        BrowserUtils.scrollIntoView(element);
    }

    /**
     * Scrolls a WebElement into view.
     *
     * @param element the element to scroll to
     */
    protected void scrollIntoView(WebElement element) {
        BrowserUtils.scrollIntoView(element);
    }

    /**
     * Selects a dropdown option by visible text.
     *
     * @param locator the dropdown locator
     * @param text    the visible text to select
     */
    protected void selectDropdownOption(By locator, String text) {
        WebElement element = WaitUtils.waitForVisibility(locator);
        BrowserUtils.selectDropdownByText(element, text);
    }

    /**
     * Selects a dropdown option by visible text.
     *
     * @param element the dropdown element
     * @param text    the visible text to select
     */
    protected void selectDropdownOption(WebElement element, String text) {
        WebElement visible = WaitUtils.waitForVisibility(element);
        BrowserUtils.selectDropdownByText(visible, text);
    }

    /**
     * Waits for an element to be visible.
     *
     * @param locator the element locator
     * @return the visible WebElement
     */
    protected WebElement waitForVisibility(By locator) {
        return WaitUtils.waitForVisibility(locator);
    }

    /**
     * Waits for an element to be clickable.
     *
     * @param locator the element locator
     * @return the clickable WebElement
     */
    protected WebElement waitForClickable(By locator) {
        return WaitUtils.waitForClickable(locator);
    }

    /**
     * Waits for an element to be present in the DOM.
     *
     * @param locator the element locator
     * @return the present WebElement
     */
    protected WebElement waitForPresence(By locator) {
        return WaitUtils.waitForPresence(locator);
    }

    /**
     * Waits for an element to be invisible.
     *
     * @param locator the element locator
     * @return true if element becomes invisible
     */
    protected boolean waitForInvisibility(By locator) {
        return WaitUtils.waitForInvisibility(locator);
    }

    /**
     * Navigates to the specified URL.
     *
     * @param url the URL to navigate to
     */
    protected void navigateTo(String url) {
        BrowserUtils.navigateTo(url);
    }

    /**
     * Refreshes the current page.
     */
    protected void refreshPage() {
        BrowserUtils.refreshPage();
    }

    /**
     * Gets the WebDriver instance.
     *
     * @return the WebDriver
     */
    protected org.openqa.selenium.WebDriver getDriver() {
        return Driver.getDriver();
    }
}