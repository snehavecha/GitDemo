
@tag
Feature: Error Validation



  @tag2
  Scenario Outline: Positive Test
     Given I landed on page
    When  Logged in with username <name> and password <password>
    Then "Incorrect email or password." message is displayed on confirmationPage

    Examples:
      | name               | password    |
      | Ishan@gmail.com    | Welcome123  | 
   