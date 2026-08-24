package com.skyscanner.pages;

import com.skyscanner.utils.ConfigReader;
import com.skyscanner.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page object for the Skyscanner home page.
 * Handles trip type selection, location inputs, date selection,
 * passenger and cabin class configuration, and search initiation.
 */
public class HomePage extends BasePage {

    // Cookie banner
    private final By cookieBanner = By.cssSelector("[data-testid='cookie-banner']");
    private final By acceptCookiesButton = By.xpath(
            "//*[@data-testid='cookie-banner-accept-button'] | " +
            "//button[contains(normalize-space(.), 'Accept all')] | " +
            "//button[contains(normalize-space(.), 'Accept')]"
    );

    // Trip type - new UI uses a button "Select trip type, Roundtrip selected"
    private final By tripTypeButton = By.xpath(
            "//button[contains(normalize-space(.), 'Select trip type')] | " +
            "//*[@data-testid='search-tabs'] | " +
            "//button[contains(normalize-space(.), 'Roundtrip')] | " +
            "//button[contains(normalize-space(.), 'Round trip')]"
    );
    private final By oneWayTripOption = By.xpath(
            "//*[@data-testid='search-tabs-one-way'] | " +
            "//button[contains(normalize-space(.), 'One way')] | " +
            "//*[contains(normalize-space(.), 'One way')] | " +
            "//*[@role='option'][contains(normalize-space(.), 'One way')]"
    );
    private final By roundTripOption = By.xpath(
            "//*[@data-testid='search-tabs-round-trip'] | " +
            "//button[contains(normalize-space(.), 'Round trip')] | " +
            "//*[contains(normalize-space(.), 'Round trip')] | " +
            "//*[@role='option'][contains(normalize-space(.), 'Round trip')]"
    );

    // Location inputs - new UI uses combobox inside group with aria-label
    private final By departureInput = By.cssSelector(
            "[data-testid='search-field-origin'], " +
            "input[placeholder*='Where from'], " +
            "input[name='origin'], " +
            "input[placeholder*='From'], " +
            "input[aria-label*='origin'], " +
            "input[aria-label*='From'], " +
            "div[role='group'][aria-label='origin'] [role='combobox'], " +
            "div[role='group'][aria-label='origin'] input"
    );
    private final By destinationInput = By.cssSelector(
            "[data-testid='search-field-destination'], " +
            "input[placeholder*='Where to'], " +
            "input[name='destination'], " +
            "input[placeholder*='To'], " +
            "input[aria-label*='destination'], " +
            "input[aria-label*='To'], " +
            "div[role='group'][aria-label='destination'] [role='combobox'], " +
            "div[role='group'][aria-label='destination'] input"
    );

    // Date inputs - new UI uses buttons
    private final By departureDateButton = By.xpath(
            "//button[contains(normalize-space(.), 'Depart')] | " +
            "//*[@data-testid='search-field-departure'] | " +
            "//button[contains(normalize-space(.), 'Add date')]"
    );
    private final By returnDateButton = By.xpath(
            "//button[contains(normalize-space(.), 'Return')] | " +
            "//*[@data-testid='search-field-return']"
    );

    // Passenger and cabin class
    private final By passengerButton = By.xpath(
            "//*[@data-testid='search-field-passengers'] | " +
            "//button[contains(normalize-space(.), 'traveller')] | " +
            "//button[contains(normalize-space(.), 'travellers')] | " +
            "//*[contains(normalize-space(.), 'traveller')] | " +
            "//*[contains(normalize-space(.), 'travellers')]"
    );
    private final By cabinClassDropdown = By.cssSelector(
            "[data-testid='cabin-class-dropdown'], " +
            "select[name='cabinClass']"
    );

    // Search button
    private final By searchButton = By.xpath(
            "//*[@data-testid='search-button'] | " +
            "//button[@type='submit'] | " +
            "//button[contains(normalize-space(.), 'Search')] | " +
            "//*[contains(normalize-space(.), 'Search')]"
    );

    // Suggestion list
    private final By suggestionList = By.cssSelector(
            "[data-testid='suggestion-list'], " +
            "ul[role='listbox'], " +
            "div[role='listbox']"
    );

