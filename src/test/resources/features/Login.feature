Feature: Login Functionality

  @sprint15 @smoke @Regression
  Scenario: Valid admin login
    #Given user is navigated to HRMS application
    When user enters username and password
    And user clicks on login button
    Then user is successfully logged in