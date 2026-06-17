@cart @regression
Feature: Add products to the shopping cart
  As an authenticated SauceDemo shopper
  I want to add products to my cart
  So that I can purchase them later

  Background:
    Given I am logged in as "standard_user" with password "secret_sauce"
    And I am on the inventory page

  @smoke @add-product
  Scenario: Add a single product to the cart
    When I add the product "Sauce Labs Backpack" to the cart
    Then the cart badge should show "1" item
    When I navigate to the cart
    Then the cart page should be loaded
    And the cart should contain the product "Sauce Labs Backpack"
    And the cart should contain 1 item

  @add-product
  Scenario: Add multiple products to the cart
    When I add the product "Sauce Labs Backpack" to the cart
    And I add the product "Sauce Labs Bike Light" to the cart
    And I add the product "Sauce Labs Bolt T-Shirt" to the cart
    Then the cart badge should show "3" items
    When I navigate to the cart
    Then the cart page should be loaded
    And the cart should contain the product "Sauce Labs Backpack"
    And the cart should contain the product "Sauce Labs Bike Light"
    And the cart should contain the product "Sauce Labs Bolt T-Shirt"
    And the cart should contain 3 items

  @add-product
  Scenario Outline: Add a product from the inventory list to the cart
    When I add the product "<product>" to the cart
    Then the cart badge should show "1" item
    When I navigate to the cart
    Then the cart should contain the product "<product>"
    And the cart should contain 1 item

    Examples:
      | product                           |
      | Sauce Labs Backpack               |
      | Sauce Labs Bike Light             |
      | Sauce Labs Onesie                 |
      | Sauce Labs Fleece Jacket          |