package com.saucedemo.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class CheckoutPage extends BasePage {

    private final SelenideElement firstNameInput  = $("[data-test='firstName']");
    private final SelenideElement lastNameInput   = $("[data-test='lastName']");
    private final SelenideElement postalCodeInput = $("[data-test='postalCode']");
    private final SelenideElement continueButton  = $("[data-test='continue']");
    private final SelenideElement cancelButton    = $("[data-test='cancel']");
    private final SelenideElement errorContainer  = $("[data-test='error']");

    private final SelenideElement summaryTotal    = $(".summary_total_label");
    private final SelenideElement finishButton    = $("[data-test='finish']");
    private final SelenideElement summarySubtotal = $(".summary_subtotal_label");
    private final SelenideElement summaryTax      = $(".summary_tax_label");


    private final SelenideElement completeHeader  = $(".complete-header");
    private final SelenideElement completeText    = $(".complete-text");
    private final SelenideElement backHomeButton  = $("[data-test='back-to-products']");


    private final SelenideElement pageTitle = $(".title");


    @Step("Assert Checkout Step One page is loaded")
    public CheckoutPage assertStepOneLoaded() {
        assertVisible(firstNameInput);
        assertUrlContains("checkout-step-one.html");
        return this;
    }

    @Step("Enter first name: {firstName}")
    public CheckoutPage enterFirstName(String firstName) {
        typeInto(firstNameInput, firstName);
        return this;
    }

    @Step("Enter last name: {lastName}")
    public CheckoutPage enterLastName(String lastName) {
        typeInto(lastNameInput, lastName);
        return this;
    }

    @Step("Enter postal code: {postalCode}")
    public CheckoutPage enterPostalCode(String postalCode) {
        typeInto(postalCodeInput, postalCode);
        return this;
    }

    @Step("Fill checkout information — {firstName} {lastName}, {postalCode}")
    public CheckoutPage fillPersonalInfo(String firstName, String lastName, String postalCode) {
        return enterFirstName(firstName)
                .enterLastName(lastName)
                .enterPostalCode(postalCode);
    }

    @Step("Click Continue to proceed to order summary")
    public CheckoutPage clickContinue() {
        click(continueButton);
        return this;
    }

    @Step("Cancel checkout and return to inventory")
    public InventoryPage cancelCheckout() {
        click(cancelButton);
        return new InventoryPage();
    }

    @Step("Assert validation error message is shown")
    public CheckoutPage assertErrorMessage(String expectedMessage) {
        errorContainer.shouldBe(visible).shouldHave(text(expectedMessage));
        return this;
    }

    @Step("Assert Checkout Step Two (Order Overview) page is loaded")
    public CheckoutPage assertStepTwoLoaded() {
        assertVisible(summarySubtotal);
        assertVisible(finishButton);
        assertUrlContains("checkout-step-two.html");
        return this;
    }

    @Step("Get order total from overview page")
    public String getOrderTotal() {
        return summaryTotal.shouldBe(visible).getText();
    }

    @Step("Get order subtotal")
    public String getOrderSubtotal() {
        return summarySubtotal.shouldBe(visible).getText();
    }

    @Step("Click Finish to place the order")
    public CheckoutPage clickFinish() {
        click(finishButton);
        return this;
    }

    @Step("Assert order confirmation page is loaded")
    public CheckoutPage assertOrderConfirmed() {
        assertVisible(completeHeader);
        assertText(completeHeader, "Thank you for your order!");
        assertUrlContains("checkout-complete.html");
        return this;
    }

    @Step("Get confirmation message text")
    public String getConfirmationText() {
        return completeText.shouldBe(visible).getText();
    }

    @Step("Return to products from confirmation page")
    public InventoryPage backToProducts() {
        click(backHomeButton);
        return new InventoryPage();
    }
}