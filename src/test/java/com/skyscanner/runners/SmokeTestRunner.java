package com.skyscanner.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestNG runner for smoke tests.
 * Runs scenarios tagged with @smoke.
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.skyscanner.step_definitions",
        tags = "@smoke",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/smoke/cucumber.html",
                "json:target/cucumber-reports/smoke/cucumber.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        monochrome = true
)
public class SmokeTestRunner extends AbstractTestNGCucumberTests {
}