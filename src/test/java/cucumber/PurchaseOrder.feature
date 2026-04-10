

@tag
Feature: Purchase the order


   Background:
  Given I landed on page

  @tag2
  Scenario Outline: Positive Test
    Given Logged in with username <name> and password <password>
    When I add product <productName> to cart
    And Checkout <productName> and submit the order
    Then "Thankyou for the order." message is displayed on confirmationPage

    Examples:
      | name             | password     | productName   |
      | Ishan@gmail.com | Welcome123*  | ZARA COAT 3   |
      |sneha678@gmail.com|Welcome143*   |ZARA COAT 3   |