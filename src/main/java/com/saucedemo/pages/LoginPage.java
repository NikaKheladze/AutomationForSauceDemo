package com.saucedemo.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage extends BasePage {

    private final SelenideElement usernameInput  = $("#user-name");
    private final SelenideElement passwordInput  = $("#password");
    private final SelenideElement loginButton    = $("#login-button");
    private final SelenideElement errorContainer = $("[data-test='error']");
    private final SelenideElement loginLogo      = $(".login_logo");

    @Step("Open the login page")
    public LoginPage open() {
        navigateTo("/");
        return this;
    }

    @Step("Enter username: {username}")
    public LoginPage enterUsername(String username) {
        typeInto(usernameInput, username);
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password) {
        typeInto(passwordInput, password);
        return this;
    }

    @Step("Click the Login button")
    public InventoryPage clickLogin() {
        click(loginButton);
        return new InventoryPage();
    }

    @Step("Login with username: {username}")
    public InventoryPage loginWith(String username, String password) {
        return enterUsername(username)
                .enterPassword(password)
                .clickLogin();
    }

    @Step("Assert login page is loaded")
    public LoginPage assertPageLoaded() {
        assertVisible(loginLogo);
        assertVisible(loginButton);
        return this;
    }

    @Step("Assert error message is: {expectedMessage}")
    public LoginPage assertErrorMessage(String expectedMessage) {
        errorContainer.shouldBe(visible).shouldHave(text(expectedMessage));
        return this;
    }

    @Step("Assert error message is displayed")
    public boolean isErrorDisplayed() {
        return errorContainer.isDisplayed();
    }
}