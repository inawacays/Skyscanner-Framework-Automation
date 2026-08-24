package com.skyscanner.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestNG runner for regression tests.
 * Runs scenarios tagged with @regression.
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.skyscanner.step_definitions",
        tags = "@regression",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/regression/cucumber.html",
                "json:target/cucumber-reports/regression/cucumber.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        monochrome = true
)
public class RegressionTestRunner extends AbstractTestNGCucumberTests {
}