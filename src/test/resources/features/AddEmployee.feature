Feature: Add Employee scenarios

  Background:
    When user enters valid admin username and password
    And user clicks on login button
    Then user is able to login successfully
    When user clicks on PIM option
    And user clicks on add employee option

  @sprint2
  Scenario: Adding employee
    When user enters "Hijab" as first name and "Ali" as last name
    And the user leaves the Employee ID field blank
    And user clicks on save button
    Then user is able to see employee added successfully

    Scenario:Adding the employee by firstname middlename and lastname with employee id generated automatically
     When user enters "Hijab" as firstname, "A" as middlename and "Ali" as lastname
      And the user leaves the Employee ID field blank
      And user clicks on save button
      Then system generates employee id automatically
      Then user is able to see employee added successfully

Scenario: Missing Required Fields
    When user leaves the first name field empty

  And user enters "1234" as Employee ID
    And user clicks on save button
    Then the system should display "Required" error under the first name field
    And the employee should not be added successfully

