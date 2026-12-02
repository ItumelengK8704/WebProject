Feature: User Register

  Scenario Outline: Register a new user successfully
    Given i am on the home page
    And i click on the login button
    And i click on sign up here link
    And i enter the first name <firstName>
    And i enter the last name <lastName>
    And i enter the email <email>
    And i enter the password <password>
    And i enter the confirm password <confirmPassword>
    And i select Do Not Use from the group dropdown
    When i click on the Create Account button
    Then i should be registered successfully

    Examples:
      | firstName | lastName | email | password | confirmPassword |
      | Itu | Scrooch | is@testing.com | @1234567# | @1234567# |