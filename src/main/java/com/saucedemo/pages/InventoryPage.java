package com.saucedemo.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class InventoryPage extends BasePage {

    private final SelenideElement pageTitle       = $(".title");
    private final SelenideElement shoppingCartBadge = $(".shopping_cart_badge");
    private final SelenideElement cartLink        = $(".shopping_cart_link");
    private final SelenideElement burgerMenu      = $("#react-burger-menu-btn");

    // Collection of all product cards
    private final ElementsCollection productCards = $$(".inventory_item");


    @Step("Add product '{productName}' to cart")
    public InventoryPage addProductToCart(String productName) {
        log.info("Adding product to cart: {}", productName);

        productCards.findBy(text(productName))
                .$("button")
                .shouldBe(visible, enabled)
                .click();
        return this;
    }

    @Step("Get the first product name on the inventory page")
    public String getFirstProductName() {
        productCards.shouldHave(sizeGreaterThan(0));
        return productCards.first().$(".inventory_item_name").getText();
    }

    @Step("Get the price of product '{productName}'")
    public String getProductPrice(String productName) {
        return productCards.findBy(text(productName))
                .$(".inventory_item_price")
                .getText();
    }

    @Step("Navigate to the shopping cart")
    public CartPage goToCart() {
        click(cartLink);
        return new CartPage();
    }

    @Step("Open the burger menu")
    public InventoryPage openBurgerMenu() {
        click(burgerMenu);
        return this;
    }

    @Step("Assert Inventory page is loaded")
    public InventoryPage assertPageLoaded() {
        assertVisible(pageTitle);
        assertExactText(pageTitle, "Products");
        assertUrlContains("inventory.html");
        return this;
    }

    @Step("Assert cart badge shows {expectedCount} item(s)")
    public InventoryPage assertCartBadgeCount(int expectedCount) {
        shoppingCartBadge
                .shouldBe(visible)
                .shouldHave(exactText(String.valueOf(expectedCount)));
        return this;
    }

    @Step("Assert product list is not empty")
    public InventoryPage assertProductsDisplayed() {
        productCards.shouldHave(sizeGreaterThan(0));
        return this;
    }
}