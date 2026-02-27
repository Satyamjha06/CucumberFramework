Feature: Add employee scenarios

  Background:
     #Given user is navigated to HRMS application
    When user enters username and password
    And user clicks on login button
    Then user is successfully logged in
    When user clicks on PIM option
    And user clicks on Add Employee option



  @test @add @Regression
  Scenario: Adding one employee
    And user enters firstname middlename and lastname
    And user clicks on save button
    Then employee is added successfully


    @params @Regression
    Scenario: Adding one employee using params
      And user enters "lana" and "ms" and "smith"
      And user clicks on save button
      Then employee is added successfully


    @examples @Regression
    Scenario Outline: adding multiple employees for data driven testing using examples table
      And user enters "<firstName>" and "<middleName>" and "<lastName>" values
      And user clicks on save button
      Then employee is added successfully
      Examples:
        | firstName | middleName | lastName |
        |Adam       |mn          |Dan       |
        |Ricky      |mn          |Martin    |
        |Tim        |mn          |Lee       |



    @datatable @Regression
    Scenario: adding multiple employees using data table
      And user enters firstname middlename and lastname values from data table
        | firstName | middleName | lastName |
        |Brett      |mn          |Lee       |
        |Ricky      |cn          |Pointing  |
        |Steve      |dn          |Martin    |

  @excel @Regression
  Scenario: adding employees using excel
    And user enters multiple employees using excel file
