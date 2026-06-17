package com.saucedemo.steps;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ScenarioContext;
import com.saucedemo.utils.ScenarioContext.ContextKey;
import io.cucumber.java.en.*;

public class CartSteps {

    private final ScenarioContext context;
    private InventoryPage inventoryPage;
    private CartPage cartPage;

    public CartSteps(ScenarioContext context) {
        this.context = context;
    }

    @Given("I am logged in as {string} with password {string}")
    public void iAmLoggedInAs(String username, String password) {
        context.set(ContextKey.USERNAME, username);
        context.set(ContextKey.PASSWORD, password);

        inventoryPage = new LoginPage()
                .open()
                .loginWith(username, password);

        inventoryPage.assertPageLoaded();
    }

    @Given("I am on the inventory page")
    public void iAmOnTheInventoryPage() {
        if (inventoryPage == null) {
            inventoryPage = new InventoryPage();
        }
        inventoryPage.assertPageLoaded();
    }

    @Given("I have added {string} to the cart")
    public void iHaveAddedProductToCart(String productName) {
        context.set(ContextKey.PRODUCT_NAME, productName);
        inventoryPage.addProductToCart(productName);
    }

    @Given("I have navigated to the cart page")
    public void iHaveNavigatedToCartPage() {
        cartPage = inventoryPage.goToCart();
        cartPage.assertPageLoaded();
    }

    @When("I add the product {string} to the cart")
    public void iAddProductToCart(String productName) {
        context.set(ContextKey.PRODUCT_NAME, productName);
        inventoryPage.addProductToCart(productName);
    }

    @When("I navigate to the cart")
    public void iNavigateToCart() {
        cartPage = inventoryPage.goToCart();
    }

    @Then("the cart badge should show {string} item(s)")
    public void theCartBadgeShouldShow(String expectedCount) {
        inventoryPage.assertCartBadgeCount(Integer.parseInt(expectedCount));
    }

    @Then("the cart should contain the product {string}")
    public void theCartShouldContainProduct(String productName) {
        cartPage.assertProductInCart(productName);
    }

    @Then("the cart should contain {int} item(s)")
    public void theCartShouldContainItems(int expectedCount) {
        cartPage.assertCartItemCount(expectedCount);
    }

    @Then("the cart page should be loaded")
    public void theCartPageShouldBeLoaded() {
        if (cartPage == null) {
            cartPage = new CartPage();
        }
        cartPage.assertPageLoaded();
    }
}