Feature: Register a New User and Verify Admin Role

  Scenario Outline:  Login to Ndosi Automation as an Admin
    Given I am on the home page
    And I click on the login button
    And I enter the admin username <username>
    And I enter the admin password <password>
    When i click on the submit button
    Then I should be logged in as an admin

    Examples:
      | username                | password  |
      | ituselenium@ndosi.co.za | @1234567# |

