package com.saucedemo.config;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DriverManager {

    private static final Logger log = LoggerFactory.getLogger(DriverManager.class);
    private static final ConfigManager config = ConfigManager.get();

    private DriverManager() {}

    public static void configure() {
        log.info("Configuring Selenide browser: {}", config.browser());

        Configuration.browser        = resolveBrowser(config.browser());
        Configuration.headless       = config.headless();
        Configuration.baseUrl        = config.baseUrl();
        Configuration.timeout        = config.explicitWait() * 1000L;
        Configuration.pageLoadTimeout = config.pageLoadTimeout() * 1000L;
        Configuration.screenshots    = config.screenshotOnFailure();
        Configuration.savePageSource = false;
        Configuration.reportsFolder  = "target/selenide-reports";

        Configuration.browserCapabilities.setCapability("goog:chromeOptions",
                new org.openqa.selenium.chrome.ChromeOptions()
                        .addArguments("--start-maximized", "--disable-notifications",
                                "--disable-popup-blocking"));

        log.info("Selenide configured. Base URL: {}", Configuration.baseUrl);
    }

    public static void quit() {
        log.info("Closing browser session.");
        Selenide.closeWebDriver();
    }

    @Attachment(value = "{name}", type = "image/png")
    public static byte[] takeScreenshot(String name) {
        if (WebDriverRunner.hasWebDriverStarted()) {
            return ((TakesScreenshot) WebDriverRunner.getWebDriver())
                    .getScreenshotAs(OutputType.BYTES);
        }
        return new byte[0];
    }

    private static String resolveBrowser(String browser) {
        return switch (browser.toLowerCase().trim()) {
            case "firefox" -> "firefox";
            case "edge"    -> "edge";
            default        -> "chrome";
        };
    }
}