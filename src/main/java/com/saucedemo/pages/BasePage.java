package com.saucedemo.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public abstract class BasePage {

    protected final Logger log = LoggerFactory.getLogger(getClass());

    @Step("Navigate to URL: {url}")
    protected void navigateTo(String url) {
        log.info("Navigating to: {}", url);
        open(url);
    }

    @Step("Type '{text}' into field")
    protected void typeInto(SelenideElement element, String text) {
        element.shouldBe(visible, enabled).clear();
        element.setValue(text);
    }

    @Step("Click element")
    protected void click(SelenideElement element) {
        element.shouldBe(visible, enabled).click();
    }

    @Step("Assert element is visible")
    protected void assertVisible(SelenideElement element) {
        element.shouldBe(visible);
    }

    @Step("Assert element has text: {expectedText}")
    protected void assertText(SelenideElement element, String expectedText) {
        element.shouldHave(text(expectedText));
    }

    @Step("Assert element has exact text: {expectedText}")
    protected void assertExactText(SelenideElement element, String expectedText) {
        element.shouldHave(exactText(expectedText));
    }

    @Step("Assert URL contains: {partialUrl}")
    protected void assertUrlContains(String partialUrl) {
        webdriver().shouldHave(com.codeborne.selenide.WebDriverConditions.urlContaining(partialUrl));
    }

    protected String getPageTitle() {
        return title();
    }
}