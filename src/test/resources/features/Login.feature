Feature: Login Validation Scenarios
  Background:
     Given user is able to access HRMS application

@sprint1 @smoke @regression @hijab
  Scenario: Invalid Login with empty username field

    When the user leaves the username field empty
    And the user enters a valid password
    And clicks the login button
    Then the system should display "Required" under the username field
    And the user should not be logged in
@sprint1  @hijab
  Scenario: Invalid Login with empty password field
    When the user enters a valid username
    And the user leaves the password field empty
    And clicks the login button
    Then the system should display "Required" under the password field
    And the user should not be logged in
@sprint1 @hijab
  Scenario: Incorrect Login with wrong credentials
    When the user enters an invalid username or password
    And clicks the login button
    Then the system should display "Invalid credentials"
    And the user should remain on the login page
@sprint1 @hijab
  Scenario: Recovery After Error Message
    When the user enters an invalid username or password
    And clicks the login button
    Then the system should display "Invalid credentials"
    When the user corrects the username and password to valid credentials
    And clicks the login button
    Then the user should be logged in successfully


