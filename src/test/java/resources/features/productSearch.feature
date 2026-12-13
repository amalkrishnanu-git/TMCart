Feature: Product Search
  Scenario: Search for a product
    Given User is on the home page
    When User clicks on the Shop page
    And User enters "Apple" in the search bar
    Then Search results for "Apple" should be displayed