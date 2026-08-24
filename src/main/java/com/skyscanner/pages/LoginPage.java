package com.skyscanner.pages;

import org.openqa.selenium.By;

/**
 * Page object for the Skyscanner login page.
 * Credentials are read from environment variables to avoid hardcoding secrets.
 *
 * NOTE: Skyscanner's login functionality may be region-specific, protected,
 * or unsuitable for stable automation. This page is designed so authentication
 * tests can be enabled later without redesigning the architecture.
 */
public class LoginPage extends BasePage {

    // Login button on home page
    private final By loginButton = By.xpath(
            "//*[@data-testid='login-button'] | " +
            "//button[contains(normalize-space(.), 'Log in')] | " +
            "//a[contains(normalize-space(.), 'Log in')] | " +
            "//*[contains(normalize-space(.), 'Log in')] | " +
            "//*[contains(normalize-space(.), 'Sign in')]"
    );

    // Login form fields
    private final By emailInput = By.cssSelector(
            "[data-testid='login-email'], " +
            "input[type='email'], " +
            "input[name='email'], " +
            "input[placeholder*='email'], " +
            "input[placeholder*='Email']"
    );
    private final By passwordInput = By.cssSelector(
            "[data-testid='login-password'], " +
            "input[type='password'], " +
            "input[name='password'], " +
            "input[placeholder*='password'], " +
            "input[placeholder*='Password']"
    );
    private final By submitButton = By.cssSelector(
            "[data-testid='login-submit'], " +
            "button[type='submit']"
    );

    // Logged-in indicator
    private final By accountMenu = By.cssSelector(
            "[data-testid='account-menu'], " +
            "button[aria-label*='account']"
    );

    /**
     * Opens the login page by clicking the login button.
     */
    public void openLoginPage() {
        logger.info("Opening login page");
        clickByText("Log in");
    }

    /**
     * Performs login using credentials from environment variables.
     *
     * @return true if login was successful
     */
    public boolean login() {
        String username = System.getenv("SKYSCANNER_USERNAME");
        String password = System.getenv("SKYSCANNER_PASSWORD");

        if (username == null || username.isEmpty() ||
                password == null || password.isEmpty()) {
            logger.warn(
                    "SKYSCANNER_USERNAME or SKYSCANNER_PASSWORD environment " +
                    "variables are not set. Login test cannot be executed."
            );
            return false;
        }

        logger.info("Performing login");
        openLoginPage();

        type(emailInput, username);
        type(passwordInput, password);
        click(submitButton);

        return isLoggedIn();
    }

    /**
     * Performs login with provided credentials.
     *
     * @param username the username/email
     * @param password the password
     * @return true if login was successful
     */
    public boolean login(String username, String password) {
        logger.info("Performing login with provided credentials");
        openLoginPage();

        type(emailInput, username);
        type(passwordInput, password);
        click(submitButton);

        return isLoggedIn();
    }

    /**
     * Checks if the user is logged in.
     *
     * @return true if the account menu is displayed
     */
    public boolean isLoggedIn() {
        logger.debug("Checking if user is logged in");
        return isDisplayed(accountMenu);
    }

    /**
     * Checks if the login page is displayed.
     *
     * @return true if the login form is displayed
     */
    public boolean isLoginPageDisplayed() {
        return isDisplayed(emailInput) && isDisplayed(passwordInput);
    }
}