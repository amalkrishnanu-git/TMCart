Feature: End-to-end shopping flow
  Scenario: Login, search for Apple, add it to cart, and open the cart
    Given User is on the home page
    When User is in the login page
    And User enters the valid credentials
      | username       | password |
      | amal@gmail.com | Amaltmcart@02   |
    Then User is logged in successfully
    When User clicks on the Shop page
    And User enters "Apple" in the search bar
    And User clicks on the product
    And User clicks on Add to Cart
    And User clicks on the Cart
    Then Cart page is displayed with the added product
    When User clicks on the Checkout button
    Then Checkout page is displayed
    When User enters shipping details if needed
      | name         | email          | phone       | state  | city   | address | zip    |
      | Amal Krishna | amal@gmail.com | 94444444444 | Kerala | Kollam | Kollam  | 691100 |
    And User selects Cash on delivery
    Then Place Order button is displayed
