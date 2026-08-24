package com.skyscanner.step_definitions;

import com.skyscanner.pages.LoginPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.SkipException;

/**
 * Step definitions for login functionality.
 */
public class LoginStepDefinitions {

    private static final Logger logger = LogManager.getLogger(LoginStepDefinitions.class);

    private final LoginPage loginPage = new LoginPage();

    /**
     * Opens the login page.
     */
    @When("the user opens the login page")
    public void theUserOpensTheLoginPage() {
        logger.info("Opening the login page");
        loginPage.openLoginPage();
    }

    /**
     * Verifies the login page is displayed.
     */
    @Then("the login page should be displayed")
    public void theLoginPageShouldBeDisplayed() {
        logger.info("Verifying login page is displayed");
        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Expected the login page to be displayed."
        );
    }

    /**
     * Logs in using credentials from environment variables.
     * Skips the test if credentials are not set.
     */
    @When("the user logs in with environment credentials")
    public void theUserLogsInWithEnvironmentCredentials() {
        String username = System.getenv("SKYSCANNER_USERNAME");
        String password = System.getenv("SKYSCANNER_PASSWORD");

        if (username == null || username.isEmpty() ||
                password == null || password.isEmpty()) {
            logger.warn(
                    "SKYSCANNER_USERNAME or SKYSCANNER_PASSWORD environment " +
                    "variables are not set. Skipping login test."
            );
            throw new SkipException(
                    "SKYSCANNER_USERNAME or SKYSCANNER_PASSWORD environment " +
                    "variables are not set. Skipping login test."
            );
        }

        logger.info("Logging in with environment credentials");
        boolean loggedIn = loginPage.login();
        Assert.assertTrue(
                loggedIn,
                "Login failed. Ensure SKYSCANNER_USERNAME and " +
                "SKYSCANNER_PASSWORD environment variables are set."
        );
    }

    /**
     * Verifies the user is logged in.
     */
    @Then("the user should be logged in")
    public void theUserShouldBeLoggedIn() {
        logger.info("Verifying user is logged in");
        Assert.assertTrue(
                loginPage.isLoggedIn(),
                "Expected the user to be logged in."
        );
    }
}