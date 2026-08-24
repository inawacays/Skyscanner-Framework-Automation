package com.skyscanner.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page object for the Skyscanner flight search page.
 * Handles search results display and filter application.
 */
public class FlightSearchPage extends BasePage {

    // Search results container
    private final By resultsContainer = By.cssSelector(
            "[data-testid='search-results'], " +
            "div[data-testid*='result'], " +
            "section[aria-label*='results']"
    );

    // Individual flight result cards
    private final By resultCards = By.cssSelector(
            "[data-testid='result-card'], " +
            "div[data-testid*='flight-card'], " +
            "li[data-testid*='result']"
    );

    // Sort dropdown
    private final By sortDropdown = By.cssSelector(
            "[data-testid='sort-dropdown'], " +
            "select[aria-label*='sort']"
    );

    // Loading indicator
    private final By loadingIndicator = By.cssSelector(
            "[data-testid='loading-indicator'], " +
            "div[role='progressbar'], " +
            "div[class*='spinner']"
    );

    // No results message
    private final By noResultsMessage = By.xpath(
            "//*[@data-testid='no-results'] | " +
            "//div[contains(normalize-space(.), 'No results')]"
    );

    /**
     * Waits for the search results to be displayed.
     *
     * @return true if results are displayed
     */
    public boolean areResultsDisplayed() {
        logger.info("Checking if flight search results are displayed");
        try {
            waitForInvisibility(loadingIndicator);
            return isDisplayed(resultsContainer) && getResultCount() > 0;
        } catch (Exception e) {
            logger.error("Flight search results were not displayed within the expected timeout", e);
            return false;
        }
    }

    /**
     * Gets the number of flight results displayed.
     *
     * @return the number of result cards
     */
    public int getResultCount() {
        logger.debug("Getting flight result count");
        try {
            List<WebElement> cards = getDriver().findElements(resultCards);
            return cards.size();
        } catch (Exception e) {
            logger.debug("No result cards found: {}", e.getMessage());
            return 0;
        }
    }

    /**
     * Checks if no results message is displayed.
     *
     * @return true if no results message is shown
     */
    public boolean isNoResultsMessageDisplayed() {
        return isDisplayed(noResultsMessage);
    }

    /**
     * Applies a filter by clicking the filter option.
     *
     * @param filterName the name of the filter to apply
     */
    public void applyFilter(String filterName) {
        logger.info("Applying filter: {}", filterName);
        By filterOption = By.xpath(
                String.format(
                        "//*[@data-testid='filter-%s'] | " +
                        "//button[contains(normalize-space(.), '%s')] | " +
                        "//label[contains(normalize-space(.), '%s')]",
                        filterName.toLowerCase().replace(" ", "-"),
                        filterName,
                        filterName
                )
        );

        try {
            click(filterOption);
            waitForInvisibility(loadingIndicator);
        } catch (Exception e) {
            logger.error("Failed to apply filter: {}", filterName, e);
            throw new RuntimeException("Failed to apply filter: " + filterName, e);
        }
    }

    /**
     * Sorts the results by the given option.
     *
     * @param sortOption the sort option (e.g., "Cheapest", "Fastest", "Best")
     */
    public void sortResults(String sortOption) {
        logger.info("Sorting results by: {}", sortOption);
        selectDropdownOption(sortDropdown, sortOption);
        waitForInvisibility(loadingIndicator);
    }

    /**
     * Gets the text of the first result card.
     *
     * @return the first result text
     */
    public String getFirstResultText() {
        logger.debug("Getting first result text");
        List<WebElement> cards = getDriver().findElements(resultCards);
        if (!cards.isEmpty()) {
            return cards.get(0).getText();
        }
        return "";
    }

    /**
     * Checks if the results page is loaded.
     *
     * @return true if the results page is displayed
     */
    public boolean isResultsPageDisplayed() {
        return isDisplayed(resultsContainer) || isDisplayed(noResultsMessage);
    }
}