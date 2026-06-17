@checkout @regression
Feature: Checkout flow on SauceDemo
  As an authenticated SauceDemo shopper
  I want to check out the items in my cart
  So that I can complete my purchase

  Background:
    Given I am logged in as "standard_user" with password "secret_sauce"
    And I am on the inventory page
    And I have added "Sauce Labs Backpack" to the cart
    And I have navigated to the cart page

  @smoke @e2e
  Scenario: Complete a successful end-to-end checkout
    When I proceed to checkout
    And I fill in the checkout information with first name "Nika", last name "Kheladze", postal code "0100"
    And I click continue to order summary
    Then the order summary page should be displayed
    And the order total should be displayed
    When I confirm and finish the order
    Then the order confirmation page should be displayed
    And the confirmation message should contain "Your order has been dispatched"

  @checkout-summary
  Scenario: Order summary page displays the total amount
    When I proceed to checkout
    And I fill in the checkout information with first name "Jane", last name "Doe", postal code "12345"
    And I click continue to order summary
    Then the order summary page should be displayed
    And the order total should be displayed

  @checkout-validation
  Scenario: Checkout fails when the first name is missing
    When I proceed to checkout
    And I fill in the checkout information with first name "", last name "Doe", postal code "12345"
    And I click continue to order summary
    Then I should see the checkout error "Error: First Name is required"

  @checkout-validation
  Scenario: Checkout fails when the last name is missing
    When I proceed to checkout
    And I fill in the checkout information with first name "Jane", last name "", postal code "12345"
    And I click continue to order summary
    Then I should see the checkout error "Error: Last Name is required"

  @checkout-validation
  Scenario: Checkout fails when the postal code is missing
    When I proceed to checkout
    And I fill in the checkout information with first name "Jane", last name "Doe", postal code ""
    And I click continue to order summary
    Then I should see the checkout error "Error: Postal Code is required"

  @checkout-validation
  Scenario Outline: Checkout validation rejects incomplete personal information
    When I proceed to checkout
    And I fill in the checkout information with first name "<firstName>", last name "<lastName>", postal code "<postalCode>"
    And I click continue to order summary
    Then I should see the checkout error "<expectedError>"

    Examples:
      | firstName | lastName | postalCode | expectedError                     |
      |           | Doe      | 12345      | Error: First Name is required     |
      | Jane      |          | 12345      | Error: Last Name is required      |
      | Jane      | Doe      |            | Error: Postal Code is required    |