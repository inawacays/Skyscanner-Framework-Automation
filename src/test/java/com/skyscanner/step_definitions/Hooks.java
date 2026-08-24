package com.skyscanner.step_definitions;

import com.skyscanner.pages.HomePage;
import com.skyscanner.utils.Driver;
import com.skyscanner.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Cucumber hooks for test lifecycle management.
 * Initializes the WebDriver before each scenario and
 * cleans up resources after each scenario.
 */
public class Hooks {

    private static final Logger logger = LogManager.getLogger(Hooks.class);

    /**
     * Runs before each scenario.
     * Initializes the WebDriver and navigates to the application.
     *
     * @param scenario the current Cucumber scenario
     */
    @Before
    public void setUp(Scenario scenario) {
        logger.info("=== Starting scenario: {} ===", scenario.getName());

        // Initialize WebDriver
        Driver.getDriver();

        // Navigate to the application
        HomePage homePage = new HomePage();
        homePage.openHomePage();
    }

    /**
     * Runs after each scenario.
     * Captures screenshots on failure and cleans up the WebDriver.
     *
     * @param scenario the current Cucumber scenario
     */
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            logger.error("=== Scenario FAILED: {} ===", scenario.getName());
            String screenshotName = scenario.getName()
                    .replaceAll("[^a-zA-Z0-9]", "_");
            ScreenshotUtils.captureAndAttachScreenshot(screenshotName);
        } else {
            logger.info("=== Scenario PASSED: {} ===", scenario.getName());
        }

        // Close the browser and clean up resources
        Driver.closeDriver();
    }
}