    /**
     * Navigates to the Skyscanner home page.
     */
    public void openHomePage() {
        logger.info("Opening Skyscanner home page");
        navigateTo(ConfigReader.getUrl());
        WaitUtils.waitForPageLoad();
    }

    /**
     * Handles the cookie banner if it appears.
     */
    public void handleCookieBanner() {
        logger.info("Checking for cookie banner");
        try {
            if (isDisplayed(cookieBanner)) {
                logger.info("Cookie banner detected, accepting cookies");
                click(acceptCookiesButton);
                waitForInvisibility(cookieBanner);
            }
        } catch (Exception e) {
            logger.debug("Cookie banner not present or already handled: {}", e.getMessage());
        }
    }

    /**
     * Selects the trip type (One way or Round trip).
     *
     * @param tripType the trip type to select
     */
    public void selectTripType(String tripType) {
        logger.info("Selecting trip type: {}", tripType);
        try {
            // New UI: click the trip type button to open the dropdown
            click(tripTypeButton);
            if (tripType.equalsIgnoreCase("one way")) {
                click(oneWayTripOption);
            } else if (tripType.equalsIgnoreCase("round trip")) {
                click(roundTripOption);
            } else {
                throw new IllegalArgumentException("Unsupported trip type: " + tripType);
            }
        } catch (Exception e) {
            logger.debug("Trip type dropdown not found, trying direct text click: {}", e.getMessage());
            // Fallback: try direct text click
            if (tripType.equalsIgnoreCase("one way")) {
                clickByText("One way");
            } else if (tripType.equalsIgnoreCase("round trip")) {
                clickByText("Round trip");
            } else {
                throw new IllegalArgumentException("Unsupported trip type: " + tripType);
            }
        }
    }

    /**
     * Enters the departure location.
     *
     * @param departure the departure city
     */
    public void enterDeparture(String departure) {
        logger.info("Entering departure location: {}", departure);
        type(departureInput, departure);
        selectSuggestion(departure, departureInput);
    }

    /**
     * Enters the destination location.
     *
     * @param destination the destination city
     */
    public void enterDestination(String destination) {
        logger.info("Entering destination location: {}", destination);
        type(destinationInput, destination);
        selectSuggestion(destination, destinationInput);
    }

    /**
     * Selects a suggestion from the autocomplete list.
     *
     * @param cityName     the city name to select
     * @param inputLocator the input field locator for fallback
     */
    private void selectSuggestion(String cityName, By inputLocator) {
        logger.debug("Selecting suggestion for: {}", cityName);
        try {
            waitForVisibility(suggestionList);
            List<WebElement> suggestions = getDriver()
                    .findElements(By.cssSelector("[data-testid='suggestion-item'], li[role='option'], [role='option']"));

            for (WebElement suggestion : suggestions) {
                if (suggestion.getText().toLowerCase().contains(cityName.toLowerCase())) {
                    click(suggestion);
                    return;
                }
            }
            // Fallback: press Enter to select the first suggestion
            getDriver().findElement(inputLocator).sendKeys(Keys.ENTER);
        } catch (Exception e) {
            logger.debug("Suggestion list not found, pressing Enter: {}", e.getMessage());
            try {
                getDriver().findElement(inputLocator).sendKeys(Keys.ENTER);
            } catch (Exception e2) {
                logger.debug("Could not press Enter on input, trying keyboard: {}", e2.getMessage());
                getDriver().switchTo().activeElement().sendKeys(Keys.ENTER);
            }
        }
    }

    /**
     * Selects a departure date using the date picker.
     *
     * @param day   the day of the month
     * @param month the month (1-12)
     * @param year  the year
     */
    public void selectDepartureDate(int day, int month, int year) {
        logger.info("Selecting departure date: {}/{}/{}", day, month, year);
        try {
            click(departureDateButton);
            selectDateInCalendar(day, month, year);
        } catch (Exception e) {
            logger.debug("Departure date button not found, trying input: {}", e.getMessage());
            By departureDateInput = By.cssSelector(
                    "[data-testid='search-field-departure'], " +
                    "input[placeholder*='Departure'], " +
                    "input[name='departure'], " +
                    "input[aria-label*='departure']"
            );
            click(departureDateInput);
            selectDateInCalendar(day, month, year);
        }
    }

