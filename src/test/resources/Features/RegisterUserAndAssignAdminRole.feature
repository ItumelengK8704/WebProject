Feature: Register a new user and assign Admin role

  Scenario: Register a new user and verify admin access
# Register a user using Java Faker
    Given I am on the home page
    And  I click on the login button
    And  i click on sign up here link
    And i enter a the first name
    And i enter the last name
    And i enter a the email
    And i enter the password
    And i enter the confirm password
    And I select Do Not Use from the group dropdown
    When I click on the Create Account button
    Then I should be registered successfully

    #Reuse existing admin login
    And I enter the admin username
    And I enter the admin password
    When I click on the submit button
    Then I should be logged in successfully

    # Activate the generated user
    When I click on the Menu
    And  I click on the Admin Panel
    And  I click on the Users tab
    And  I search for the newly registered user by email
    And  I click the inactive button to activate the user
    And  I click OK on the pop up
    Then The user should be activated