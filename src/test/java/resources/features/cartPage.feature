Feature: Cart
    Scenario: Add product to cart
        Given User is on the Product details page
        When User clicks on Add to Cart button
        And User clicks on the Cart
        Then Cart page is displayedd