Feature: Search Employee


  Background:
    #Given user is navigated to HRMS application
    When user enters username and password
    And user clicks on login button
    Then user is successfully logged in
    When user clicks on PIM option
    #And user clicks on employee list option

@smoke @sprint9 @Regression
  Scenario: Search employee by ID
#   Given user is navigated to HRMS application
#   When user enters username and password
#   And user clicks on login button
#   Then user is successfully logged in
#   When user clicks on PIM option
    When user enters valid employee id
    And user clicks on search button
    Then user should be able to see employee details


@sprint9 @smoke @Regression
  Scenario: Search employee by name
    When user enters valid employee name
    #And clears employee ID
    And user clicks on search button
    Then user should be able to see employee details