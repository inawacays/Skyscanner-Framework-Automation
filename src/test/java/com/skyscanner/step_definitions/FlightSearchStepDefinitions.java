package com.skyscanner.step_definitions;

import com.skyscanner.pages.SearchResultsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

/**
 * Step definitions for flight search results verification.
 */
public class FlightSearchStepDefinitions {

    private static final Logger logger = LogManager.getLogger(FlightSearchStepDefinitions.class);

    private final SearchResultsPage searchResultsPage = new SearchResultsPage();

    /**
     * Verifies that flight search results are displayed.
     */
    @Then("the flight search results should be displayed")
    public void theFlightSearchResultsShouldBeDisplayed() {
        logger.info("Verifying flight search results are displayed");
        Assert.assertTrue(
                searchResultsPage.areResultsDisplayed(),
                "Expected flight search results to be displayed."
        );
    }

    /**
     * Applies a filter to the search results.
     *
     * @param filterName the name of the filter to apply
     */
    @When("the user applies the {string} filter")
    public void theUserAppliesTheFilter(String filterName) {
        logger.info("Applying filter: {}", filterName);
        searchResultsPage.applyFilter(filterName);
    }

    /**
     * Verifies that search results are still displayed after applying a filter.
     */
    @Then("the search results should still be displayed")
    public void theSearchResultsShouldStillBeDisplayed() {
        logger.info("Verifying search results are still displayed");
        Assert.assertTrue(
                searchResultsPage.areResultsDisplayed(),
                "Expected search results to still be displayed after applying filter."
        );
    }
}