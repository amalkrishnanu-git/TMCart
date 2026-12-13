Feature: Checkout

  Scenario: Checkout process
    Given User is in the login page
    When User enters the valid credentials
      | username       | password      |
      | amal@gmail.com | Amaltmcart@02 |
    Then User is logged in successfully
    Given User is on the Product details page
    When User clicks on Add to Cart button
    And User clicks on the Cart
    And User clicks on the Checkout button
    Then Checkout page is displayed