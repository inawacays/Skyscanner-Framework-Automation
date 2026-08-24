package com.skyscanner.utils;

import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for screenshot capture and attachment.
 * Captures screenshots on failure and attaches them to Allure reports.
 */
public final class ScreenshotUtils {

    private static final Logger logger = LogManager.getLogger(ScreenshotUtils.class);

    private ScreenshotUtils() {
        // Private constructor to prevent instantiation
    }

    /**
     * Captures a screenshot and returns it as bytes.
     *
     * @return the screenshot bytes, or null if capture fails
     */
    public static byte[] captureScreenshotAsBytes() {
        try {
            WebDriver driver = Driver.getDriver();
            if (driver instanceof TakesScreenshot) {
                return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            }
            logger.warn("Driver does not support screenshots");
            return null;
        } catch (Exception e) {
            logger.error("Failed to capture screenshot", e);
            return null;
        }
    }

    /**
     * Captures a screenshot and saves it to the configured directory.
     *
     * @param screenshotName the name for the screenshot file
     * @return the path to the saved screenshot, or null if failed
     */
    public static String saveScreenshot(String screenshotName) {
        byte[] screenshotBytes = captureScreenshotAsBytes();
        if (screenshotBytes == null) {
            return null;
        }

        try {
            String directory = ConfigReader.getProperty(
                    "screenshot.directory", "target/screenshots"
            );
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String fileName = screenshotName + "_" + timestamp + ".png";

            Path screenshotPath = Paths.get(directory, fileName);
            Files.createDirectories(screenshotPath.getParent());

            try (FileOutputStream fos = new FileOutputStream(screenshotPath.toFile())) {
                fos.write(screenshotBytes);
            }

            logger.info("Screenshot saved to: {}", screenshotPath.toAbsolutePath());
            return screenshotPath.toString();

        } catch (IOException e) {
            logger.error("Failed to save screenshot: {}", screenshotName, e);
            return null;
        }
    }

    /**
     * Attaches a screenshot to the Allure report.
     *
     * @param screenshotName the name for the attachment
     */
    public static void attachScreenshotToAllure(String screenshotName) {
        byte[] screenshotBytes = captureScreenshotAsBytes();
        if (screenshotBytes != null) {
            Allure.addAttachment(
                    screenshotName,
                    "image/png",
                    new ByteArrayInputStream(screenshotBytes),
                    ".png"
            );
            logger.info("Screenshot attached to Allure report: {}", screenshotName);
        }
    }

    /**
     * Captures and saves a screenshot, then attaches it to Allure.
     *
     * @param screenshotName the name for the screenshot
     * @return the path to the saved screenshot file
     */
    public static String captureAndAttachScreenshot(String screenshotName) {
        String filePath = saveScreenshot(screenshotName);
        attachScreenshotToAllure(screenshotName);
        return filePath;
    }
}