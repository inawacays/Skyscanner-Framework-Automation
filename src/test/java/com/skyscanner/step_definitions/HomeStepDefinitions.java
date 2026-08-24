package com.skyscanner.step_definitions;

import com.skyscanner.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Step definitions for home page actions.
 */
public class HomeStepDefinitions {

    private static final Logger logger = LogManager.getLogger(HomeStepDefinitions.class);

    private final HomePage homePage = new HomePage();

    /**
     * Verifies the user is on the Skyscanner home page.
     */
    @Given("the user is on the Skyscanner home page")
    public void theUserIsOnTheSkyscannerHomePage() {
        logger.info("Verifying user is on the Skyscanner home page");
        if (!homePage.isHomePageDisplayed()) {
            throw new RuntimeException(
                    "Skyscanner home page was not displayed within the expected timeout."
            );
        }
    }

    /**
     * Accepts the cookie banner if it is present.
     */
    @Given("the user accepts the cookie banner if present")
    public void theUserAcceptsTheCookieBannerIfPresent() {
        homePage.handleCookieBanner();
    }

    /**
     * Selects the trip type.
     *
     * @param tripType the trip type (One way or Round trip)
     */
    @When("the user selects {string} trip type")
    public void theUserSelectsTripType(String tripType) {
        homePage.selectTripType(tripType);
    }

    /**
     * Enters the departure location.
     *
     * @param departure the departure city
     */
    @When("the user enters {string} as the departure location")
    public void theUserEntersDepartureLocation(String departure) {
        homePage.enterDeparture(departure);
    }

    /**
     * Enters the destination location.
     *
     * @param destination the destination city
     */
    @When("the user enters {string} as the destination location")
    public void theUserEntersDestinationLocation(String destination) {
        homePage.enterDestination(destination);
    }

    /**
     * Selects a future departure date.
     */
    @When("the user selects a future departure date")
    public void theUserSelectsAFutureDepartureDate() {
        java.time.LocalDate departureDate = java.time.LocalDate.now().plusDays(30);
        homePage.selectDepartureDate(
                departureDate.getDayOfMonth(),
                departureDate.getMonthValue(),
                departureDate.getYear()
        );
    }

    /**
     * Selects a future return date.
     */
    @When("the user selects a future return date")
    public void theUserSelectsAFutureReturnDate() {
        java.time.LocalDate returnDate = java.time.LocalDate.now().plusDays(37);
        homePage.selectReturnDate(
                returnDate.getDayOfMonth(),
                returnDate.getMonthValue(),
                returnDate.getYear()
        );
    }

    /**
     * Selects the number of adult passengers.
     *
     * @param count the number of adults
     */
    @When("the user selects {int} adult passenger(?:s)?")
    public void theUserSelectsAdultPassengers(int count) {
        homePage.selectAdultPassengers(count);
    }

    /**
     * Clicks the search button.
     */
    @When("the user clicks the search button")
    public void theUserClicksTheSearchButton() {
        homePage.clickSearch();
    }
}