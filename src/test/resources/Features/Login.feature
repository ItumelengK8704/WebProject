Feature: Login

  @Login
  Scenario Outline:  Login to Ndosi Automation as an Admin
    Given I am on the home page
    And I click on the login button
    And I enter the username <username>
    And I enter the password <password>
    When i click on the submit button
    Then I should be logged successfully

    Examples:
      | username                | password |
      | ituselenium@ndosi.co.za | @1234567# |

