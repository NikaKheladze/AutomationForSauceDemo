package com.saucedemo.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class CartPage extends BasePage {

    private final SelenideElement pageTitle         = $(".title");
    private final SelenideElement checkoutButton    = $("[data-test='checkout']");
    private final SelenideElement continueShoppingButton = $("[data-test='continue-shopping']");
    private final ElementsCollection cartItems      = $$(".cart_item");

    @Step("Click Checkout button")
    public CheckoutPage proceedToCheckout() {
        click(checkoutButton);
        return new CheckoutPage();
    }

    @Step("Continue Shopping from cart")
    public InventoryPage continueShopping() {
        click(continueShoppingButton);
        return new InventoryPage();
    }

    @Step("Remove product '{productName}' from cart")
    public CartPage removeProduct(String productName) {
        cartItems.findBy(text(productName))
                .$("[data-test^='remove']")
                .click();
        return this;
    }

    @Step("Assert Cart page is loaded")
    public CartPage assertPageLoaded() {
        assertVisible(pageTitle);
        assertExactText(pageTitle, "Your Cart");
        assertUrlContains("cart.html");
        return this;
    }

    @Step("Assert product '{productName}' is in the cart")
    public CartPage assertProductInCart(String productName) {
        cartItems.findBy(text(productName))
                .shouldBe(visible);
        return this;
    }

    @Step("Assert cart contains {expectedCount} item(s)")
    public CartPage assertCartItemCount(int expectedCount) {
        cartItems.shouldHave(size(expectedCount));
        return this;
    }

    @Step("Assert cart is not empty")
    public CartPage assertCartNotEmpty() {
        cartItems.shouldHave(sizeGreaterThan(0));
        return this;
    }

    @Step("Get the name of the first item in the cart")
    public String getFirstCartItemName() {
        return cartItems.first().$(".inventory_item_name").getText();
    }
}