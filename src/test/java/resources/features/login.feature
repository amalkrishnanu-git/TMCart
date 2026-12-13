
Feature: Login validation

  Background:
    Given User is in the login page

  Scenario: Login to TM Cart with valid credentials

    When User enters the valid credentials
      | username       | password      |
      | amal@gmail.com | Amaltmcart@02 |

    Then User is logged in successfully
