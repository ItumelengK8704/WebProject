Feature: Assign Admin role

  Scenario Outline: Assign Admin Role to a user
  Given: I am on the Login page
    And i enter the admin email <adminEmail>
    And i enter the admin password <AdminPassword>
    And i click on the submit button
    Then i should be logged in as an admin
    And i click on the Menu
    And i click on the Admin Panel
    And i click on the Users tab
    And i search for user by email <userEmail>
    And i click the inactive button to activate the user
    When i click ok on the pop up
    Then user should be activated
    And i click on role down and select Admin role
    When i clicke ok on the pop
    Then user should be assigned the Admin role successfully

    Examples:
      | adminEmail | AdminPassword |
      |admin@gmail.com | @12345678 |


