Feature: Checkout

  Scenario: Checkout process
    Given User is on the Product details page
    When User clicks on Add to Cart button
    And User clicks on the Cart
    And User clicks on the Checkout button
    Then Checkout page is displayed