    /**
     * Selects a return date using the date picker.
     *
     * @param day   the day of the month
     * @param month the month (1-12)
     * @param year  the year
     */
    public void selectReturnDate(int day, int month, int year) {
        logger.info("Selecting return date: {}/{}/{}", day, month, year);
        try {
            click(returnDateButton);
            selectDateInCalendar(day, month, year);
        } catch (Exception e) {
            logger.debug("Return date button not found, trying input: {}", e.getMessage());
            By returnDateInput = By.cssSelector(
                    "[data-testid='search-field-return'], " +
                    "input[placeholder*='Return'], " +
                    "input[name='return'], " +
                    "input[aria-label*='return']"
            );
            click(returnDateInput);
            selectDateInCalendar(day, month, year);
        }
    }

    /**
     * Selects a date in the calendar picker.
     *
     * @param day   the day of the month
     * @param month the month (1-12)
     * @param year  the year
     */
    private void selectDateInCalendar(int day, int month, int year) {
        // Build a locator for the specific date cell
        By dateCell = By.cssSelector(
                String.format(
                        "[data-testid='calendar-day-%d-%d-%d'], " +
                        "td[data-day='%d'][data-month='%d'][data-year='%d'], " +
                        "button[aria-label*='%d %s %d'], " +
                        "[role='gridcell']:has-text('%d')",
                        year, month, day, day, month, year, day, getMonthName(month), year, day
                )
        );

        try {
            click(dateCell);
        } catch (Exception e) {
            logger.error("Failed to select date {}/{}/{} in calendar", day, month, year, e);
            throw new RuntimeException(
                    "Failed to select date " + day + "/" + month + "/" + year +
                            " in the calendar picker.", e
            );
        }
    }

    /**
     * Gets the month name for a given month number.
     *
     * @param month the month number (1-12)
     * @return the month name
     */
    private String getMonthName(int month) {
        String[] months = {
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        };
        return months[month - 1];
    }

    /**
     * Opens the passenger selection dialog.
     */
    public void openPassengerSelection() {
        logger.info("Opening passenger selection");
        click(passengerButton);
    }

    /**
     * Selects the number of adult passengers.
     *
     * @param count the number of adults
     */
    public void selectAdultPassengers(int count) {
        logger.info("Selecting {} adult passengers", count);
        openPassengerSelection();

        By adultIncrementButton = By.cssSelector(
                "[data-testid='adult-increment-button'], " +
                "button[aria-label*='adult'][aria-label*='increase'], " +
                "button[aria-label*='Add adult']"
        );

        // Click increment until desired count is reached
        for (int i = 1; i < count; i++) {
            click(adultIncrementButton);
        }
    }

    /**
     * Selects the cabin class.
     *
     * @param cabinClass the cabin class (Economy, Premium economy, Business, First)
     */
    public void selectCabinClass(String cabinClass) {
        logger.info("Selecting cabin class: {}", cabinClass);
        selectDropdownOption(cabinClassDropdown, cabinClass);
    }

    /**
     * Clicks the search button to search for flights.
     */
    public void clickSearch() {
        logger.info("Clicking search button");
        clickByText("Search");
    }

    /**
     * Checks if the home page is loaded.
     * Uses quick visibility checks and URL validation to avoid long waits.
     *
     * @return true if the home page is displayed
     */
    public boolean isHomePageDisplayed() {
        logger.info("Checking if Skyscanner home page is displayed");

        // Check URL first - quick and reliable
        String currentUrl = getCurrentUrl();
        if (currentUrl != null && currentUrl.contains("skyscanner")) {
            logger.info("URL contains 'skyscanner': {}", currentUrl);
            return true;
        }

        // Check for key home page elements with short timeout
        boolean hasSearchButton = WaitUtils.isElementVisibleQuick(searchButton);
        boolean hasDepartureInput = WaitUtils.isElementVisibleQuick(departureInput);
        boolean hasDestinationInput = WaitUtils.isElementVisibleQuick(destinationInput);

        logger.info("Home page elements found - searchButton: {}, departureInput: {}, destinationInput: {}",
                hasSearchButton, hasDepartureInput, hasDestinationInput);

        return hasSearchButton || hasDepartureInput || hasDestinationInput;
    }
}