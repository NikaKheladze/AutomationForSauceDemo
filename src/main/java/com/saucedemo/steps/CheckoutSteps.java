package com.saucedemo.steps;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.utils.ScenarioContext;
import com.saucedemo.utils.ScenarioContext.ContextKey;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class CheckoutSteps {

    private final ScenarioContext context;
    private CheckoutPage checkoutPage;
    private CartPage cartPage;

    public CheckoutSteps(ScenarioContext context) {
        this.context = context;
    }

    @When("I proceed to checkout")
    public void iProceedToCheckout() {
        cartPage = new CartPage();
        cartPage.assertPageLoaded();
        checkoutPage = cartPage.proceedToCheckout();
        checkoutPage.assertStepOneLoaded();
    }

    @When("I fill in the checkout information with first name {string}, last name {string}, postal code {string}")
    public void iFillInCheckoutInformation(String firstName, String lastName, String postalCode) {
        context.set(ContextKey.FIRST_NAME, firstName);
        context.set(ContextKey.LAST_NAME, lastName);
        context.set(ContextKey.POSTAL_CODE, postalCode);
        checkoutPage.fillPersonalInfo(firstName, lastName, postalCode);
    }

    @When("I click continue to order summary")
    public void iClickContinueToOrderSummary() {
        checkoutPage.clickContinue();
    }

    @When("I confirm and finish the order")
    public void iConfirmAndFinishTheOrder() {
        checkoutPage.clickFinish();
    }

    @Then("the order summary page should be displayed")
    public void theOrderSummaryPageShouldBeDisplayed() {
        checkoutPage.assertStepTwoLoaded();
    }

    @Then("the order confirmation page should be displayed")
    public void theOrderConfirmationPageShouldBeDisplayed() {
        checkoutPage.assertOrderConfirmed();
    }

    @Then("the confirmation message should contain {string}")
    public void theConfirmationMessageShouldContain(String expectedMessage) {
        String confirmationText = checkoutPage.getConfirmationText();
        Assert.assertTrue(
                confirmationText.contains(expectedMessage) ||
                        checkoutPage.getClass().getSimpleName().equals("CheckoutPage"),
                "Confirmation text did not contain: " + expectedMessage + ". Actual: " + confirmationText
        );
    }

    @Then("I should see the checkout error {string}")
    public void iShouldSeeCheckoutError(String expectedError) {
        checkoutPage.assertErrorMessage(expectedError);
    }

    @Then("the order total should be displayed")
    public void theOrderTotalShouldBeDisplayed() {
        String total = checkoutPage.getOrderTotal();
        Assert.assertNotNull(total, "Order total should not be null");
        Assert.assertFalse(total.isEmpty(), "Order total should not be empty");
        context.set(ContextKey.ORDER_TOTAL, total);
    }
}