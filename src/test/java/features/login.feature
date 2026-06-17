@login @regression
Feature: SauceDemo Login
  As a SauceDemo user
  I want to authenticate with my credentials
  So that I can access the products inventory

  Background:
    Given I am on the SauceDemo login page

  @smoke @valid-login
  Scenario: Standard user logs in successfully
    When I enter username "standard_user"
    And I enter password "secret_sauce"
    And I click the login button
    Then I should be redirected to the inventory page
    And the page title should display "Products"

  @invalid-login
  Scenario: Locked-out user cannot log in
    When I enter username "locked_out_user"
    And I enter password "secret_sauce"
    And I click the login button
    Then I should see the error message "Epic sadface: Sorry, this user has been locked out."

  @invalid-login
  Scenario: Login fails with an incorrect password
    When I enter username "standard_user"
    And I enter password "wrong_password"
    And I click the login button
    Then I should see the error message "Epic sadface: Username and password do not match any user in this service"

  @invalid-login
  Scenario: Login fails when username is missing
    When I enter password "secret_sauce"
    And I click the login button
    Then I should see the error message "Epic sadface: Username is required"

  @invalid-login
  Scenario: Login fails when password is missing
    When I enter username "standard_user"
    And I click the login button
    Then I should see the error message "Epic sadface: Password is required"

  @invalid-login
  Scenario Outline: Login is rejected for unknown credentials
    When I enter username "<username>"
    And I enter password "<password>"
    And I click the login button
    Then I should see the error message "Epic sadface: Username and password do not match any user in this service"

    Examples:
      | username       | password       |
      | unknown_user   | secret_sauce   |
      | standard_user  | bad_password   |
      | foo            | bar            |