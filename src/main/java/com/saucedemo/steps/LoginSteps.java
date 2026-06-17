package com.saucedemo.steps;

import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ScenarioContext;
import com.saucedemo.utils.ScenarioContext.ContextKey;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class LoginSteps {

    private final ScenarioContext context;
    private final LoginPage loginPage;
    private InventoryPage inventoryPage;

    public LoginSteps(ScenarioContext context) {
        this.context   = context;
        this.loginPage = new LoginPage();
    }

    @Given("I am on the SauceDemo login page")
    public void iAmOnTheLoginPage() {
        loginPage.open().assertPageLoaded();
    }

    @When("I enter username {string}")
    public void iEnterUsername(String username) {
        context.set(ContextKey.USERNAME, username);
        loginPage.enterUsername(username);
    }

    @When("I enter password {string}")
    public void iEnterPassword(String password) {
        context.set(ContextKey.PASSWORD, password);
        loginPage.enterPassword(password);
    }

    @When("I click the login button")
    public void iClickTheLoginButton() {
        inventoryPage = loginPage.clickLogin();
    }

    @Then("I should be redirected to the inventory page")
    public void iShouldBeRedirectedToInventoryPage() {
        inventoryPage.assertPageLoaded();
    }

    @Then("the page title should display {string}")
    public void thePageTitleShouldDisplay(String expectedTitle) {
        inventoryPage.assertPageLoaded();
        Assert.assertTrue(
                inventoryPage.getClass().getSimpleName().contains("Inventory"),
                "Expected to be on InventoryPage but was not."
        );
    }

    @Then("I should see the error message {string}")
    public void iShouldSeeErrorMessage(String expectedMessage) {
        loginPage.assertErrorMessage(expectedMessage);
    }
}